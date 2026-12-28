class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // Adjacency list
        Map<Integer, Set<Integer>> course2Prereq = new HashMap<>();
        Map<Integer, Set<Integer>> reversed = new HashMap<>();
        
        for(int i = 0; i < numCourses; i++){
            course2Prereq.put(i, new HashSet<Integer>());
            reversed.put(i, new HashSet<Integer>());
        }

        // Each course gets their prereqs
        for(int[] prereq:prerequisites){
            int course = prereq[0];
            int depend = prereq[1];

            course2Prereq.get(course).add(depend);
            reversed.get(depend).add(course);
        }

        Deque<Integer> reached = new ArrayDeque<>();
        for(int i = 0; i < numCourses; i++){
            if(course2Prereq.get(i).isEmpty()){
                reached.add(i);
            }
        }


        int total = 0;
        while(!reached.isEmpty() ){
            // Course not depended on
            int reachable = reached.remove();
            course2Prereq.remove(reachable);
            total++;

            // Courses dependent on this one
            for(int course:reversed.get(reachable)){
                if(course2Prereq.get(course).remove(reachable)){
                    if(course2Prereq.get(course).isEmpty()){
                        reached.add(course);
                    }
                }
            }
        }
        return total == numCourses;
    }
}
