//https://www.geeksforgeeks.org/problems/find-the-smallest-and-second-smallest-element-in-an-array3226/1
class Solution {
    int smallest(int a[],int n,int min){
        int res=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(a[i]<res && a[i]!=min){
                res=a[i];
            }
        }
        return res;
    }
    public int[] minAnd2ndMin(int a[]) {
        // code here
        int n = a.length;
        int min1=smallest(a,n,Integer.MAX_VALUE);
        int min2=smallest(a,n,min1);
        if(min1==Integer.MAX_VALUE || min2==Integer.MAX_VALUE){
             return new int[] {-1,-1};
        }
        return new int[] {min1,min2};
    }

  //https://www.geeksforgeeks.org/problems/find-minimum-and-maximum-element-in-an-array4428/1
class Solution {
    public Pair<Integer, Integer> getMinMax(int[] arr) {
        // Code Here
        int num1 = arr[0];
        int num2 = arr[0];
        
        for (int i = 0; i < arr.length; i++) {
            if (num1 > arr[i]) {
                num1 = arr[i];
            }
            if (num2 < arr[i]) {
                num2 = arr[i];
            }
        }
        
        return new Pair<>(num1, num2);
    }
}

  //https://www.geeksforgeeks.org/problems/print-alternate-elements-of-an-array/1
class Solution {
    // function to print alternate elements of an array
    public ArrayList<Integer> getAlternates(int arr[]) {
        // Code Here
         ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < arr.length; i += 2) {
            ans.add(arr[i]);
        }
        return ans;
    }
}
}
