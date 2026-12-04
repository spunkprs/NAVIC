package microsoft.arrays;

public class FindTheSmallestNumberGivenThreshold {

    private int smallestDivisor = Integer.MAX_VALUE;

    public static void main(String ar[]) {
        FindTheSmallestNumberGivenThreshold unit = new FindTheSmallestNumberGivenThreshold();
        int nums[] = {44,22,33,11,1};
        int threshold = 5;
        System.out.print("Smallest Divisor Given Threshold is " + unit.smallestDivisor(nums,
                threshold));
    }

    public int smallestDivisor(int[] nums, int threshold) {
        int maxNum = 1000000;
        processToComputeSmallestDivisor(nums, threshold, 1, maxNum);
        return smallestDivisor;
    }

    private void processToComputeSmallestDivisor(int[] nums, int threshold, int minNumber, int maxNumber) {
        int midNumber = (minNumber + maxNumber) / 2;
        long sumFetched = fetchSum(nums, midNumber);

        if (sumFetched > threshold && midNumber + 1 <= maxNumber) {
            processToComputeSmallestDivisor(nums, threshold, midNumber + 1, maxNumber);
        } else {
            smallestDivisor = midNumber < smallestDivisor ? midNumber : smallestDivisor;
            if (minNumber != midNumber) {
                processToComputeSmallestDivisor(nums, threshold, minNumber, midNumber - 1);
            }
        }
    }

    private long fetchSum(int[] nums, int number) {
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % number == 0) {
                sum += nums[i]/number;
            } else {
                sum += (nums[i]/number) + 1;
            }
        }
        return sum;
    }
}
