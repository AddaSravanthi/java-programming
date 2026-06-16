/*get latest 4 requests
i/p:u1,u2,u3,u4,u3,u4,u5,u5,u4
o/p:u4,u5,u3*/
import java.util.*;

class Server
{
    public static ArrayList<String> getRequest(ArrayList<String> list, int k)
    {
        ArrayList<String> rl = new ArrayList<>();

        for(int i = list.size() - 1; i >= 0; i--)
        {
            String req = list.get(i);

            if(!rl.contains(req))
            {
                rl.add(req);

                if(rl.size() == k)
                    break;
            }
        }

        return rl;
    }

    public static void main(String[] args)
    {
        ArrayList<String> al = new ArrayList<>();
        al.add("U1");
        al.add("U2");
        al.add("U3");
        al.add("U4");
        al.add("U3");
        al.add("U4");
        al.add("U5");
        al.add("U5");
        al.add("U4");
        int k = 3;
        ArrayList<String> ol= getRequest(al, k);
       // System.out.print(ol);
        for(String s : ol)
            System.out.print(s + " ");
    }
}