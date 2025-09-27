//hello word
#include<stdio.h>

int main ()
{
	char str[] = "Hello World";
}

//lenght of string 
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

//find the maximum number
#include<stdio.h>

int main(){
  int arr[5]={12,45,23,67,34};
  int max =0 , i;
  for(int i =0;i<=5;i++){
  	if(arr[i]>max)
  	max = arr[i];
  }	
	printf("Maximum = %d",max);
	
	
	
	return 0;
}

//merge sort 

#include <stdio.h>
#include <stdlib.h>


void merge_and_sort(int A[], int m, int B[], int n) {
    int merged[m + n];
    int i = 0, j = 0, k = 0;

 
    while (i < m && j < n) {
        if (A[i] < B[j]) {
            merged[k++] = A[i++];
        } else {
            merged[k++] = B[j++];
        }
    }

   
    while (i < m) {
        merged[k++] = A[i++];
    }
    while (j < n) {
        merged[k++] = B[j++];
    }

    
    for (i = 0; i < m + n; i++) {
        printf("%d ", merged[i]);
    }
}

int main() {
    int A[] = {1, 2, 5, 3, 4};
    int B[] = {6, 7, 9, 8, 10};
    int m = sizeof(A) / sizeof(A[0]);
    int n = sizeof(B) / sizeof(B[0]);

    for (int i = 0; i < m - 1; i++) {
        for (int j = i + 1; j < m; j++) {
            if (A[i] > A[j]) {
                int temp = A[i];
                A[i] = A[j];
                A[j] = temp;
            }
        }
    }
    for (int i = 0; i < n - 1; i++) {
        for (int j = i + 1; j < n; j++) {
            if (B[i] > B[j]) {
                int temp = B[i];
                B[i] = B[j];
                B[j] = temp;
            }
        }
    }

    merge_and_sort(A, m, B, n);

    return 0;
}   

//occurence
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


//prime number 
#include<stdio.h>

int main(){
	int n,i;
printf("Enter a number ");
scanf("%d",&n);


for( i=2;i<n;i++)
	if(n%i==0) break;
	
if(i==n){
	printf("Prime\n");
}else{
	printf("not prime ");
}
	return 0;
}

//reverse numbe 
#include <stdio.h>
#include <string.h>

// Function to reverse a string
void reverse_string(char str[]) {
    int len = strlen(str);
    for(int i = 0; i < len / 2; i++) {
        char temp = str[i];
        str[i] = str[len - 1 - i];
        str[len - 1 - i] = temp;
    }
}

// Function to reverse a number
int reverse_number(int n) {
    int rev = 0;
    while(n != 0) {
        rev = rev * 10 + n % 10;
        n /= 10;
    }
    return rev;
}

int main() {
    // Reverse string
    char str[100];
    printf("Enter a string: ");
    fgets(str, sizeof(str), stdin);
    
    // Remove newline character if present
    str[strcspn(str, "\n")] = '\0';
    
    reverse_string(str);
    printf("Reversed string: %s\n", str);

    // Reverse number
    int num;
    printf("Enter a number: ");
    scanf("%d", &num);
    
    int rev_num = reverse_number(num);
    printf("Reversed number: %d\n", rev_num);

    return 0;
}


#include<stdio.h>

int main(){
	FILE *fp;
	fp = fopen("test.txt","w");
	fprintf(fp,"hello world");
	fclose(fp);
	fp = fopen("test.txt","r");
	char ch;
	while((ch=fgetc(fp)) !=EOF)
	printf("%c",ch);
	fclose(fp);
	return 0;
}


#include<stdio.h>
#include<string.h>
#include<conio.h>



int main(){
	
	      
	char source[] = "Hello";
	char destination[2];
	strcpy(destination,source); 
	printf("string is %s", destination);
	
	
return 0;	
	
}


//sum of array 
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

//sum until single digit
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
