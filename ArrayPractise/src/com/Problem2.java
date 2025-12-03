
//find the pairs of elements that Are Equal to the target Sum


package com;

public class Problem2 {
	
	public static void main(String[] args) {
		
		int arry[]= {1,2,3,4,5,6,7,8};
		
		int sum=9;
		
		int low=0;
		int high=arry.length-1;
		
		while(low<high) {
			
			if(arry[low]+arry[high]<sum) {
				low++;
			}else if(arry[low]+arry[high]>sum) {
				
				high--;
				
			}else if(arry[low]+arry[high]==sum) {
				
				
				System.out.println("("+arry[low] +","+arry[high]+")");
				low++;
				high--;
			}
			
			
			
		}
		
	}

		
		
	}
		
	
	
	