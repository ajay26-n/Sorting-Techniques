import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void quick_sort(int[] numbers,int lowIndex,int highIndex){
        if(lowIndex>=highIndex){
            return ;
        }
        
        int pivot=numbers[highIndex];
        int left_pointer=lowIndex;
        int right_pointer=highIndex-1;
        
        while(left_pointer<right_pointer){
            
            while(numbers[left_pointer]<=pivot && left_pointer<right_pointer){
                left_pointer++;
            }
            while(numbers[right_pointer]>=pivot && right_pointer>left_pointer){
                right_pointer--;
            }
            swap(numbers,left_pointer,right_pointer);
        }
        swap(numbers,right_pointer,highIndex);
        
        
        quick_sort(numbers,lowIndex,left_pointer-1);
        quick_sort(numbers,left_pointer+1,highIndex);
        
        
    }
    
    public static void swap(int[] numbers,int a,int b){
        int temp=numbers[a];
        numbers[a]=numbers[b];
        numbers[b]=temp;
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
	    quick_sort(numbers,0,numbers.length-1);
	    System.out.println(Arrays.toString(numbers));
        
	}
}
