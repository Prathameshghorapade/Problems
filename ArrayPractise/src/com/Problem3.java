package com;

import java.util.ArrayList;
import java.util.List;

public class Problem3 {
	
	
	public static List<Integer>findCommon(int A[],int B[],int C[]){
		
		List<Integer>result=new ArrayList<Integer>();
				
		
		int i=0,j=0,k=0;
		
		while(i<A.length && j<B.length && k<C.length) {
			
			if(A[i]==B[j] && B[j]==C[k]) {
				result.add(A[i]);
				
				i++;
				j++;
				k++;
			
				
			}else if(A[i]<B[j]) {
				i++;
				
			}else if(B[j]<C[k]) {
				j++;
			}else {
				k++;
			}
					
			
		}
		
		return result;
		
		
	}
	
	
	
	
	public static void main(String[] args) {
		
		int A[]= {1,2,3,4,5,6,7,8,9};
		
		int B[]= {1,2,3};
		
		int C[]= {1,2};
		
		
		System.out.println(findCommon(A, B, C));
	}

}
