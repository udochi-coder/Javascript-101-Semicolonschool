public class Perfectnumberss{
public static boolean Perfecter(int num){
int counter=0;
for(int counters=1; counters <  num ; counters++){
if(num % counters==0){
counter+=counters;
}
}
return counter==num;

}



}
