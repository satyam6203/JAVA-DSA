import java.util.Arrays;

public class LeftNonRepat {
    public static int NonRep(String str){
        for(int i=0;i<str.length();i++){
            boolean flag=false;
            for(int j=0;j<str.length();j++){
                if(j!=i && str.charAt(i)==str.charAt(j)){
                    flag=true;
                    break;
                }
            }
            if(flag==false){
                return i;
            }
        }
        return -1;
    }
    private static int CHAR=256;
    public static int Method(String str){
        int count[]=new int[CHAR];
        for(int i=0;i<str.length();i++){
            count[str.charAt(i)]++;
        }
        for(int i=0;i<str.length();i++){
            if(count[str.charAt(i)]==1){
                return i;
            }
        }
        return -1;
    }
    public static int Method2(String str){
        int cout[]=new int[CHAR];
        Arrays.fill(cout,-1);
        for(int i=0;i<str.length();i++){
            if(cout[str.charAt(i)]==-1){
                cout[str.charAt(i)]=i;
            }
            else{
                cout[str.charAt(i)]=-2;
            }
        }
        int res=Integer.MAX_VALUE;
        for(int i=0;i<CHAR;i++){
            if(cout[i]>=0){
                res=Math.min(res,cout[i]);
            }
        }
        return (res==Integer.MAX_VALUE)?-1:res;
    }
    public static void main(String[] args) {
        
    }
}
