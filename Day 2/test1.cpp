#include<iostream>
using namespace std;

int main() {
    int *ptr = new int(10);   // allocate memory and assign value 10
   // cout << *ptr << endl;     // safe: prints 10

    delete ptr;               // free memory
    ptr = nullptr;            // avoid dangling pointer

    // cout << *ptr << endl;  // don't use after delete
    return 0;
}
