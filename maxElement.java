public class maxElement {

    static int maxElements(int arr[],int n){
        if(n==1) return arr[0];

        return Math.max(arr[n-1],maxElements(arr,n-1));
    }
    

    public static void main(String args[]){
        int arr[]={1,4,5,6,3,2};
        int n=arr.length;
        System.out.println(maxElements(arr,n));
    }
}
