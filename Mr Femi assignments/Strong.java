public class Strong{
public static boolean Strongof(int num){
int count=0;
for(int counter=1; counter <  num ; counter++){
count*=counter;
count+=counter;

}
return count==num;
}
}

