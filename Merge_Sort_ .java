import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void merge_sort(int[] numbers){
        int n=numbers.length;
        if(n<2) return ;
        int mid_index=n/2;
        int[] leftHalf=new int[mid_index];
        int[] rightHalf=new int[n-mid_index];
        
        for(int i=0;i<mid_index;i++){
            leftHalf[i]=numbers[i];
        }
        
        for(int i=mid_index;i<n;i++){
            rightHalf[i-mid_index]=numbers[i];
        }
        merge_sort(leftHalf);
        merge_sort(rightHalf);
        merge(numbers,leftHalf,rightHalf);
        
        
    }
    
    public static void merge(int[] numbers,int[] leftHalf,int[] rightHalf){
        
        int leftSize=leftHalf.length;
        int rightSize=rightHalf.length;
        
        int i=0,j=0,k=0;
        
        
        while(i<leftSize && j<rightSize){
            if(leftHalf[i]<=rightHalf[j]){
                numbers[k]=leftHalf[i];
                i++;
            }
            else{
                numbers[k]=rightHalf[j];
                j++;
            }
            k++;
        }
        
        while(i<leftSize){
            numbers[k]=leftHalf[i];
            i++;
            k++;
        }
        while(j<rightSize){
            numbers[k]=rightHalf[j];
            j++;
            k++;
        }
        
        
    }
    
    
   
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] numbers=new int[n];
		for(int i=0;i<n;i++){
		    int num=sc.nextInt();
		    numbers[i]=num;
		}
	  
	    System.out.println(Arrays.toString(numbers));
	    merge_sort(numbers);
	    System.out.println(Arrays.toString(numbers));
        
	}
}
