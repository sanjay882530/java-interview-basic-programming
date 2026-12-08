package com.example.dxc.technology;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

class TrafficCounter {
	
	  private int vehicleCount = 0;
	  
	  public void increment() { vehicleCount++; }
	  
	  public int getCount() { return vehicleCount; }
	 
   
   //this will return 10000 full count
	/*
	 * private final AtomicInteger vehicleCount = new AtomicInteger(0);
	 * 
	 * public void increment() { vehicleCount.incrementAndGet(); }
	 * 
	 * public int getCount() { return vehicleCount.get(); }
	 */
	 
}

public class TrafficControllerTest {
   public static void main(String[] args) throws InterruptedException {
       TrafficCounter counter = new TrafficCounter();
       ExecutorService executor = Executors.newFixedThreadPool(10);

       // 10 threads running concurrently, each incrementing 1,000 times
       for (int i = 0; i < 10000; i++) {
           executor.submit(counter::increment);
       }

      executor.shutdown();
      //executor.awaitTermination(5, TimeUnit.SECONDS);
      
       if (executor.awaitTermination(5, TimeUnit.SECONDS)) {
           System.out.println("All tasks finished");
       } else {
           System.out.println("Timed out, some tasks still running");
       }

       // We expect exactly 10,000, but it prints a random lower number (e.g., 9842)
       System.out.println("Total Vehicles Counted: " + counter.getCount());
   }
}