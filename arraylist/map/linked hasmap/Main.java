/*print the frequency of the given elamnets based n the frequency print then in descending order*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        int a[]={10,1,2,3,4,1,2,4,3,5,10,10,1,10};
        LinkedHashMap<Integer,Integer> hm= new LinkedHashMap<>();
        /*for(int i=0;i<a.length;i++)
        {
            if(!hm.containsKey(a[i]))
            {
                hm.put(a[i],1);
            }
            else{
                hm.put(a[i],hm.get(a[i])+1);
            }
        }*/
        for(int i=0;i<a.length;i++)
        {
            hm.put(a[i],hm.getOrDefault(a[i],0)+1);
        }
        System.out.println(hm);
        ArrayList<Map.Entry<Integer,Integer>> al=new ArrayList<>(hm.entrySet());
        //System.out.println(al);
       /* Comparator<Map.Entry<Integer,Integer>> com=(x,y) ->
        {
           return -(x.getValue()-y.getValue()); 
        };
        Collections.sort(al,com);*/
        Comparator<Map.Entry<Integer, Integer>> com = new Comparator<Map.Entry<Integer, Integer>>()
        {
         public int compare(Map.Entry<Integer, Integer> x, Map.Entry<Integer, Integer> y) {
        return -(x.getValue() - y.getValue());
         }
    };

Collections.sort(al, com);
        for(Map.Entry<Integer,Integer> x:al)
        {
            System.out.println(x.getKey()+" -> "+x.getValue());
        }
        
    }
}
