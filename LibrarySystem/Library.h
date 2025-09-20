#ifndef LIBRARY_H
#define LIBRARY_H
#include "Book.h"
#include <vector>
using namespace std;

class Library {
private:
    vector<Book> books;
public:
    void addBook(const Book& b);
    void showBooks() const;
    void searchBook(string title) const;
};
#endif
