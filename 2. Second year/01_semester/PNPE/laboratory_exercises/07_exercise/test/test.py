def sum_digits(number):
    last_digit = number % 10
    remaining_number = number // 10

    if remaining_number == 0:
        return last_digit

    return last_digit + sum_digits(remaining_number)


def sum_interval(a, b):
    if a > b:
        return 0

    return sum_digits(a) + sum_interval(a + 1, b)


a = int(input("Въведете начало на интервала: "))
b = int(input("Въведете край на интервала: "))

result = sum_interval(a, b)
print(f"Сумата на цифрите на числата в интервала [{a}...{b}] e: {result}")

