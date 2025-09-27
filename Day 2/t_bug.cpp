#include <iostream>
using namespace std;

class Student {
    string name;  // BUG: missing initialization in some cases
    int age;      // age not initialized if negative value is passed
public:
    Student(string n, int a) { 
        name = n;
        age = a ;
    }

    void printDetails() {
        cout << "Name: " << name << endl;
        cout << "Age: " << age << endl;   // BUG: 'age' may be uninitialized
    }
};

int main() {
    Student s1("Rahul",20);   // BUG: wrong number of arguments (constructor needs 2)
    s1.printDetails();

    int arr[5];
    for (int i = 0; i <= 5; i++) {   // BUG: array out of bounds (i should be < 5)
        arr[i] = i * 2;
    }

    cout << "Array values: ";
    for (int i = 0; i < 5; i++) {
        cout << arr[i] << " ";
    }
    cout << endl;

    return 0;
}
