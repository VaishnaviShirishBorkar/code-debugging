#include<stdio.h>
#include<string.h>

int main(){
	char str[100] = "abcd";

	strrev(str);
	
	printf("revesre of abcde is %s",str);
	
	
	
	
	/*int n = 123456;
	int rem;
	int rev =0;
	while(n!=0)
	{
	rem=n%10;
	rev = rev*10+rem;
	n=n/10;
	}
	printf("reverse %d ",rev);*/
	return 0;
}
