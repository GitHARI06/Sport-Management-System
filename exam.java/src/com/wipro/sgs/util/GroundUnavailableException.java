package com.wipro.sgs.util;

public class GroundUnavailableException extends Exception {
	@Override
       public String toString() {
    	   System.out.println("Ground not available");
    	   return null;
       }
       
}
