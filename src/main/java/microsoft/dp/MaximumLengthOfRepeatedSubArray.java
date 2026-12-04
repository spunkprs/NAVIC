package microsoft.dp;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MaximumLengthOfRepeatedSubArray {

    public static void main(String ar[]) {
        MaximumLengthOfRepeatedSubArray unit = new MaximumLengthOfRepeatedSubArray();
        //int numsOne[] = {1, 2, 3, 2, 1};
        //int numsTwo[] = {3, 2, 1, 4, 7};

        //int numsOne[] = {1, 2, 3, 4, 5};
        //int numsTwo[] = {1, 2, 3, 4, 5};

        int numsOne[] = {0,0,0,0,0,0,1,0,0,0};
        int numsTwo[] = {0,0,0,0,0,0,0,1,0,0};

        System.out.print("Maximum length of repeated subarray is " + unit.findLength(numsOne, numsTwo));
    }

    public int findLength(int[] nums1, int[] nums2) {
        Map<Node, Integer> map = new HashMap<>();
        //return processToFindMaxLengthOfRepeatedSubarray(nums1, 0, nums2, 0, map);
        return processToFindMaxLengthOfRepeatedSubarrayOne(nums1, 0, nums2, 0, map);
    }

    private int processToFindMaxLengthOfRepeatedSubarray(int[] numsOne, int startIndexOne, int[] numsTwo, int startIndexTwo,
                                                         Map<Node, Integer> map) {
        int lengthOne = 0;
        int lengthTwo = 0;
        int lengthThree = 0;

        Node node = new Node(startIndexOne, startIndexTwo);

        if (!map.containsKey(node)) {
            if (startIndexOne < numsOne.length && startIndexTwo < numsTwo.length) {

                int jumpOne = 0;
                int jumpTwo = 0;
                while (startIndexOne + jumpOne < numsOne.length && startIndexTwo + jumpTwo < numsTwo.length &&
                        numsOne[startIndexOne + jumpOne] == numsTwo[startIndexTwo + jumpTwo]) {
                    lengthOne++;
                    jumpOne++;
                    jumpTwo++;
                }

                if (startIndexOne + jumpOne < numsOne.length && startIndexTwo + jumpTwo < numsTwo.length
                        && numsOne[startIndexOne + jumpOne] != numsTwo[startIndexTwo + jumpTwo]) {
                    lengthTwo = processToFindMaxLengthOfRepeatedSubarray(numsOne, startIndexOne + jumpOne, numsTwo,
                            startIndexTwo + jumpTwo + 1, map);
                    lengthThree = processToFindMaxLengthOfRepeatedSubarray(numsOne, startIndexOne + jumpOne + 1, numsTwo,
                            startIndexTwo + jumpTwo, map);
                }
                map.put(node,  Math.max(lengthOne, Math.max(lengthTwo, lengthThree)));
            }
        } else {
            return map.get(node);
        }

        if (map.containsKey(node)) {
            return map.get(node);
        } else {
            return 0;
        }
    }

    private int processToFindMaxLengthOfRepeatedSubarrayOne(int[] numsOne, int startIndexOne, int[] numsTwo, int startIndexTwo,
                                                         Map<Node, Integer> map) {
        int lengthOne = 0;
        int lengthTwo = 0;
        int lengthThree = 0;

        Node node = new Node(startIndexOne, startIndexTwo);

        if (!map.containsKey(node)) {
            if (startIndexOne < numsOne.length && startIndexTwo < numsTwo.length) {

                if (numsOne[startIndexOne] == numsTwo[startIndexTwo]) {
                    lengthOne = processToFindMaxLengthOfRepeatedSubarrayOne(numsOne, startIndexOne + 1, numsTwo,
                            startIndexTwo + 1, map);
                    lengthTwo = processToFindMaxLengthOfRepeatedSubarrayOne(numsOne, startIndexOne, numsTwo,
                            startIndexTwo + 1, map);
                    lengthThree = processToFindMaxLengthOfRepeatedSubarrayOne(numsOne, startIndexOne + 1, numsTwo,
                            startIndexTwo, map);
                    map.put(node,  Math.max(lengthOne, Math.max(lengthTwo, lengthThree)) + 1);
                } else {
                    if (startIndexOne - 1 >= 0 && startIndexTwo - 1 >= 0 && numsOne[startIndexOne - 1] == numsTwo[startIndexTwo - 1]) {
                        return 0;
                    } else if (startIndexOne - 1 >= 0 && startIndexTwo >= 0 && numsOne[startIndexOne - 1] == numsTwo[startIndexTwo]) {
                        return 0;
                    } else if (startIndexOne >= 0 && startIndexTwo - 1 >= 0 && numsOne[startIndexOne] == numsTwo[startIndexTwo - 1]) {
                        return 0;
                    } else {
                        lengthTwo = processToFindMaxLengthOfRepeatedSubarrayOne(numsOne, startIndexOne, numsTwo,
                                startIndexTwo + 1, map);
                        lengthThree = processToFindMaxLengthOfRepeatedSubarrayOne(numsOne, startIndexOne + 1, numsTwo,
                                startIndexTwo, map);
                        map.put(node, Math.max(lengthTwo, lengthThree));
                    }
                }
            }
        } else {
            return map.get(node);
        }

        if (map.containsKey(node)) {
            return map.get(node);
        } else {
            return 0;
        }
    }

    static class Node {
        private int indexOne;
        private int indexTwo;

        public Node(int indexOne, int indexTwo) {
            this.indexOne = indexOne;
            this.indexTwo = indexTwo;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Node node = (Node) o;
            return indexOne == node.indexOne && indexTwo == node.indexTwo;
        }

        @Override
        public int hashCode() {
            return Objects.hash(indexOne, indexTwo);
        }
    }
}
