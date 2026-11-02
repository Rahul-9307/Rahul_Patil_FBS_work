/* 2. Create a structure Time with data members as hrs, min, sec. Accept the values of all
these members from user and display them. Also perform addition of two time variables
and display the result. If sec goes beyond 60, carry it to min etc. Add a method to convert
the given time into sec. */

#include <stdio.h>
typedef struct time
{
    int hour;
    int min;
    int sec;
}time;

void inputime(time* arr){
    for (int  i = 0; i <= 1; i++)
    {
        printf("Enter you time %d\n",i+1);
        printf("Enter hour : ");
        scanf("%d",&arr[i].hour);
        printf("Enter min : ");
        scanf("%d",&arr[i].min);
        printf("Enter sec : ");
        scanf("%d",&arr[i].sec);
    }
    
}
void display(time* arr){
    for (int  i = 0; i <= 1; i++)
    {
        printf("This is time 1  %d \n",i+1);
        printf("%d:%d:%d\n",arr[i].hour,arr[i].min,arr[i].sec);
    }
    
}
void add(time* arr){
    int hour = 0;
    int min = 0;
    int sec = 0;
    for (int  i = 0; i < 2; i++)
    {
        hour = hour + arr[i].hour;
        min =  min + arr[i].min;
        sec = sec + arr[i].sec;

    }

     min = min + sec / 60;
    sec = sec % 60;

    hour = hour + min / 60;
    min = min % 60;

       printf("\nAddition: %d:%d:%d\n", hour, min, sec);
    
    
}
void convertToSec(time* arr){
    
    for (int  i = 0; i < 2; i++)
    {
        int totalsec = (arr[i].hour * 3600) + (arr[i].min * 60) + + arr[i].sec;
        printf("time %d Total sec is %d \n",i+1,totalsec);
    }
    
}


int main(){
    time arr[1];
    inputime(arr);
    display(arr);
    add(arr);
    convertToSec(arr);
    
    return 0;
}