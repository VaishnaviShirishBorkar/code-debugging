#include <stdio.h>
#include <string.h>

int main() {
    char str[100];
    int i;

    printf("Enter a string: ");
    fgets(str, sizeof(str), stdin);

    for(char ch = 'a'; ch <= 'z'; ch++) {
        int count = 0;
        for(i = 0; str[i] != '\0'; i++) {
            if(str[i] == ch || str[i] == ch - 32) 
                count++;
        }
        if(count > 0)
            printf("%c : %d\n", ch, count);
    }

    return 0;
}
