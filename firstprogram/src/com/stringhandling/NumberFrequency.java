package com.stringhandling;

public class NumberFrequency {

	public static void main(String[] args) {
      int arr[]= {1,2,2,3,3,4,4,5,5,3,4,5,5,5,5};
      boolean arr1[]=new boolean[arr.length];
      
      for(int i=0;i<arr.length;i++) {
    	  if(arr1[i]) {
    		  continue;
    	  }
    	  int c=0;
    	  for(int j=0;j<arr.length;j++) {
    		  if(arr[i]==arr[j]) {
    			  c++;
    			  arr1[j]=true;
    		  }
    	  }
    	  System.out.println(arr[i]+" "+c);
      }
	}

}
