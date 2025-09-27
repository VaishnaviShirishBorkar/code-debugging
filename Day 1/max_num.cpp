#include<stdio.h>

int main(){
  int arr[5]={12,45,23,67,34};
  int max =0 , i;
  for(int i =0;i<=5;i++){
  	if(arr[i]>max)
  	max = arr[i];
  }	
	printf("Maximum = %d",max);
	
	
	
	return 0;
}
