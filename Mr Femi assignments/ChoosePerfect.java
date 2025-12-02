public class ChoosePerfect{
public static void main(String[]args){
int counter=0;
int num=1000;
for(int count=1; count <= num ; count++){
if(num % count==0){
counter+=count;

}
}
if(counter==num){
System.out.print(num);
}
}

}

