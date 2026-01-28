public class IsSubsquience {
    public static boolean Method1(String s,String t){
        int n=s.length();
        int m=s.length();
        int j=0;
        for(int i=0;i<m && j<n;i++){
            if(s.charAt(i)==t.charAt(j)){
                j++;
            }
        }
        return j==n;
    }
    public static boolean Method2(String s,String t,int n,int m){
         n=s.length();
         m=t.length();
        if(m==0) return true;
        if(n==0) return false;
        if(s.charAt(n-1)==t.charAt(m-1)){
            return Method2(s, t,n-1,m-1);
        }
        else{
            return Method2(s, t, n-1, m);
        }
    }
    public static void main(String[] args) {
        
    }
}
