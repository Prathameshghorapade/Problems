

// Removing Duplicate Elements From An Array

package com;

import java.util.HashSet;
import java.util.Set;

public class Problem1 {
	
	public static void main(String[] args) {
		
		int arry[]= {3,4,5,5,6,7,2,2};
		
			
		Set<Integer>uniqueElements=new HashSet<Integer>();
		boolean isDuplicateExist=false;
		
		for(int i=0;i<arry.length;i++) {
			
			if(uniqueElements.contains(arry[i])) {
				isDuplicateExist=true;
				
				System.out.println("Duplicate Elements"+arry[i]);
				
			}else {
				uniqueElements.add(arry[i]);
			}	
			
		}
		
		
		System.out.println("Unique Elements Array"+uniqueElements);
	}
	
	

}
