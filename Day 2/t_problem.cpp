#include <iostream>
using namespace std;

class Student {
    string name;
    int age;
public:
    Student(string n, int a) {  
        name = n;
        
    }

    void printDetails() {
        cout << "Name: " << name << endl;
        cout << "Age: " << age << endl; 
    }
};

int main() {
    Student s1("Rahul"); 
    s1.printDetails();

    int arr[5];
    for (int i = 0; i <= 5; i++) { 
        arr[i] = i * 2;
    }

    cout << "Array values: ";
    for (int i = 0; i < 5; i++) {
        cout << arr[i] << " ";
    }
    cout << endl;

    return 0;
}
