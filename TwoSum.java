import java.util.*;
public class TwoSum {
	public static int[] twosum(int[]arr,int target) {
		Map<Integer,Integer>neww=new HashMap<>();
		int[]ans=new int[2];
		for(int i=0;i<arr.length;i++) {
			if(neww.containsKey(target-arr[i])) {
				ans[0]=i;
				ans[1]=neww.get(target-arr[i]);
				return ans;
			}
			else {
				neww.put(arr[i],i);
			}
		}
		return ans;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {2, 7, 11, 15};
		int target = 9;
        int[]arrr=(twosum(arr,target));
        System.out.println("["+arrr[0]+","+arrr[1]+"]");

	}

}
