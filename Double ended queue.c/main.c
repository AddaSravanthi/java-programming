#include<stdio.h>
#include<conio.h>
#include<stdlib.h>
struct dqnode
{
    struct dqnode*prev;
         int data;
    struct dqnode*next;
};
struct dqnode*front,*rear,*temp,*newnode;
int x;
void insertAtFront()
{
    newnode=(struct dqnode*)malloc(sizeof(struct dqnode));
    printf("enter an element to insert at front=");
    scanf("%d",&x);
    newnode->data=x;
    newnode->next=NULL;
    if(front==NULL)
    front= rear=newnode;
    else
{
    newnode->next=front;
    front->prev=newnode;
    front= newnode;
}
}
void insertAtRear()
{
    newnode=(struct dqnode*)malloc(sizeof(struct dqnode));
    printf("\n enter an element to insert at rear");
    scanf("%d",&x);
    newnode->data=x;
    newnode->next=NULL;
    if(front==NULL)
        front=rear=newnode;
    else 
    {
        newnode->prev=rear;
        rear->next=newnode;
             rear=newnode;
    }
}
void display()
{
    temp=front;
    printf("\n elements in the DeQueue=");
    while(temp!=NULL)
    {
       printf("%d\t",temp->data);
                 temp=temp->next;
    }
}
void deleteAtFront()
{
    if(front==NULL)
    {
    printf("\nDeQueue is empty");
    }
    else
    {
        temp= front;
        x=front->data;
        front=front->next;
        front->prev=NULL;
    printf("\n element deleted at front=%d",x);
    }
}
void deleteAtRear()
{
    if(front==NULL)
    {
    printf("\n DeQueue is empty");
    }
    else
    {
        x=rear->data;
        temp=rear;
        rear=rear->prev;
        rear->next=NULL;
        free(temp);
        printf("\nelement deleted at rear=%d",x);
    } 
}
void main()
{
    //clrscr(); 
    insertAtRear();
    insertAtRear();
    display();
    insertAtFront();
    display();
    deleteAtFront();
    display();
    deleteAtRear();
    display();
//getch();
}

    
