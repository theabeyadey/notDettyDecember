def remove_duplicate_in(numbers):
    unique_numbers = []

    for current_number in numbers:
        is_duplicate = False

        for existing_number in unique_numbers:
            if current_number == existing_number:
                is_duplicate = True
                break

        if not is_duplicate:
            unique_numbers.append(current_number)

    return unique_numbers


sample_numbers = [1, 2, 2, 3, 1]
result = remove_duplicate_in(sample_numbers)
print(result)

