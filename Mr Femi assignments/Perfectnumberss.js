function Perfectnumberss(num){
let count=0;
for(let counter=1 ; counter < num ; counter++){
if(num % counter==0){
count+=counter;
}
}
return count==num;

}
console.log(Perfectnumberss(6));



