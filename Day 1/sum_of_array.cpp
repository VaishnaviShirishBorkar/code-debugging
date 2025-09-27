#include<stdio.h>

void calculator(int *x){
    *x = *x*2;
    *x = *x + 2;
}

void double_value(int *x){
    *x = *x * 2;
}

int main(){
    int num = 10;
    calculator(&num);
    printf("Value of num %d\n", num);
    
    double_value(&num);
    printf("Value of num %d\n", num);
    
    return 0;
}
