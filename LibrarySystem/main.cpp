
#include "Library.h"
#include <iostream>
using namespace std;
int main() {
    Library lib;

    lib.addBook(Book("C++ Programming", "Bjarne Stroustrup"));
    lib.addBook(Book("Java Concepts", "Cay Horstmann"));
    lib.addBook(Book("Python for Data Science", "Jake VanderPlas"));

    lib.showBooks();

    cout << "\nSearching for 'Java Concepts'...\n";
    lib.searchBook("Java Concepts");

    cout << "\nSearching for 'Data Mining'...\n";
    lib.searchBook("Data Mining");

    return 0;
}
