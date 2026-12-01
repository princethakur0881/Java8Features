package RecursionAdvance;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Question1 {
    static int binarySearch(int arr[],int target,int low,int high){
        if(low<=high){
            int mid = low+(high-low)/2;
            if(mid<target){
                return binarySearch(arr,target,mid+1,high);
            }
            else if(mid>target){
                return binarySearch(arr,target,low,mid-1);
            }
            else{
                return mid;
            }
        }
        return -1;
    }
    void main() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = Integer.parseInt(br.readLine());
        }
        int target = Integer.parseInt(br.readLine());
        br.close();
        System.out.println(binarySearch(arr,target,0,arr.length-1));
    }
}
