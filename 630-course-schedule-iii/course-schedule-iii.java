class Solution {
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses,(a,b)->Integer.compare(a[1],b[1]));
        PriorityQueue<Integer> pq =new PriorityQueue(Collections.reverseOrder());
        int total=0;
        for(int i=0;i<courses.length;i++){
             int duration=courses[i][0];
             int deadline =courses[i][1];
             total+=duration;
             pq.add(duration);
             if(total>deadline){
                    total-=pq.poll();
             }
        }
        return pq.size();
    }
}