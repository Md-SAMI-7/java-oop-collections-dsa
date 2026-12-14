interface A{
void eat();
void sleep();
}
interface B{
void play();
void study();
}
class sami implements A,B{
public void eat(){
System.out.println("I am eating");
}
public void sleep(){
System.out.println("I am sleeping");
}
public void play(){
System.out.println("I am playing");
}
public void study(){
System.out.println("I am studing");
}}
public class WWW{
public static void main(String[] args){
sami a=new sami();
sami b=new sami();
a.eat();
a.sleep();
b.play();
b.study();
}}