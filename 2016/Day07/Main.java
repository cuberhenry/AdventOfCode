import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 7: Internet Protocol Version 7";

    @SuppressWarnings({ "java:S5998", "java:S8786" })
    public static void main(String[] args) {
        String[] ipAddresses = Library.getStringArray(args);

        // The number of IPs that fit the requirements
        int part1 = 0;
        int part2 = 0;

        // Look through every IP
        for (String ip : ipAddresses) {
            // Part 1 sees which ips have ABBA outside square brackets and not inside
            if (ip.matches("(?:[^\\[]|\\[[^\\]]*\\])*(\\w)(?!\\1)(\\w)\\2\\1.*")
                    && !ip.matches(".*\\[[^\\]]*(\\w)(?!\\1)(\\w)\\2\\1.*")) {
                ++part1;
            }

            // Part 2 sees which ips have ABA outside square brackets and BAB inside
            if (ip.matches("(?:[^\\[]|\\[[^\\]]*\\])*(\\w)(?!\\1)(\\w)\\1.*\\[[^\\]]*\\2\\1\\2.*")
                    || ip.matches(".*\\[[^\\]]*(\\w)(?!\\1)(\\w)\\1.*\\][^\\[]*\\2\\1\\2.*")) {
                ++part2;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}