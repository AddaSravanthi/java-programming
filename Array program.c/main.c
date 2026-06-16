#include<stdio.h>
#include<stdlib.h> 
int arr[25],n,i;
void insert(int ele,int loc);
void delete(int loc);
void display();
void main()
{
    int ch,ele,loc;
    printf("enter no of elements");
    scanf("%d",&n);
    printf("enter elements into array");
    for(i=0;i<n;i++)
    scanf("%d",&arr[i]);
    while(1)
    {
        printf("menu\n1.insert\n2.delete\n3.display\n4.exit\n");
        printf ("enter your choice");
        scanf("%d",&n);
        switch(ch)
        {
            case 1:printf("enter element and location");
                   scanf("%d%d",&ele,&loc);
                   insert(ele,loc);
                   break;
            case 2:printf("enter location to delete");
                  scanf("%d",&loc);
                  break;
            case 3:display();
                  break;
            case 4:exit(0);
        }
    }
}
void insert(int ele,int loc)
{
    for(int i=n-1;i>=loc;i--)
    {
        arr[i+1]=arr[i];
    }
    arr[loc]=ele;
    n=n+1;
}
void delete (int loc)
{
    printf("deleted element is %d",arr[loc]);
    for(i=loc;i<n;i++)
    {
        arr[i]=arr[i+1];
    } 
    n=n-1;
}
void display()
{
    printf("\nelements in the array is:");
    for(i=0;i<n;i++)
    {
        printf("%d\n",arr[i]);
    }
}




