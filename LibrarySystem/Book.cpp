#include "Book.h"
#include <iostream>
using namespace std;

Book::Book(string t, string a) : title(t), author(a) {}

void Book::display() const {
    cout << "Title: " << title << ", Author: " << author << endl;
}

string Book::getTitle() const {
    return title;
}
