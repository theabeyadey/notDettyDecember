
def getSecondLargest(numbers, distinctOnly=True):

    largestNumber = None
    secondLargestNumber = None

    for number in numbers:

        if largestNumber is None or number > largestNumber:

            secondLargestNumber = largestNumber
            largestNumber = number

        elif (number < largestNumber if distinctOnly else number <= largestNumber) and (
            secondLargestNumber is None or number > secondLargestNumber
        ):

            secondLargestNumber = number

    return secondLargestNumber


def countNegativeNumbers(numbers):

    negativeCounter = 0

    for number in numbers:

        if number < 0:
            negativeCounter += 1

    return negativeCounter


numbers = [10, 5, 20, 8, 20, 3, -4, -7, -2]

secondLargest = getSecondLargest(numbers)

if secondLargest is not None:
    print("Second Largest:", secondLargest)
else:
    print("No second largest value exists.")

print("Negative Numbers:", countNegativeNumbers(numbers))

