class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Deque<Integer> studentsLine = new ArrayDeque<>();
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i= 0; i<students.length; i++){
            studentsLine.offer(students[i]);
            stack.offer(sandwiches[i]);
        }

        int lastPass = 0;
        do{
            lastPass = studentsLine.size();
            for(int i = 0; i < lastPass; i++){
                int student = studentsLine.poll();
                if(stack.peek() == student){
// System.out.println("matched " + student);
                    stack.pop();
                } else {
// System.out.println("mismatched and requeuing " + student);
                    studentsLine.offer(student);
                }
            }
            // System.out.println(studentsLine);
            // System.out.println(stack);
        } while(!studentsLine.isEmpty() && lastPass > studentsLine.size());

        return studentsLine.size();
    }
}