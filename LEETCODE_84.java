import java.util.Stack;

public class LEETCODE_84 {
     public int largestRectangleArea(int[] heights) {
        Stack<Integer> s=new Stack<>();
        int n=heights.length;
        int left[]=new int [n];
        int right[]=new int [n];

        
        for(int i=0;i<n;i++){
            while(!s.isEmpty() && heights[s.peek()] >= heights[i]){
                s.pop();
            }
            left[i]=s.isEmpty()?-1:s.peek();
            s.push(i);
        }
        s.clear();
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && heights[s.peek()] >= heights[i]){
                s.pop();
            }
            right[i]=s.isEmpty()?n:s.peek();
            s.push(i);
        }
        int max=0;
        for(int i=0;i<n;i++){
            int width=right[i]-left[i]-1;
            int ans=width*heights[i];
            max=Math.max(max,ans);
        }
        return max;
    }
}
