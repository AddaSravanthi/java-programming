#include<stdio.h>
#include<stdlib.h>
void push();
void pop();
void display();
int size=5;
int stk[5];
int top=-1;
void main()
{
    int choice;
    while(1)
    {
        printf("\n 1.push 2.pop 3.dispaly 4.exit \n");
        printf("\n enter your choice=");
        scanf("%d",&choice);
        switch(choice)
        {
            case 1:push();
                   break; 
            case 2:pop();
                   break;
            case 3:display();
                   break;
           case 4:exit(0);
        }
    }
}
void push()
{
    int x;
    if(top==size-1)
    {
        printf("\n stack is full");
    }
    else 

{
    printf("\n enter an element");
    scanf("%d",&x);
    top=top+1;
    stk[top]=x;
    
}
} 
void pop()
 { int x;
   if(top==-1)
   {
       printf("\n stack is empty");
   }
   else
   {
       x=stk[top];
       top=top-1;
       printf("\n removed element=%d",x);
   }
 }
 void display()
 {
     int i;
     for(i=top;i>=0;i--)
     { 
         printf("%d\n",stk[i]);
     }
     if(top==-1)
     printf("\n stack is empty");
 }


