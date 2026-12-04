package leetcode75.dp;

import java.util.*;

/**
Problem : 1043
Given an integer array arr, partition the array into (contiguous) subarrays of length at most k. After partitioning,
each subarray has their values changed to become the maximum value of that subarray.

Return the largest sum of the given array after partitioning. Test cases are generated so that the answer fits in a 32-bit integer

Constraints:-

a.) 1 <= arr.length <= 500
b.) 0 <= arr[i] <= 10^9
c.) 1 <= k <= arr.length

 * */

public class PartitionArrayForMaximumSum {

    public static void main(String ar[]) {
        PartitionArrayForMaximumSum unit = new PartitionArrayForMaximumSum();
        int arr[] = {1,15,7,9,2,5,10};
        int k = 3;

        //int arr[] = {1,4,1,5,7,3,6,1,9,9,3};
        //int k = 4;
        System.out.println("Maximum Sum post partition is " + unit.maxSumAfterPartitioning(arr, k));
    }

    public int maxSumAfterPartitioning(int[] arr, int k) {
        if (k == 1) {
            return sumUpEntireArray(arr);
        } else if (k == arr.length) {
            return findMaxElementInArray(arr) * arr.length;
        } else {
            Map<Pair, Integer> mapOne = new HashMap<>();
            Map<Pair, Integer> mapTwo = new HashMap<>();
            //return processToComputeMaxSum(arr, k, mapOne, mapTwo, new Pair(-1, -1));
            return processToComputeMaxSumOne(arr, k, mapOne, mapTwo, -1, -1);
        }
    }

    private int processToComputeMaxSum(int[] arr, int k, Map<Pair, Integer> mapOne, Map<Pair, Integer> mapTwo, Pair parent) {
            int startIndex = parent.rightIndex + 1;
            int j = startIndex;
            int limit = Math.min(startIndex + k - 1, arr.length - 1);
            int result = 0;

                while (j <= limit) {
                    Pair childPair = new Pair(startIndex, j);
                    if (!mapOne.containsKey(childPair)) {
                        populateMapOne(mapOne, childPair, arr);
                    }

                    if (!mapTwo.containsKey(childPair)) {
                        int intermittentResult = processToComputeMaxSum(arr, k, mapOne, mapTwo, childPair);
                        if (intermittentResult > 0) {
                            mapTwo.put(childPair, intermittentResult);
                        }
                        result = Math.max(result, intermittentResult);
                    } else {
                        result = Math.max(result, mapTwo.get(childPair));
                    }
                    j++;
                }
                if (parent.rightIndex >= 0 && parent.leftIndex >= 0) {
                    int val = mapOne.get(parent);
                    int distance = parent.rightIndex - parent.leftIndex + 1;
                    result += val * distance;
                }
                mapTwo.put(parent, result);
                return result;
    }

    private int processToComputeMaxSumOne(int[] arr, int k, Map<Pair, Integer> mapOne, Map<Pair, Integer> mapTwo, int startIndex, int endIndex) {
        int result = 0;

        if (startIndex > endIndex) {
            return 0;
        }
        if (startIndex == -1) {
            for (int i = 0; i < k; i++) {
                Pair p = new Pair(0, i);
                if (!mapTwo.containsKey(p)) {
                    if (p.leftIndex == p.rightIndex) {
                        mapOne.put(p, arr[p.leftIndex]);
                    }
                    int sumReceived = processToComputeMaxSumOne(arr, k, mapOne, mapTwo, i + 1, Math.min(arr.length - 1, k));
                    int intermittentResult = 0;
                    if (p.leftIndex == p.rightIndex) {
                        intermittentResult += sumReceived + mapOne.get(p);
                        mapTwo.put(p, intermittentResult);
                        result = Math.max(result, intermittentResult);
                    } else {
                        int biggestValue = mapOne.get(new Pair(0, i - 1)) > arr[i] ? mapOne.get(new Pair(0, i - 1)) : arr[i];
                        intermittentResult += sumReceived + (i + 1) * biggestValue;
                        mapTwo.put(p, intermittentResult);
                        result = Math.max(result, intermittentResult);
                    }
                }
            }
        } else {
            if (startIndex == endIndex) {
                mapOne.put(new Pair(startIndex, endIndex), arr[startIndex]);
                mapTwo.put(new Pair(startIndex, endIndex), arr[startIndex]);
                return arr[startIndex] + processToComputeMaxSumOne(arr, k, mapOne, mapTwo, startIndex + 1, Math.min(arr.length - 1, startIndex + k));
            } else {
                if (mapTwo.containsKey(new Pair(startIndex, endIndex))) {
                    result = mapTwo.get(new Pair(startIndex, endIndex));
                } else {
                    for (int i = startIndex; i <= endIndex; i++) {
                        Pair p = new Pair(startIndex, i);
                        if (!mapTwo.containsKey(p)) {
                            int sumReceived = processToComputeMaxSumOne(arr, k, mapOne, mapTwo, i + 1, Math.min(arr.length - 1, i + k));
                            int biggestValue = mapOne.get(new Pair(startIndex, i - 1)) > arr[i] ? mapOne.get(new Pair(startIndex, i -1)) : arr[i];
                            mapOne.put(p, biggestValue);
                            mapTwo.put(p, sumReceived);
                            result = Math.max(result, sumReceived);
                        } else {
                            int sumReceived = mapTwo.get(p);
                            result = Math.max(result, sumReceived);
                        }
                    }
                    int biggestValue = mapOne.get(new Pair(startIndex, endIndex - 1));
                    biggestValue = Math.max(biggestValue, arr[endIndex]);
                    result += (endIndex - startIndex + 1) * biggestValue;
                    mapTwo.put(new Pair(startIndex, endIndex), result);
                    mapOne.put(new Pair(startIndex, endIndex), biggestValue);
                }
            }
        }
        return result;
    }

    private void populateMapOne(Map<Pair, Integer> mapOne, Pair p, int[] arr) {
        int startIndex = p.leftIndex;
        int endIndex = p.rightIndex;

        if (startIndex == endIndex) {
            mapOne.put(p, arr[startIndex]);
        } else {
            Pair existingPair = new Pair(startIndex, endIndex - 1);
            if (mapOne.containsKey(existingPair)) {
                int value = mapOne.get(existingPair);
                mapOne.put(p, value < arr[endIndex] ? arr[endIndex] : value);
            }
        }
    }

    private int sumUpEntireArray(int[] arr) {
        int result = 0;
        for (int i = 0; i < arr.length; i++) {
            result += arr[i];
        }
        return result;
    }

    private int findMaxElementInArray(int[] arr) {
        int result = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            result = arr[i] > result ? arr[i] : result;
        }
        return result;
    }

    static class Pair {
        private int leftIndex;
        private int rightIndex;

        public Pair(int leftIndex, int rightIndex) {
            this.leftIndex = leftIndex;
            this.rightIndex = rightIndex;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Pair pair = (Pair) o;
            return leftIndex == pair.leftIndex && rightIndex == pair.rightIndex;
        }

        @Override
        public int hashCode() {
            return Objects.hash(leftIndex, rightIndex);
        }
    }
}
