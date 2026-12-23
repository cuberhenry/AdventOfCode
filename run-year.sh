#!/usr/bin/env bash

set -e

# Configuration
SESSION_FILE=".session"
DIAGNOSTIC=false
RUNS=10

# Arguments
YEAR="$1"

if [ -z "$YEAR" ]; then
    echo "Usage: $0 <year> [--diagnostic] [--runs N]" >&2
    exit 1
fi

shift

while [[ $# -gt 0 ]]; do
    case "$1" in
        --diagnostic)
            DIAGNOSTIC=true
            shift
            ;;
        --runs)
            RUNS="$2"
            shift 2
            ;;
        *)
            echo "Unknown argument: $1" >&2
            exit 1
            ;;
    esac
done

# Validate diagnostic run count
if ! [[ "$RUNS" =~ ^[1-9][0-9]*$ ]]; then
    echo "Error: Run count must be a positive integer." >&2
    exit 1
fi

YEAR_DIR="$YEAR"

if [ ! -d "$YEAR_DIR" ]; then
    echo "Error: Year directory '$YEAR_DIR' not found." >&2
    exit 1
fi

# Load session cookie
if [ ! -f "$SESSION_FILE" ]; then
    echo "Error: Session cookie file not found." >&2
    exit 1
fi

SESSION=$(cat "$SESSION_FILE")

if [ -z "$SESSION" ]; then
    echo "Error: Session cookie is empty." >&2
    exit 1
fi

# Recompile custom library
if [ "$DIAGNOSTIC" = true ]; then
    echo "Compiling custom library..."
fi

rm -rf out
mkdir -p out

javac -d out src/com/aoc/mylibrary/*.java
jar cf mylibrary.jar -C out com


# Diagnostic mode
if [ "$DIAGNOSTIC" = true ]; then

    echo ""
    echo "=================================="
    echo "DIAGNOSTIC MODE"
    echo "Runs per day: $RUNS"
    echo "=================================="

    while IFS= read -r DAY_DIR; do

        DAY=$(basename "$DAY_DIR" | sed 's/Day//; s/^0*//')

        echo ""
        echo "Day $DAY"

        # Compile
        (
            cd "$DAY_DIR" && {
                curl -fsSL \
                    -H "Cookie: session=$SESSION" \
                    "https://adventofcode.com/$YEAR/day/$DAY/input" \
                    -o input.txt
                javac -cp "../../mylibrary.jar" Main.java
            }
        )

        # Benchmark
        python3 - "$DAY_DIR" "$RUNS" <<'PYTHON'
import subprocess
import sys
import time

directory = sys.argv[1]
runs = int(sys.argv[2])

times = []

for i in range(runs):
    start = time.perf_counter()

    result = subprocess.run(
        ["java", "-cp", ".:../../mylibrary.jar", "Main"],
        cwd=directory,
        stdout=subprocess.DEVNULL,
        stderr=subprocess.DEVNULL
    )

    elapsed = time.perf_counter() - start

    if result.returncode != 0:
        print(f"ERROR: Java exited with code {result.returncode}")
        sys.exit(1)

    times.append(elapsed)

    print(f"  Run {i + 1}: {elapsed * 1000:.3f} ms")

average = sum(times) / len(times)

print(f"  Average: {average * 1000:.3f} ms")
print(f"  Min:     {min(times) * 1000:.3f} ms")
print(f"  Max:     {max(times) * 1000:.3f} ms")
PYTHON

    done < <(find "$YEAR_DIR" -maxdepth 1 -type d -name 'Day[0-9]*' | sort -V)

    echo ""
    echo "Diagnostics completed!"
    exit 0
fi


# Retrieve previously accepted answer
get_saved_answer() {
    local PAGE="$1"
    local PART="$2"

    PART_NUMBER="$PART" perl -0777 -ne '
        $part = $ENV{"PART_NUMBER"};
        $i = 0;

        while (/Your puzzle answer was\s*<code>(.*?)<\/code>/sg) {
            if (++$i == $part) {
                print $1;
                exit;
            }
        }
    ' <<< "$PAGE"
}


# Verify or submit answer
check_answer() {
    local DAY="$1"
    local PART="$2"
    local ANSWER="$3"

    local PAGE
    local EXPECTED
    local RESPONSE

    if ! PAGE=$(curl -fsSL \
        -H "Cookie: session=$SESSION" \
        "https://adventofcode.com/$YEAR/day/$DAY"); then
        echo "Error: Could not retrieve puzzle page for Day $DAY." >&2
        return 1
    fi

    if ! grep -q 'day-desc' <<< "$PAGE"; then
        echo "Error: Could not verify puzzle page for Day $DAY." >&2
        return 1
    fi

    EXPECTED=$(get_saved_answer "$PAGE" "$PART")

    if [ -n "$EXPECTED" ]; then

        if [ "$ANSWER" != "$EXPECTED" ]; then
            echo ""
            echo "=================================="
            echo "INCORRECT ANSWER: Day $DAY Part $PART"
            echo "=================================="
            echo "Expected: $EXPECTED"
            echo "Actual:   $ANSWER"
            return 1
        fi

    else

        if ! RESPONSE=$(curl -fsSL \
            -H "Cookie: session=$SESSION" \
            -X POST \
            --data-urlencode "level=$PART" \
            --data-urlencode "answer=$ANSWER" \
            "https://adventofcode.com/$YEAR/day/$DAY/answer"); then
            echo "Error: Could not submit Day $DAY Part $PART." >&2
            return 1
        fi

        if ! grep -q "That's the right answer!" <<< "$RESPONSE"; then
            echo ""
            echo "=================================="
            echo "INCORRECT ANSWER: Day $DAY Part $PART"
            echo "=================================="
            echo "Submitted: $ANSWER"

            perl -0777 -pe '
                s/<[^>]+>/ /g;
                s/&nbsp;/ /g;
                s/&amp;/\&/g;
                s/\s+/ /g;
            ' <<< "$RESPONSE"

            return 1
        fi
    fi
}

# Normal execution
while IFS= read -r DAY_DIR; do

    DAY=$(basename "$DAY_DIR" | sed 's/Day//; s/^0*//')

    # Compile and run Java program
    OUTPUT=$(cd "$DAY_DIR" && {
        curl -fsSL \
            -H "Cookie: session=$SESSION" \
            "https://adventofcode.com/$YEAR/day/$DAY/input" \
            -o input.txt
        javac -cp "../../mylibrary.jar" Main.java
        java -cp ".:../../mylibrary.jar" Main
    })

    # Display Java output
    printf '%s\n\n' "$OUTPUT"

    # Extract answers
    PART1=$(printf '%s\n' "$OUTPUT" |
        awk '$0 == "Part 1:" { found=1; next } found && NF { print; exit }')

    PART2=$(printf '%s\n' "$OUTPUT" |
        awk '$0 == "Part 2:" { found=1; next } found && NF { print; exit }')

    if [ -z "$PART1" ] || [ -z "$PART2" ]; then
        echo "Error: Could not extract both answers for Day $DAY." >&2
        exit 1
    fi

    # Verify Part 1
    check_answer "$DAY" 1 "$PART1"

    # Verify Part 2, unless this is the final puzzle
    if [[ "$YEAR" -lt 2025 && "$DAY" -eq 25 ]]; then
        :
    elif [[ "$YEAR" -ge 2025 && "$DAY" -eq 12 ]]; then
        :
    else
        check_answer "$DAY" 2 "$PART2"
    fi

done < <(find "$YEAR_DIR" -maxdepth 1 -type d -name 'Day[0-9]*' | sort -V)
