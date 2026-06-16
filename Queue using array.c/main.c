
#include<stdio.h>
#include<stdlib.h>
void insert();
void delete();
void display();
int que[20],size,i,front,rear,x;
void insert()
{
	if(rear==size-1)
	{
	printf("\nQueue is full");
	}
	else
	{
		if(front==-1)
		{
	     	front=0;
		}
		printf("\nEnter a number=");
		scanf("%d",&x);
		rear=rear+1;
		que[rear]=x;
	}
}
void delete()
{
		if((front==-1)||(front==rear+1))
		printf("\nQueue is Empty");
		else
		{
			x=que[front];
			front=front+1;
			printf("\nDeleted element = %d",x);
		}
}
void display()
{
		if((front==-1)||(front==rear+1))
		printf("\nQueue is empty");
		else
		{ 
		  printf("\nElements in the Queue =");
		 for(i=front;i<=rear;i++)
			{
				printf("%d\t",que[i]);
			}
		}
}
void main()
{       
		int choice;
		printf("\nEnter size of the queue=");
		scanf("%d",&size);
		front=rear=-1;
		while(1)
		{
			printf("\n1. Insert\t 2.delete \t 3.Display \t4. Exit");
			printf("\nEnter your choice=");
			scanf("%d",&choice);
			switch(choice)
			{
				case 1: insert();
				     	break;
				case 2:
				     	delete();
				    	break;
				case 3:
				    	display();
				     	break;
				default :
					exit(0);
			}
		}
}