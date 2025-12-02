def Factorial(num):
    counter=1
    for number in range(1,num +1):
        counter*=number
        return(counter)


print(Factorial(5))
