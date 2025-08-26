public class minElements {
    static int minElements(int arr[],int n){
        if(n==1) return arr[0];

        return Math.min(arr[n-1],minElements(arr,n-1));
    }
    

    public static void main(String args[]){
        int arr[]={1,4,5,6,3,2};
        int n=arr.length;
        System.out.println(minElements(arr,n));
    }
}

    
    

