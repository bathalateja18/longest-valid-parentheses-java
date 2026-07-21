import java.util.*;
public class LongestValidParentheses {
	
public static int getLongestValidParentheses(String s) {
/*  
 *  ********* Brute Force Approach ************
 *  
 *     ******** core idea **********
 *     
 *     Generate all the subString and calculate the longest valid parentheses .
 *     
 *      -- Time Complexity : O(N^3) --
 *      
 * 			-> Generating all n(n+1)/2 substrings takes O(n^2) time.
 * 			-> Validating each substring of length L takes O(L) time (up to n steps).
 *			->  Overall:O(n^2)*O(n) = O(n^3).
 *
 * 		-- Space Complexity : O(1) --
 *  
 * 			-> we didn't use any extra space , so space complexity is O(1);
 *     
 * ******* Optimal Approach ****************
 * 
 *  			 ******** core idea **********
 *  
 * 		1. Instead of storing characters on the stack, we store indices. The top of the stack always holds the last invalid index (boundary) right before the current valid substring began.
 * 		2.	---- Why Start with -1 in the Stack? ----
 *         -> -1 acts as a virtual boundary before position 0.
		   -> When a valid substring starts right at index 0 (e.g., "()"), popping the matching '(' leaves -1 at the top. This allows the length formula i - top to correctly calculate 1 - (-1) = 2.
		   
 * 		 -- Time Complexity : O(N) --
 * 
 * 			-> we run the entire string only once, so time complexity is O(N)
 * 
 * 		 -- Space Complexity : O(N) --
 * 
 * 			-> we use the stack to find the longest valid Parentheses, so space complexity is O(N);
 
 *   
		   	
 *     	________________ Step-by-Step Approach ______________
 *     		step 1 : 
 *     		-> push the -1 into stack
 *     		-> track the answer
 *     
 *     		step 2 : Traverse the string from 0 to n-1
 *     		->  if(s.charAt(i)=='(' ) 
 *     			1. push current index i onto to the stack.
 *          -> if(s.charAt(i)==')' )
 *              1.pop the element from the stack.
 *              2.if stack become empty : This ')' has no matching '('. Push i onto the stack to mark it as the new boundary for future valid substrings.
 *     			3.If stack is NOT empty: A pair was matched! Calculate current valid length using: 
 *                 . len=i-stack.peek()
 *                 . answer=Math.max(answer,len)
 *             
 *          step 3 :
 *          return the answer
 * */	
		int n=s.length();
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int answer=0;
        
       for(int i=0;i<n;i++)
       {
           if(s.charAt(i)=='(')
           {
               stack.push(i);
           }
           else 
           {
        	   	stack.pop();
                if(stack.isEmpty())
                {
                    stack.push(i);
                }
                else
                {
                    int len=i-stack.peek();
                    answer=Math.max(answer,len);
                }
           }
       }
        return answer;
    }
public static void main(String[] args)
{
	System.out.println("Enter the Paranthesis : ");
/*
 * Why i didn't initialize the Scanner Object separately ,
 * Because we don't need the scanner object reference multiple times for taking multiple inputs,
 * We need only one time for taking the input. 
 * So that's why i directly the pass the scanner object reference directly in Actual arguments for taking the input and reduce the number of lines in the code */	
	System.out.println("The longest Valid paranthesis is :  %d".formatted(getLongestValidParentheses(new Scanner(System.in).next())));
	
}

}
