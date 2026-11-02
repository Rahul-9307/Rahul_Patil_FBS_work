// 1. Create a structure Book with data members as bname, id, author, price. Accept the
// values of all these members from user and display them.

#include <stdio.h>

typedef struct book
{
    char book_name[20];
    int id;
    char Author_name[20];
    float Price;
} book;

void bookscan(book *arr)
{
    for (int i = 0; i < 5; i++)
    {
        printf("Enter you book  Name: ");
        scanf("%s", arr[i].book_name);
        printf("Enter you book id: ");
        scanf("%d", &arr[i].id);
        printf("Enter you book Author Name: ");
        scanf("%s", arr[i].Author_name);
        printf("Enter you book Price: ");
        scanf("%f", &arr[i].Price);
    }
}
void display(book *arr)
{
    for (int i = 0; i < 5; i++)
     {
        printf("\n..................................\n");
        printf("Display Book %d\n", i + 1);

        printf("Book Name: %s\n", arr[i].book_name);
        printf("Book ID: %d\n", arr[i].id);
        printf("Author Name: %s\n", arr[i].Author_name);
        printf("Book Price: %.2f\n", arr[i].Price);
    }
}

int main()
{
    book arr[5];
    bookscan(arr);
    display(arr);

    return 0;
}
