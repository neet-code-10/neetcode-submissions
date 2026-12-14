class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int[] studentsPref = new int[2];
        
        //Tally
        for(int student:students){
            if(student==0){
                studentsPref[0]+=1;
            } else {
                studentsPref[1]+=1;
            }
        }
        int count = sandwiches.length;
        for(int sammie:sandwiches){
            if(studentsPref[sammie] > 0){
                studentsPref[sammie]--;
            } else {
                break;
            }
        }
        return studentsPref[0] + studentsPref[1];
    }
}