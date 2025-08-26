public class binarySearch {

    public static int binary_Search(int[] arr,int left,int right,int x){

        if(right>=left){
            int mid=left+(right-left)/2;
            if(arr[mid]==x){
                return mid;
            }
            if(arr[mid]>x)
                return binary_Search(arr,left,mid-1,x);
                return binary_Search(arr,mid+1,right,x);
            
        }
            return -1;
        }

        public static void main(String args[]){
            binarySearch ans=new binarySearch();
            int arr[]={3,5,6,7,4,8};
            int len=arr.length;
            int x=5;
            int result=ans.binary_Search(arr,0,len-1,x);
            if(result==-1)
            System.out.println("The element is not present in the array");
            else
            System.out.println("The element has been found at index"+result);
        }
    }
    

