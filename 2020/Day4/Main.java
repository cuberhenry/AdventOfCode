import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 4: Passport Processing";

    public static void main(String[] args) {
        // Take in the input
        String[][] passports = Library.getStringMatrix(args, "\n\n", "\n| ");
        // The number of valid passports
        int part1 = 0;
        int part2 = 0;

        // Loop through every line
        for (String[] passport : passports) {
            int fields1 = passport.length;
            int fields2 = 0;

            // Part 1 finds the number of passports that have the required fields
            // Part 2 requires certain values for each field
            // Loop through every present field
            for (String field : passport) {
                String[] keyValue = field.split(":");
                // Match based on the key
                if (keyValue[1].matches(switch (keyValue[0]) {
                    // Birth Year: Between 1920 and 2002
                    case "byr" -> "19[2-9]\\d|200[0-2]";
                    // Issue Year: Between 2010 and 2020
                    case "iyr" -> "201\\d|2020";
                    // Expiration Year: Between 2020 and 2030
                    case "eyr" -> "202\\d|2030";
                    // Height: Between 150 and 193 cm or 59 and 76 in
                    case "hgt" -> "1([5-8]\\d|9[0-3])cm|(59|6\\d|7[0-6])in";
                    // Hair Color: A six digit hexadecmial value (with a # in front)
                    case "hcl" -> "#[0-9a-f]{6}";
                    // Eye Color: One of the given values
                    case "ecl" -> "amb|blu|brn|gr(y|n)|hzl|oth";
                    // Passport ID: A 9 digit number
                    case "pid" -> "\\d{9}";
                    default -> {
                        --fields1;
                        yield "";
                    }
                })) {
                    ++fields2;
                }
            }

            if (fields1 == 7) {
                ++part1;
                if (fields2 == 7) {
                    ++part2;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}