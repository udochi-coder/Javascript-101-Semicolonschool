let count=0;
let sum=0;
for(let years=1900; years <= 2025 ; years++){
if((years % 4 ==0 && years % 100 != 0)|| years % 400 == 0){
count+=years;
sum++;
}
}
console.log(count);









