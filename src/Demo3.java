import java.util.Stack;

public class Demo3 {
	public static void main(String[] args) {

		/**
		 *  Problem: Reverse a Stack
Given a java.util.Stack<Integer>, reverse the stack. 
Constraint: Do not use any auxilary space like another stack, queue, array, or list.

Example
Original stack:
Top
4
3
2
1

Reversed stack:
Top
1
2
3
4
		 */
		
		Stack<Integer> s = new Stack<>() {{
			push(10);
			push(13);
			push(15);
			push(16);
		}};
		
		for(int i = 0; i < s.size(); i++) {
			int top = s.pop();
			getStackEmpty(s, top, s.size() - i);
			
		}
		
		
			System.out.println(s);
		
		
	}
	
	
	public static void getStackEmpty(Stack<Integer> s, int top, int index) {
		if(index == 0) {
			s.push(top);
			return;
		}
			
		
		int t = s.pop();
//		System.out.println(t);
		getStackEmpty(s, top, index -1);
		s.push(t);
		
	}
}
