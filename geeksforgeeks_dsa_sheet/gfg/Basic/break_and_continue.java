class Solution {
    public ArrayList<Integer> printNumbers(int n) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();
        
        for(int i=1;i<=n;i++){
            if (i%7==0){
                break;
            }
            if(i%3==0){
                continue;
            }
            result.add(i);
        }
        return result;
    }
