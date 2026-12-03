def second_largest(numbers):
    largest = numbers[0]
    second_largest = numbers[0]

    for userInput in range(len(numbers)):
        number = numbers[userInput]
        if number > largest:
            second_largest = largest
            largest = number
        elif number > second_largest and number != largest:
            second_largest = number

    return second_largest

def count_negatives(numbers):
    count = 0
    for userInput in range(len(numbers)):
        if numbers[userInput] < 0:
            count = count + 1
    return count

numbers = [5, 9, -2, 9, 7, -4]

print("Second largest =", second_largest(numbers))
print("Number of negatives =", count_negatives(numbers))
