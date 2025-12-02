def Sum_even(lists):
    total=0
    for number in range(1,len(lists),2):
        total+=lists[number]
    return total



print(Sum_even([1,2,3,4,5,6,7,8,9,10]))
