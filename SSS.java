import java.util.*;
public class SSS{
public static void main(String[] args){
ArrayList<Integer> A=new ArrayList<>();
A.add(1);
A.add(2);
A.add(3);
System.out.println("The list is:"+A);
A.remove(2);
Iterator<Integer> B=A.iterator();
while(B.hasNext()){
System.out.println("The list is:"+B.next());
}
HashSet<Integer> C=new HashSet<>();
C.add(4);
C.add(5);
C.add(6);
System.out.println("The list is:"+C);
C.remove(5);
Iterator<Integer> D=C.iterator();
while(D.hasNext()){
System.out.println("The list is:"+D.next());
}
HashMap<Integer,String> E=new HashMap<>();
E.put(1,"SAMI");
E.put(2,"SAM");
E.put(3,"SA");
System.out.println("The list is:"+E);
E.remove("SAM");
Boolean F=E.containsValue("SA");
System.out.println("The list is:"+F);
System.out.println("The list is:"+E);
for(Integer key:E.keySet()){
String value=E.get(key);
System.out.println("The Key:"+key+"Name:"+value);
}}}