class Solution{
   static int height(int N){
       // code here
       if(N<0)
       return 0;

       int count=1;
       int level=0;
       while(N>=count)
       {
           N-=count;
           count++;
           level++;
       }
       return level;
   }
}
