import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    
    public static void bubble_sort(int[] numbers){
        for(int i=0;i<numbers.length;i++){
            for(int j=i+1;j<numbers.length;j++){
                if(numbers[i]>numbers[j]){
                    int temp=numbers[i];
                    numbers[i]=numbers[j];
                    numbers[j]=temp;
                }
            }
        }
    }
    
    public static void selection_sort(int[] numbers){
        for(int i=0;i<numbers.length-1;i++){
            int min=numbers[i];
            int index=i;
            
            for(int j=i+1;j<numbers.length;j++){
                if(numbers[j]<min){
                    min=numbers[j];
                    index=j;
                }
            }
            int temp=numbers[index];
            numbers[index]=numbers[i];
            numbers[i]=temp;
        }
    }
    
    
    public static void insertion_sort(int[] numbers){
        for(int i=1;i<numbers.length;i++){
            int key=numbers[i];
            int j=i-1;
            
            while(j>=0 && key<numbers[j]){
                numbers[j+1]=numbers[j];
                j--;
            }
            numbers[j+1]=key;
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
	    insertion_sort(numbers);
	    System.out.println(Arrays.toString(numbers));
        
	}
}
