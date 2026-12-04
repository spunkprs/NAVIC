package graph.topologicalsort;

import java.util.Stack;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class CourseScheduleTwo {

    private boolean shallContinue = true;

    private Stack<Integer> orderOfNodes = new Stack();
    private Set<Integer> globalVisitedNodes = new HashSet();
    private Set<Integer> pathVisitedNodes = new HashSet();

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if (prerequisites.length == 0) {
            return prepareCoursesInAnyOrder(numCourses);
        } else {
            Map<Integer, List<Integer>> adjacencyMapList = prepareAdjacencyListMap(prerequisites);
            for (Integer parentNode : adjacencyMapList.keySet()) {
                pathVisitedNodes.add(parentNode);
                processToExploreNodesInDFSFashion(parentNode, adjacencyMapList);
            }
            if (!shallContinue) {
                int emptyArray []= {};
                return emptyArray;
            }
            return prepareFinalResultOfNodes(numCourses);
        }
    }

    private int[] prepareFinalResultOfNodes(int numCourses) {
        int result [] = new int[numCourses];
        int index = 0;
        for (int i = 0; i < numCourses; i++) {
            if (!globalVisitedNodes.contains(i)) {
                result[index] = i;
                index++;
            }
        }
        while (!orderOfNodes.empty()) {
            int node = orderOfNodes.peek();
            result[index] = node;
            orderOfNodes.pop();
            index++;
        }
        return result;
    }

    private void processToExploreNodesInDFSFashion(int parentNode, Map<Integer, List<Integer>> adjacencyMapList) {
        if (!globalVisitedNodes.contains(parentNode)) {
            pathVisitedNodes.add(parentNode);
            if (adjacencyMapList.containsKey(parentNode)) {
                for (Integer childNode : adjacencyMapList.get(parentNode)) {
                    if (!pathVisitedNodes.contains(childNode) && shallContinue) {
                        processToExploreNodesInDFSFashion(childNode, adjacencyMapList);
                    } else {
                        shallContinue = false;
                    }
                }
            }
            globalVisitedNodes.add(parentNode);
            orderOfNodes.add(parentNode);
        }
        pathVisitedNodes.remove(parentNode);
    }

    private int[] prepareCoursesInAnyOrder(int numCourses) {
        int result [] = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            result[i] = i;
        }
        return result;
    }

    private Map<Integer, List<Integer>> prepareAdjacencyListMap(int [][] prerequisites) {
        Map<Integer, List<Integer>> adjacencyMapList = new HashMap();
        for (int i = 0; i < prerequisites.length; i++) {
            if (!adjacencyMapList.containsKey(prerequisites[i][1])) {
                List<Integer> list = new ArrayList();
                list.add(prerequisites[i][0]);
                adjacencyMapList.put(prerequisites[i][1], list);
            } else {
                adjacencyMapList.get(prerequisites[i][1]).add(prerequisites[i][0]);
            }
        }
        return adjacencyMapList;
    }
}
