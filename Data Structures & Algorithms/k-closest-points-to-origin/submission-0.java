class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
		Comparator<int[]> distanceComparator = new Comparator<int[]>() {

			@Override
			public int compare(int[] o1, int[] o2) {
				double d1 = getDistance(o1);
				double d2 = getDistance(o2);
				
				return d1<d2?-1:d1==0?0:1;
			}
			 
		};
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(distanceComparator.reversed());

        for(int[] point:points){
            maxHeap.offer(point);
            if(maxHeap.size()>k){
                maxHeap.poll();
            }
        }

        return  maxHeap.toArray(new int[0][]);
    }

    static double getDistance(int[] coord){
        return Math.sqrt( Math.pow(coord[0], 2) +Math.pow(coord[1], 2)  );
    }
}
