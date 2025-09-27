#include <stdio.h>

int main() {
    char str[100];
    int count = 0;
    char *ptr;

    scanf("%s", str);

    ptr = str;

    while (*ptr != '\0') {
        count++;
        ptr++;
    }

    printf("%d\n", count);

    return 0;
}
