# AdventOfCode
These are my solutions to Advent of Code. I tried my best to make them modular so that any input
works, including the test input, as long as it follows the paradigm described in the problem. The
solutions are written in Java without a package.

# Library
To make solving these puzzles more efficient, I've created a library of classes and static functions
that are commonly used throughout. To build the library into a usable .jar file, run the following
in the AdventOfCode folder:
```
javac -d out src/com/aoc/mylibrary/*.java
jar cf mylibrary.jar -C out com
```

# Use
Every solution uses files to read the input and standard output to display the answer. The program
takes a command line argument to tell it the name of the input file. If no input file is specified,
the program will attempt to read from "input.txt", and will quit if no such file exists.

# Bash Script
I've added the script run-year.sh which takes in a year and will run all of the days for that year.
First it rebuilds the shared library. It uses your SESSION cookie value (put in /.session) to
download the puzzle input into input.txt for each day and rebuild the solution class. Then, it
checks to see if you've solved that puzzle. If you have, it verifies the correct answer against the
output of the program. If not, it attempts to submit. Either way, if the answer is wrong, it
immediately stops executing.

The script can also be run with `--diagnostic` mode turned on. When this setting is enabled, instead
of verifying the output, it will run each day 10 times by default (can be adjusted using
`--runs [num]`) and output the time spent for each run, along with the average, min, and max for
each day.