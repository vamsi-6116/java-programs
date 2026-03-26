#include <stdio.h>
#include <string.h>
int findMax(int n1,int n2)
{
    if(n1>n2){
        return n1;
    }
    else{   
        return n2;
    }
}
int knapSack(int W, int wt[], int val[], int n)
{
   int K[n + 1][W + 1];
   for (int i = 0; i <= n; i++) {
       for (int w = 0; w <= W; w++) {
           if (i == 0 || w == 0)
               K[i][w] = 0;
           else if (wt[i - 1] <= w)
               K[i][w] = findMax(val[i - 1] + K[i - 1][w - wt[i - 1]], K[i - 1][w]);
           else
               K[i][w] = K[i - 1][w];
       }
   }
   return K[n][W];
}
int main()
{
  int val[5] = {1, 2, 5};
  int wt[5] = {2, 3, 4};
  int W = 8;
  int len = sizeof(val) / sizeof(val[0]);
  printf("Maximun profit achived with this knapsack is %d", knapSack(W, wt, val, len));
  return 0;
}
