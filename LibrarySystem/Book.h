#ifndef BOOK_H
#define BOOK_H
#include <string>
using namespace std;

class Book {
private:
    string title;
    string author;
public:
    Book(string t, string a);
    void display() const;
    string getTitle() const;
};
#endif
