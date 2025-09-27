
#include<iostream>
using namespace std;

int main() {
    int *ptr = new int(10);
    delete ptr;
    cout << *ptr << endl;
    return 0;
}
    
/*
#include<iostream>
using namespace std;

int main() {
    int *ptr = new int(10);   // dynamically allocates an int with value 10
    delete ptr;               // frees the allocated memory

    cout << *ptr << endl;     // Error: using deleted pointer (undefined behavior)

    return 0;
}
*/