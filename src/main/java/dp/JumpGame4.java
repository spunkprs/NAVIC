package dp;


import java.util.*;

/**
 Given an array of integers arr, you are initially positioned at the first index of the array.

 In one step you can jump from index i to index:

 i + 1 where: i + 1 < arr.length.
 i - 1 where: i - 1 >= 0.
 j where: arr[i] == arr[j] and i != j.
 Return the minimum number of steps to reach the last index of the array.

 Notice that you can not jump outside of the array at any time.

 Constraints:--

 1.) 1 <= arr.length <= 5 * pow(10,4)
 -pow(10,8) <= arr[i] <= pow(10,8)

 Source : Leetcode
 * */

public class JumpGame4 {

    public static void main(String ar[]) {

        JumpGame4 unit = new JumpGame4();
        int arr[] = {7,6,9,6,9,6,9,7};
        System.out.println("Minimum number of jumps to reach end from start index 0 : " + unit.minJumps(arr));
    }

    public int minJumps(int[] arr) {
        if (arr.length == 0) {
            return 0;
        } else {
            Map<Integer, Integer> minimumJumpMap = new HashMap<>();
            Set<Integer> visitedIndexes = new HashSet<>();
            minimumJumpMap.put(arr.length - 1, 0);
            visitedIndexes.add(arr.length - 1);
            processToFindMimimumJumps(arr, visitedIndexes, minimumJumpMap);
            return minimumJumpMap.get(0);
        }
    }

    private void processToFindMimimumJumps(int[] arr, Set<Integer> visitedIndexes, Map<Integer, Integer> minimumJumpMap) {
        int minimumJumps = Integer.MAX_VALUE;
        for (int index = arr.length - 2; index >= 0; index--) {
            List<Integer> children = fetchPossibleChildrenInAllDirections(index, arr);
            visitedIndexes.add(index);
            for (Integer child : children) {
                if (minimumJumpMap.containsKey(child)) {
                    minimumJumps = minimumJumpMap.get(child) + 1 < minimumJumps ? minimumJumpMap.get(child) + 1 : minimumJumps;
                } else {
                    List<Integer> childrenInFwdDirection = fetchPossibleChildrenInForwardDirection(child, arr);
                    for (Integer childFwd : childrenInFwdDirection) {
                        minimumJumps = minimumJumpMap.get(childFwd) + 2 < minimumJumps ? minimumJumpMap.get(childFwd) + 2 : minimumJumps;
                    }
                }
                minimumJumpMap.put(index, minimumJumps);
            }
            minimumJumps = Integer.MAX_VALUE;
        }
    }

    private List<Integer> fetchPossibleChildrenInAllDirections(int parentIndex, int[] arr) {
        List<Integer> children = new ArrayList<>();
        if (parentIndex - 1 >= 0) {
            children.add(parentIndex - 1);
        }

        if (parentIndex + 1 < arr.length) {
            children.add(parentIndex + 1);
        }

        for (int j = parentIndex + 2; j < arr.length; j++) {
            if (arr[parentIndex] == arr[j]) {
                children.add(j);
            }
        }
        return children;
    }

    private List<Integer> fetchPossibleChildrenInForwardDirection(int parentIndex, int[] arr) {
        List<Integer> children = new ArrayList<>();
        for (int j = parentIndex + 2; j < arr.length; j++) {
            if (arr[parentIndex] == arr[j]) {
                children.add(j);
            }
        }
        return children;
    }
}
