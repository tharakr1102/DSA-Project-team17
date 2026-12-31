import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Electricity {

    // =========================================================================
    // MODULE 1: COMPLEXITY & ALGORITHMIC THINKING
    // =========================================================================

    // [Module 1 - Common Complexity Classes: O(1) Constant Time]
    public static double calculateSlabBill(int units) {
        double bill = 0.0;
        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = (100 * 1.5) + ((units - 100) * 2.5);
        } else if (units <= 500) {
            bill = (100 * 1.5) + (100 * 2.5) + ((units - 200) * 4.0);
        } else {
            bill = (100 * 1.5) + (100 * 2.5) + (300 * 4.0) + ((units - 500) * 6.0);
        }
        return bill;
    }

    // [Module 1 - The Cost Mindset: Brute-Force Baseline, O(n^2) Time]
    // [Module 1 - Best, Average, and Worst Case Analysis]
    public static int findPeakUsageBruteForce(int[] dailyUnits) {
        int n = dailyUnits.length;
        for (int i = 0; i < n; i++) {
            boolean isMax = true;
            for (int j = 0; j < n; j++) {
                if (dailyUnits[j] > dailyUnits[i]) {
                    isMax = false;
                    // Best-case early exit for inner loop
                    break;
                }
            }
            if (isMax) {
                return dailyUnits[i];
            }
        }
        return -1;
    }

    // [Module 1 - Asymptotic Notation: Dropping Constants & Optimizing to O(n)]
    public static int findPeakUsageOptimized(int[] dailyUnits) {
        int maxUnits = dailyUnits[0];
        for (int i = 1; i < dailyUnits.length; i++) {
            if (dailyUnits[i] > maxUnits) {
                maxUnits = dailyUnits[i];
            }
        }
        return maxUnits;
    }

    // [Module 1 - Space Complexity & Time-Space Trade-off: O(n) Time, O(n) Space]
    // [Module 3 - Combining Patterns with a Hash Map for Lookups]
    public static int[] findSpikeDays(int[] dailyUnits, int targetCombinedUnits) {
        HashMap<Integer, Integer> seenUnits = new HashMap<>();
        for (int i = 0; i < dailyUnits.length; i++) {
            int complement = targetCombinedUnits - dailyUnits[i];
            if (seenUnits.containsKey(complement)) {
                return new int[]{seenUnits.get(complement) + 1, i + 1};
            }
            seenUnits.put(dailyUnits[i], i);
        }
        return new int[]{-1, -1};
    }

    // =========================================================================
    // MODULE 2: RECURSION & RECURSIVE THINKING
    // =========================================================================

    // [Module 2 - What Recursion Is: Base Case & Recursive Case]
    // [Module 2 - The Call Stack & Recursion on Structures (Arrays - Sum)]
    // Time: O(n), Call Stack Space: O(n).
    public static int sumUnitsRecursive(int[] dailyUnits, int index) {
        // Base case: past the last day
        if (index == dailyUnits.length) {
            return 0;
        }
        // Recursive case: current day + sum of remaining sub-problem
        return dailyUnits[index] + sumUnitsRecursive(dailyUnits, index + 1);
    }

    // [Module 2 - Recursion on Structures: Arrays (Reverse)]
    // Time: O(n), Call Stack Space: O(n).
    public static void reverseLogRecursive(int[] arr, int left, int right) {
        // Base case
        if (left >= right) {
            return;
        }
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        // Smaller sub-problem
        reverseLogRecursive(arr, left + 1, right - 1);
    }

    // =========================================================================
    // MODULE 3: ARRAYS, STRINGS & THE CORE PATTERNS
    // =========================================================================

    // [Module 3 - The Prefix-Sum Pattern: Precomputing Cumulative Sums]
    public static int[] buildPrefixSums(int[] dailyUnits) {
        int[] prefix = new int[dailyUnits.length + 1];
        for (int i = 0; i < dailyUnits.length; i++) {
            prefix[i + 1] = prefix[i] + dailyUnits[i];
        }
        return prefix;
    }

    // [Module 3 - The Prefix-Sum Pattern: O(1) Range Query (1-based days)]
    public static int queryRangeUsage(int[] prefix, int startDay, int endDay) {
        return prefix[endDay] - prefix[startDay - 1];
    }

    // [Module 3 - The Sliding-Window Pattern: Fixed-Size Window, O(n)]
    public static int maxUnitsInWindow(int[] dailyUnits, int windowSize) {
        int windowSum = 0;
        for (int i = 0; i < windowSize; i++) {
            windowSum += dailyUnits[i];
        }
        int maxSum = windowSum;
        for (int i = windowSize; i < dailyUnits.length; i++) {
            windowSum += dailyUnits[i] - dailyUnits[i - windowSize];
            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }
        return maxSum;
    }

    // [Module 3 - The Two-Pointer Pattern: Opposite-Ends Pointers on Sorted Array]
    // Time: O(n), Extra Space: O(1).
    public static boolean hasPairSumSorted(int[] sortedUnits, int target) {
        int left = 0;
        int right = sortedUnits.length - 1;
        while (left < right) {
            int sum = sortedUnits[left] + sortedUnits[right];
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    } 

    // =========================================================================
    // MAIN: WATTWISE SMART ELECTRICITY BILLING SYSTEM
    // =========================================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days in billing cycle: ");
        int n = sc.nextInt();

        // [Module 1 - Estimating Feasibility Given Input Limits]
        if (n <= 0 || n > 100000) {
            System.out.println("Input out of feasible range (1 to 100,000 days).");
            sc.close();
            return;
        }

        // [Module 3 - Arrays as Workhorse Data]
        int[] dailyUnits = new int[n];
        System.out.println("Enter daily electricity consumption (in kWh):");
        for (int i = 0; i < n; i++) {
            dailyUnits[i] = sc.nextInt();
        }

        // [Module 2 - Recursion on Arrays (Sum)]
        int totalUnits = sumUnitsRecursive(dailyUnits, 0);

        // [Module 1 - O(1) Billing & O(n) Peak Optimization]
        double totalBill = calculateSlabBill(totalUnits);
        int peakDayUnits = findPeakUsageOptimized(dailyUnits);

        // [Module 1 & 3 - Time-Space Trade-off + HashMap Pattern]
        System.out.print("Enter target combined spike threshold (kWh) for 2-day alert: ");
        int threshold = sc.nextInt();
        int[] spikeDays = findSpikeDays(dailyUnits, threshold);

        System.out.println("\n--- WattWise Smart Electricity Bill (Modules 1 & 2) ---");
        System.out.println("Total Units Consumed  : " + totalUnits + " kWh");
        System.out.printf("Total Payable Amount             : Rs. %.2f\n", totalBill);
        System.out.println("Peak Daily Usage                 : " + peakDayUnits + " kWh");
        if (spikeDays[0] != -1) {
            System.out.println("Spike Alert : Days " + spikeDays[0] + " and " + spikeDays[1] + " hit " + threshold + " kWh.");
        } else {
            System.out.println("Spike Alert : No two days combined equaled " + threshold + " kWh.");
        }

        // [Module 2 - Recursion on Arrays (Reverse)]
        int[] reversedLog = Arrays.copyOf(dailyUnits, n);
        reverseLogRecursive(reversedLog, 0, n - 1);
        System.out.println("Reversed Daily Log    : " + Arrays.toString(reversedLog));

        // ---------------------------------------------------------------------
        // MODULE 3 DEMOS: PREFIX SUM, SLIDING WINDOW, TWO-POINTER
        // ---------------------------------------------------------------------
        
        int[] prefix = buildPrefixSums(dailyUnits);
        int rangeEnd = Math.min(n, 3);
        System.out.println(" Query (Days 1 to " + rangeEnd + ") : " + queryRangeUsage(prefix, 1, rangeEnd) + " kWh");

        int windowSize = Math.min(n, 3);
        System.out.println(" Max (" + windowSize + "-day sum)  : " + maxUnitsInWindow(dailyUnits, windowSize) + " kWh");

        int[] sortedUnits = Arrays.copyOf(dailyUnits, n);
        Arrays.sort(sortedUnits);
        System.out.println("Sorted Array                     : " + Arrays.toString(sortedUnits));
        System.out.println("Two-Pointer Pair Sum == " + threshold + "       : " + hasPairSumSorted(sortedUnits, threshold));

        sc.close();
    }
}