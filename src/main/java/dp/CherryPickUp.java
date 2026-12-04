package dp;

import java.util.*;

public class CherryPickUp {

    public int cherryPickupOne(int grid[][]) {

        if (grid[0][0] == -1 || grid[grid.length - 1][grid[0].length - 1] == -1) {
            return 0;
        }

        //Phase 1 --> moving from 0, 0 to n-1, n-1
        int intermittentGrid[][] = new int[grid.length - 1][grid[0].length - 1];
        int numOneTemp = 0;
        int numOneMax = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (i == 0 && j == 0) {
                    intermittentGrid[i][j] = grid[i][j];
                } else {
                    if (grid[i][j] != -1) {

                        if (j - 1 >= 0) {
                            numOneTemp = intermittentGrid[i][j - 1] + grid[i][j] > numOneTemp ?  intermittentGrid[i][j - 1] + grid[i][j] : numOneTemp;
                        }

                        if (i - 1 >= 0) {
                            numOneTemp = intermittentGrid[i-1][j] + grid[i][j] > numOneTemp ?  intermittentGrid[i-1][j] + grid[i][j] : numOneTemp;
                        }
                        intermittentGrid[i][j] = numOneTemp;
                        numOneMax = numOneTemp > numOneMax ? numOneTemp : numOneMax;
                        numOneTemp = 0;
                    }
                }
            }
        }

        if (numOneMax > 0) {
            //Phase 2 --> Collecting selecting cherries && reduce the count from the main grid
            Node startNode = new Node(grid.length - 1, grid[0].length - 1);
            Queue<Node> queue = new LinkedList<>();

            queue.add(startNode);
            while (!queue.isEmpty()) {
                Node peekedNode = queue.peek();
                if (grid[peekedNode.xCoordinate][peekedNode.yCoordinate] == 1) {
                    grid[peekedNode.xCoordinate][peekedNode.yCoordinate] = 0;
                }
                for (Node predecessor : fetchPredecessors(peekedNode, intermittentGrid)) {
                    queue.add(predecessor);
                }
                queue.poll();
            }
        }

        //Phase 3 --> Moving from target(n-1, n-1) to source(0, 0) to receive any pending cherries
        int numTwoTemp = 0;
        int numTwoMax = 0;
        intermittentGrid = new int[grid.length - 1][grid[0].length - 1];
        for (int i = grid.length - 1; i >= 0; i--) {
            for (int j = grid[0].length - 1; j >= 0; j--) {
                if (i == grid.length - 1 && j == grid[0].length - 1) {
                    intermittentGrid[i][j] = grid[i][j];
                } else {
                    if (grid[i][j] != -1) {
                        if (j + 1 < grid[0].length) {
                            numTwoTemp = intermittentGrid[i][j + 1] + grid[i][j] > numTwoTemp ?  intermittentGrid[i][j + 1] + grid[i][j] : numTwoTemp;
                        }

                        if (i + 1 < grid.length) {
                            numTwoTemp = intermittentGrid[i+1][j] + grid[i][j] > numTwoTemp ?  intermittentGrid[i+1][j] + grid[i][j] : numTwoTemp;
                        }
                        intermittentGrid[i][j] = numTwoTemp;
                        numTwoMax = numTwoTemp > numTwoMax ? numTwoTemp : numTwoMax;
                        numTwoTemp = 0;
                    }
                }
            }
        }
        return numOneMax + numTwoMax;
    }

    private List<Node> fetchPredecessors(Node peekedNode, int[][] intermittentGrid) {
        List<Node> predecessors = new ArrayList<>();
        Node nodeOne = null;
        Node nodeTwo = null;
        if (peekedNode.xCoordinate - 1 >= 0 && intermittentGrid[peekedNode.xCoordinate - 1][peekedNode.yCoordinate] > 0) {
            nodeOne = new Node(peekedNode.xCoordinate - 1, peekedNode.yCoordinate);
        }

        if (peekedNode.yCoordinate - 1 >= 0 && intermittentGrid[peekedNode.xCoordinate][peekedNode.yCoordinate - 1] > 0) {
            nodeTwo = new Node(peekedNode.xCoordinate, peekedNode.yCoordinate - 1);
        }

        if (nodeOne == null && nodeTwo != null) {
            predecessors.add(nodeTwo);
        } else if (nodeOne != null && nodeTwo == null) {
            predecessors.add(nodeOne);
        } else if (nodeOne != null && nodeTwo != null) {
            if (intermittentGrid[nodeOne.xCoordinate][nodeOne.yCoordinate] >= intermittentGrid[nodeTwo.xCoordinate][nodeTwo.yCoordinate]) {
                predecessors.add(nodeOne);
            } else {
                predecessors.add(nodeTwo);
            }
        }
        return predecessors;
    }

    static class Node {
        private int xCoordinate;
        private int yCoordinate;
        private int value;

        public Node(int xCoordinate, int yCoordinate) {
            this.xCoordinate = xCoordinate;
            this.yCoordinate = yCoordinate;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Node node = (Node) o;
            return xCoordinate == node.xCoordinate && yCoordinate == node.yCoordinate;
        }

        @Override
        public int hashCode() {
            return Objects.hash(xCoordinate, yCoordinate);
        }
    }

    public int cherryPickup(int[][] grid) {
        Map<Pair, Data> map = new HashMap<Pair, Data>();
        Pair destination = new Pair(grid.length - 1, grid.length - 1);
        if (grid[grid.length - 1][grid.length - 1] == 0) {
            map.put(destination, new Data(0, true));
        } else if (grid[grid.length - 1][grid.length - 1] == 1) {
            map.put(destination, new Data(1, true));
        }

        Pair source = new Pair(0, 0);
        Data countOne = collectCherriesWhenMovingTopToBottom(grid, map, source);
        if (countOne.isPathPossible) {
            restructureGrid(map, source, grid);
        }
        map = new HashMap<Pair, Data>();
        Pair destinationOne = new Pair(0, 0);
        if (grid[0][0] == 0) {
            map.put(destinationOne, new Data(0, true));
        } else if (grid[0][0] == 1) {
            map.put(destinationOne, new Data(1, true));
            //grid[0][0] = 0;
        }
        Data countTwo = collectCherriesWhenMovingBottomToTop(grid, map, new Pair(grid.length - 1, grid.length - 1));
        return countOne.value + countTwo.value;
    }

    private void restructureGrid(Map<Pair, Data> map, Pair source, int grid[][]) {
        int x = source.x;
        int y = source.y;
        if (grid[x][y] == 1) {
            grid[x][y] = 0;
        }
        while (x != grid.length - 1 || y != grid.length - 1) {
            Pair rightChild = null;
            Pair bottomChild = null;
            if (y + 1 <= grid.length - 1) {
                rightChild = new Pair(x, y + 1);
                if (!map.containsKey(rightChild)) {
                    rightChild = null;
                }
            }

            if (x + 1 <= grid.length - 1) {
                bottomChild = new Pair(x + 1, y);
                if (!map.containsKey(bottomChild)) {
                    bottomChild = null;
                }
            }

            if (rightChild != null && bottomChild != null) {
                Data valOne = map.get(rightChild);
                Data valTwo = map.get(bottomChild);

                if (valOne.isPathPossible && valTwo.isPathPossible && valTwo.value >= valOne.value) {
                    x = x + 1;
                    if (grid[x][y] == 1) {
                        grid[x][y] = 0;
                    }
                } else if (valOne.isPathPossible && valTwo.isPathPossible && valTwo.value < valOne.value) {
                    y = y + 1;
                    if (grid[x][y] == 1) {
                        grid[x][y] = 0;
                    }
                } else if (!valOne.isPathPossible && valTwo.isPathPossible) {
                    x = x + 1;
                    if (grid[x][y] == 1) {
                        grid[x][y] = 0;
                    }
                } else if (valOne.isPathPossible && !valTwo.isPathPossible) {
                    y = y + 1;
                    if (grid[x][y] == 1) {
                        grid[x][y] = 0;
                    }
                }
                continue;
            }

            if (bottomChild == null && rightChild != null && map.get(rightChild).isPathPossible) {
                y = y + 1;
                if (grid[x][y] == 1) {
                    grid[x][y] = 0;
                }
                continue;
            }

            if (bottomChild != null && rightChild == null && map.get(bottomChild).isPathPossible) {
                x = x + 1;
                if (grid[x][y] == 1) {
                    grid[x][y] = 0;
                }
                continue;
            }
        }

        if (grid[grid.length - 1][grid.length - 1] == 1) {
            grid[grid.length - 1][grid.length - 1] = 0;
        }
    }

    private Data collectCherriesWhenMovingBottomToTop(int[][] grid, Map<Pair, Data> map, Pair source) {
        List<Pair> children = null;
        if (!map.containsKey(source)) {
            int collectedCherries = 0;
            children = fetchChilrenWhenMovingBottomToTop(source, grid);
            if (children.size() > 0) {
                for (Pair child : children) {
                    Data data = collectCherriesWhenMovingBottomToTop(grid, map, child);
                    if (data.isPathPossible) {
                        int count = data.value;
                        if (count >= collectedCherries) {
                            collectedCherries = count;
                        }
                        if (grid[source.x][source.y] == 1) {
                            map.put(source, new Data(collectedCherries + 1, true));
                        } else {
                            map.put(source, new Data(collectedCherries, true));
                        }
                    }
                }
                if (!map.containsKey(source)) {
                    map.put(source, new Data(0, false));
                }
            } else {
                map.put(source, new Data(0, false));
            }
        }
        return map.get(source);
    }

    private List<Pair> fetchChilrenWhenMovingBottomToTop(Pair source, int[][] grid) {
        List<Pair> children = new ArrayList<Pair>();
        int x = source.x;
        int y = source.y;

        if (x - 1 <= grid.length - 1 && x - 1 >= 0 && grid[x - 1][y] != -1) {
            Pair p = new Pair(x - 1, y);
            children.add(p);
        }

        if (y - 1 <= grid.length - 1 && y - 1 >= 0 && grid[x][y - 1] != -1) {
            Pair p = new Pair(x, y - 1);
            children.add(p);
        }
        return children;
    }

    private Data collectCherriesWhenMovingTopToBottom(int[][] grid, Map<Pair, Data> map, Pair source) {
        List<Pair> children = null;
        if (!map.containsKey(source)) {
            int collectedCherries = 0;
            children = fetchChilrenWhenMovingTopToBottom(source, grid);
            if (children.size() > 0) {
                for (Pair child : children) {
                    Data data = collectCherriesWhenMovingTopToBottom(grid, map, child);
                    if (data.isPathPossible) {
                        int count = data.value;
                        if (count >= collectedCherries) {
                            collectedCherries = count;
                        }
                        if (grid[source.x][source.y] == 1) {
                            map.put(source, new Data(collectedCherries + 1, true));
                        } else {
                            map.put(source, new Data(collectedCherries, true));
                        }
                    }
                    }
                    if (!map.containsKey(source)) {
                    map.put(source, new Data(0, false));
                    }
            } else {
                map.put(source, new Data(0, false));
            }
        }
        return map.get(source);
    }

    private List<Pair> fetchChilrenWhenMovingTopToBottom(Pair source, int[][] grid) {
        List<Pair> children = new ArrayList<Pair>();
        int x = source.x;
        int y = source.y;

        if (x + 1 <= grid.length - 1 && grid[x + 1][y] != -1) {
            Pair p = new Pair(x + 1, y);
            children.add(p);
        }

        if (y + 1 <= grid.length - 1 && grid[x][y + 1] != -1) {
            Pair p = new Pair(x, y + 1);
            children.add(p);
        }
        return children;
    }

    class Pair {
        int x,y;
        Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Pair pair = (Pair) o;
            return x == pair.x &&
                    y == pair.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    class Data {
        int value;
        boolean isPathPossible;
        Data(int value, boolean isPathPossible) {
            this.value = value;
            this.isPathPossible = isPathPossible;
        }
    }
}
