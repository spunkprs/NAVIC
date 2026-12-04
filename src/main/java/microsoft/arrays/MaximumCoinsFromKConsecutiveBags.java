package microsoft.arrays;

import java.util.TreeSet;

public class MaximumCoinsFromKConsecutiveBags {

    public long maximumCoins(int[][] coins, int k) {
        TreeSet<Node> treeSet = prepareTreeSet(coins);
        int indexOne = 1;
        int indexTwo = k;

        long maxCoinsCollectedSoFar = 0;

        while (!treeSet.isEmpty()) {
            Node node = treeSet.pollFirst();

            int leftIndex = node.leftIndex;
            int rightIndex = node.rightIndex;

            if (indexTwo > rightIndex) {
                maxCoinsCollectedSoFar += (rightIndex - leftIndex + 1) * node.coinCount;
            } else {

            }
        }
        return 0;
    }

    private TreeSet<Node> prepareTreeSet(int[][] coins) {
        TreeSet<Node> treeSet = new TreeSet<>((a, b) -> {
            return a.leftIndex < b.leftIndex ? -1 : a.leftIndex > b.leftIndex ? 1 : 0;
        });

        for (int i = 0; i < coins.length; i++) {
            int leftIndex = coins[i][0];
            int rightIndex = coins[i][1];
            int coinCount = coins[i][2];

            Node node = new Node(leftIndex, rightIndex, coinCount);
            treeSet.add(node);
        }
        return treeSet;
    }


    static class Node {
        private int leftIndex;
        private int rightIndex;
        private int coinCount;

        public Node(int leftIndex, int rightIndex, int coinCount) {
            this.leftIndex = leftIndex;
            this.rightIndex = rightIndex;
            this.coinCount = coinCount;
        }
    }
}
