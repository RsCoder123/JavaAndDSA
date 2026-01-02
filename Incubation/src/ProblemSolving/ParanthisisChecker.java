package ProblemSolving;

import java.util.Stack;

public class ParanthisisChecker {
    public static void main(String[] args) {
        String str = "[]{}()";
        boolean b = isValid(str);
        System.out.println(b);
    }
        public static boolean isValid(String s) {
            Stack<Character> stack=new Stack();
            for(int i=0;i<s.length();i++)
            {

                char ch=s.charAt(i);
                if(ch=='{' || ch=='[' || ch=='(')
                {
                    stack.push(ch);
                    continue;
                }
                if(stack.isEmpty())
                    return false;
                char check;
                switch(ch)
                {
                    case '}':
                        check=stack.pop();
                        if(check=='[' || check=='(')
                            return false;
                        break;
                    case ']':
                        check=stack.pop();
                        if(check=='{' || check=='(')
                            return false;
                        break;
                    case ')':
                        check=stack.pop();
                        if(check=='{' || check=='[')
                            return false;
                        break;
                }
            }
            if(!stack.isEmpty())
                return false;
            return true;
        }
    }
