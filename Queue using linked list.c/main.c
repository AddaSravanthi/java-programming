
#include<stdio.h>
#include<stdlib.h>
void insert ();
void delete();
void display ();
struct qnode
{
	int data;
	struct qnode *next;
};
int x;
struct qnode *front,*rear,*temp,*newnode;
void insert ()
{
	printf ("\nEnter a number=");
	scanf ("%d", &x);
	newnode=(struct qnode *)malloc(sizeof(struct qnode));
	newnode->data=x;
	newnode->next=NULL;
	if (front == NULL)
	{
		front = newnode;
		rear=newnode;
	}
	else
	{
		rear->next= newnode;
		rear=newnode;
	}
}
void delete ()
{
	if ((front == NULL) )
	printf ("\nQueue is Empty");
	else
	{
		x = front->data;
		printf ("\nDeleted element = %d", x);
		front = front -> next;
		if(front==NULL)
		front=rear=NULL;
	}
}
void display ()
{
	if (front == NULL)
	printf ("\nQueue is empty");
	else
	{
		temp=front;
		printf ("\nElements in the Queue =");
		while( temp!=NULL)
		{
	  	printf ("%d\t", temp->data);
	  	temp=temp->next;
		}
	}
}
void main ()
{
	int choice;
  	front = rear = NULL;
	while (1)
	{
		printf ("\n1. Insert\t 2.delete \t 3.Display \t4. Exit");
		printf ("\nEnter your choice=");
		scanf ("%d", &choice);
		switch (choice)
			{
			case 1:
	                     insert ();
	  				     break;
		    case 2:
	                     delete ();
				           break;
			case 3:
	                     display ();	  				      break;
				default:
	  
				  exit (0);
		}
	}
}

