/*
 * MIT 6.092 - Assignment 3: Marathon
 *
 * Finds the fastest runner (lowest time) and the second-fastest runner.
 *   - findFastest(times): returns the index of the person with the lowest time.
 *   - findSecondFastest(times): uses findFastest() to locate the best runner,
 *     then loops through all values to find the second-lowest time.
 *
 * Expected result for the given data:
 *   Fastest:        John (243 minutes)
 *   Second fastest: Kate (265 minutes)
 */
class Marathon {

    /** Returns the index of the entry with the lowest (fastest) time. */
    public static int findFastest(int[] times) {
        int fastestIndex = 0;
        for (int i = 1; i < times.length; i++) {
            if (times[i] < times[fastestIndex]) {
                fastestIndex = i;
            }
        }
        return fastestIndex;
    }

    /**
     * Returns the index of the entry with the second-lowest time. Uses
     * findFastest() to determine the best runner, then loops through all
     * values to find the lowest time that is not the best runner's index.
     */
    public static int findSecondFastest(int[] times) {
        int fastestIndex = findFastest(times);
        int secondIndex = -1;
        for (int i = 0; i < times.length; i++) {
            if (i == fastestIndex) {
                continue;
            }
            if (secondIndex == -1 || times[i] < times[secondIndex]) {
                secondIndex = i;
            }
        }
        return secondIndex;
    }

    public static void main(String[] arguments) {
        String[] names = {
            "Elena", "Thomas", "Hamilton", "Suzie", "Phil", "Matt", "Alex",
            "Emma", "John", "James", "Jane", "Emily", "Daniel", "Neda",
            "Aaron", "Kate"
        };
        int[] times = {
            341, 273, 278, 329, 445, 402, 388, 275, 243, 334, 412, 393, 299,
            343, 317, 265
        };

        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + ": " + times[i]);
        }

        int fastest = findFastest(times);
        System.out.println();
        System.out.println("Fastest runner: " + names[fastest]
                + " (" + times[fastest] + " minutes)");

        int secondFastest = findSecondFastest(times);
        System.out.println("Second fastest runner: " + names[secondFastest]
                + " (" + times[secondFastest] + " minutes)");
    }
}
