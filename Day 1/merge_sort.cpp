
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
