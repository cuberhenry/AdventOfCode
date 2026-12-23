import com.aoc.mylibrary.JsonObject;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 12: JSAbacusFramework.io";

    public static void main(String[] args) {
        JsonObject object = Library.getJsonObject(args);

        // The sum of all numbers
        int part1 = sum(object, false);
        int part2 = sum(object, true);

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    /**
     * Finds the sum of all numbers within the JSON object
     * 
     * @param object    the JSON object to find the sum of all numbers inside
     * @param ignoreRed whether any object with an attribute of value red should be ignored
     * @return the sum of the numbers in the JSON object
     */
    private static int sum(JsonObject object, boolean ignoreRed) {
        return switch (object.getType()) {
            case OBJECT -> {
                if (ignoreRed && object.containsValue("red")) {
                    yield 0;
                }
                int sum = 0;
                for (String key : object.keySet()) {
                    sum += sum(object.get(key), ignoreRed);
                }
                yield sum;
            }
            case LIST -> {
                int sum = 0;
                for (JsonObject listItem : object) {
                    sum += sum(listItem, ignoreRed);
                }
                yield sum;
            }
            case FLOAT -> (int) object.getFloat();
            default -> 0;
        };
    }
}