#include<stdio.h> 
void main () 
{ 
 int i,j, k,temp,n,a[20]; 
 printf("enter no of element");
 scanf("%d",&n);
 printf("enter elements");
 for(i=0;i<n;i++)
 scanf("%d",&a[i]);
 for(k=1; k<n; k++) 
 { 
 temp = a[k]; 
 j= k-1; 
 while(j>=0 && temp <= a[j]) 
 { 
 a[j+1] = a[j]; 
 j = j-1; 
 } 
 a[j+1] = temp; 
 } 
printf("\nprinting sorted elements...\n"); 
 for(i=0;i<n;i++) 
 { 
 printf("\n%d\n",a[i]);
 }
}
