package Problems;

public class twoSum {
    public static void main(){
        int arr[] = {2,7,3,6};
        int target = 9;
        int arr2[] = findTwoSum(arr,target);
        return;
    }

    public static int[] findTwoSum(int arr[], int target){
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==target){
                    System.out.print(i+",");
                    System.out.print(j);
                }
            }
        }
        return new int[]{-1,-1};
    }
}
