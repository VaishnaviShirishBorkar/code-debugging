#include <stdio.h>

int single_digit_sum(int n) {
    while (n > 9) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        n = sum;
    }
    return n;
}

int main() {
    int number = 9875;
    int result = single_digit_sum(number);
    printf("Single digit sum: %d\n", result);
    return 0;
}
