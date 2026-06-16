#include<stdio.h>
#include<stdlib.h>
struct node
{
   int data;
   struct node*next;
};
struct node*head=NULL;
void push(int val) 
{
    struct node*newnode=malloc(sizeof(struct node));
    newnode->data=val;
    newnode->next=head;
    head=newnode;
}
void pop() 
{
    struct node*temp;
    if(head==NULL)
printf("\nstack is empty");
else
{
    printf("\npoped element=%d",head->data);
    temp=head;
    head=head->next;
    free(temp);
}
}
void printList()
{
    struct node*temp=head;
    while(temp!=NULL)
    {
        printf("%d->",temp->data);
        temp=temp->next;
    }
    printf("NULL\n");
}
int main()
{
    push(10);
    push(20);
    push(30);
    printf("linked list\n");
    printList();
    pop();
    printf("\nafter the pop,the new linked list\n");
    printList();
    pop();
    printf("\nafter the pop,the new linked list\n");
    printList();
    return 0;
}

    
   


