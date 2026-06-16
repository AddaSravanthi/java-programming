#include<stdio.h>
#include<conio.h>
#include<stdlib.h>
struct tnode
{
    struct tnode*left;
           int data;
    struct tnode*right;
};
struct tnode*newnode,*root,*temp1,*temp2;
 int x;
 void create()
 {
     printf("enter an element=");
     scanf("%d",&x);
     while(x!=-1)
     {
         newnode=(struct tnode*)malloc(sizeof(struct tnode));
         newnode->data=x;
         newnode->left=newnode->right=NULL;
        if(root==NULL)
    root=newnode;
    else
    {
        temp1=root;
        while(temp1!=NULL)
        {
            temp2=temp1;
            if(temp1->data>x)
            temp1=temp1->left;
            else
            temp1=temp1->right;
        }
        if(temp2->data>x)
           temp2->left=newnode;
           else
           temp2->right=newnode;
    }
    printf("\nenter an element=");
    scanf("%d",&x);
     }
 
 }
 void inorder(struct tnode*temp)
 {
     if(temp==NULL)
            return;
     else
     {
         inorder(temp->left);
         printf("%d",temp->data);
         inorder(temp->right);
     }
 }
 void preorder(struct tnode*temp)
 {
     if(temp==NULL)
         return;
         else
         {
             printf("%d",temp->data);
             preorder(temp->left);
             preorder(temp->right);
         }
 }
 void postorder(struct tnode*temp)
 {
     if(temp==NULL)
            return;
            else
            {
                postorder(temp->left);
                postorder(temp->right);
                printf("%d",temp->data);
            }
 }
 void main()
{
    //clrscr();
     root==NULL;
     create();
     printf("\ninorder traversing=");
        inorder(root);
        printf("\npreorder traversing=");
        preorder(root);
        printf("\npostorder traversing=");
             postorder(root);
 //getch();
}
 

    




