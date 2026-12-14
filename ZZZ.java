class ZZZ{
public static void main(String[] args){
int i=10;
if(i<=10){
System.out.println("DONE"+i);
}else if(i>10){
System.out.println("not avaliable");
}else{
System.out.println("Input a valid num");
}
int day=4;
String days;
switch (day){
case 1: 
days = "sun";
break;
case 2:
days="mon";
break;
case 3:
days="tue";
break;
case 4:
days="wed";
break;
default:
days="Invalid";
break;
}
for(i=0;i<=7;i++){
System.out.println("For loop"+i);
}
int count=1;
while(count<=5){
System.out.println("While loop"+count);
count++;
}
int index=1;
do{
System.out.println("Do-While loop"+index);
if(index==4){
break;
}
index++;
}while(index<5);
}}
