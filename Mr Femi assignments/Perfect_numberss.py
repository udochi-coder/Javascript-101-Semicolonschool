def Perfect_numberss(num):
    count=0
    for numbers in range(1,num):
        if num % numbers==0:
            count+=numbers
    return count==num


print(Perfect_numberss(6))
