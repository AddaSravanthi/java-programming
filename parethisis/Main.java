import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        Stack<Integer>st=new Stack<>();
        boolean b[]=new boolean[s.length()];
        boolean isValid=false;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='['||ch=='{'||ch=='('){
                st.push(i);
            }else if(ch==']'||ch=='}'||ch==')'){
                if(!st.isEmpty()){
                    char top=s.charAt(st.peek());
                    if((top=='['&& ch==']')||(top=='{'&& ch=='}')||(top=='('&& ch==')')){
                        int index=st.pop();
                        b[index]=true;
                        b[i]=true;
                       
                    }
                    
                    
                }
            }
        }
        
        
        
           
              for(int i=0;i<s.length();i++){
                  if(b[i]){
                      isValid=true;
                         System.out.print(s.charAt(i));
                  }
              }
              if(!isValid){
                  System.out.print("No Valid Parenthese!.");
              }
           
       
    }
}
