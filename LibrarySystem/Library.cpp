#include "Library.h"
#include <iostream>
using namespace std;

void Library::addBook(const Book& b) {
    books.push_back(b);
}

void Library::showBooks() const {
    cout << "Library Collection:" << endl;
    for (auto &b : books) {
        b.display();
    }
}

void Library::searchBook(string title) const {
    bool found = false;
    for (auto &b : books) {
        if (b.getTitle() == title) {
            cout << "Book found: ";
            b.display();
            found = true;
            break;
        }
    }
    if (!found) cout << "Book not found!" << endl;
}
