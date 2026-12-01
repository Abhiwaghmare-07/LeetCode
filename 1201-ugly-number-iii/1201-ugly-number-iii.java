class Solution {
    long LCM(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
    long gcd(long a,long b){
        if(b==0) return a;
       return gcd(b,a%b);
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
       
       long low=1;
       long high=(long)n*Math.min(a,Math.min(b,c));
        long ab=LCM(a,b);
          long ac=LCM(a,c);
          long bc=LCM(b,c);
          long abc=LCM(ab,c);

       while(low<high){
        long mid=low+(high-low)/2;
       long  d1=mid/a;
         long d2=mid/b;
          long d3=mid/c;
             long l1 = mid / ab;
            long l2 = mid / ac;
            long l3 = mid / bc;
            long l4 = mid / abc;

         
          long value=d1+d2+d3-l1-l2-l3+l4;
          if(value<n){
            low=mid+1;
          }else{
            high=mid;
          }
       }
       return (int)low;

    }
    
    
}