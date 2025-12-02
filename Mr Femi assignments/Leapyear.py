for number in range(1900,2025):
    if number % 4 == 0 and number % 100 !=0 or number % 400 == 0:
        print(number)
