package RecursionAdvance;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Question2 {
    static  void printAllSubsets(int[] arr,ArrayList<Integer> list,int i){
        if(i==arr.length){
            for(int n:list){
                if(list.size()==0){
                    System.out.print("List is null");
                }
                System.out.print(n+" ");
            }
            System.out.println();
            return;
        }
        //include call stack in list
        list.add(arr[i]);
        printAllSubsets(arr,list,i+1);
        //exclude call stack in list
        list.remove(list.size()-1);
        printAllSubsets(arr,list,i+1);
    }
    void main() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int arr[] =  new int[n];
        for(int i=0;i<n;i++){
            arr[i] = Integer.parseInt(br.readLine());
        }

        br.close();
        ArrayList<Integer> ans = new ArrayList<>();
        printAllSubsets(arr,ans,0);
    }
}
