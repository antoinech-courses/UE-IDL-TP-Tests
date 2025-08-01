package TP_Triangle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.Random;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

public class Tests {
  public static void main(String[] args) {
	  System.out.println(Triangle.classify(3, 4, 7));
  }
  
  @RepeatedTest(500) 
  public void testEquilateral() {
	  Random random = new Random();
	  int a = random.nextInt(5);
	  int b = random.nextInt(5);
	  int c = random.nextInt(5);
	  if (a == b && b ==c) {
		  if (a == 0) {
			  assertEquals(TriangleType.INVALID, Triangle.classify(a, b, c));
		  }
		  else {
			  assertEquals(TriangleType.EQUILATERAL, Triangle.classify(a, b, c));
		  }
	  }
	  else {
		  assertNotEquals(TriangleType.EQUILATERAL, Triangle.classify(a, b, c));
	  }
	  
  }
}
