class Solution {
    public ArrayList<Integer> find3Numbers(int[] arr) {
        // code here
        int first=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        int ans1=Integer.MAX_VALUE;
        // int ans2=Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
              if(arr[i]>second){
                   ArrayList<Integer>lst=new ArrayList<>();
                   lst.add(ans1);
                  // lst.add(ans2);
                   lst.add(second);
                   lst.add(arr[i]);
                   return lst;
              }

              if(arr[i]<first){
                  first=arr[i];
              }
              else if(arr[i]<second && arr[i]>first){
                  
                  second=arr[i];
                  ans1=first;
              }

            //   if(second!=Integer.MAX_VALUE && first<second && second<ans2){
            //       ans1=first;
            //       ans2=second;
            //   }

              //System.out.println(ans1+" "+ans2);


        }

        return new ArrayList<>();


    }
}
