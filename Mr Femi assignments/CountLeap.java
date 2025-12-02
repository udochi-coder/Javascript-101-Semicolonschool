public class CountLeap{
public static void main(String[]args){
int count=0;
int sum=0;
for(int years=1900 ; years <= 2025 ; years++){
if((years % 4== 0 && years % 100 !=0 )|| years % 400 ==0){
count+=years;
sum++;
}
}
System.out.print(count);
}
}
