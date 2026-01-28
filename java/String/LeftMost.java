public class LeftMost {
    static int Method(String str){
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    return i;
                }
            }
        }
        return -1;
    }
    private static int CHAR=256;
    static int Method2(String str){
        int count[]=new int[CHAR];
        for(int i=0;i<str.length();i++){
            count[str.charAt(i)]++;
        }
        for(int i=0;i<str.length();i++){
            if(count[str.charAt(i)]>1){
                return i;
            }
        }
        return -1;
    }
    static int Method3(String str){
        boolean visited[]=new boolean[CHAR];
        int res=-1;
        for(int i=str.length()-1;i>=0;i--){
            if(visited[str.charAt(i)]){
                res=i;
            }
            else{
                visited[str.charAt(i)] =true;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        
    }
}
