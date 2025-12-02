def Sum_odd(lists):
    total=0
    for number in range(len(lists)):
        if number % 2 !=0:
            total+=lists[number]


    return total



print(Sum_odd([10,20,30,40,50,60]))
