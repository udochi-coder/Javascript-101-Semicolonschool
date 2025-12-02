function Factorial(num){
let counter=1;
for(let count = 1; count <= num ; count++){
counter*=count;
}

return counter;

}

console.log(Factorial(5))


