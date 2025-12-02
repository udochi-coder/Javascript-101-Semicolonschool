public class Gcd{
public static int Gcdof(int num, int numone){
int counterone=1;
int countertwo=1;
for(int count=2; count <=num ; count++){
while(num % count==0){
counterone*=count;
num=num / count;

}
}
for(int count=2; count <=numone ; count++){
while(numone % count==0){
counterone*=count;
numone=numone / count;
}
}
if (counterone == countertwo){
countertwo*=counterone;
}
return countertwo;
}

}
