public class ReverseWord {
    static void reverse(char str[]){
        int n=str.length;
        int start=0;
        for(int i=0;i<n;i++){
            if(str[i]==' '){
                rev(str, start, i-1);
                start=i+1;
            }
        }
        rev(str, start, n-1);
        rev(str, 0, n-1);
    }
    private static void rev(char str[],int low,int high){
        low=0;
        high=str.length;
        while(low<=high){
            char temp=str[low];
            str[low]=str[high];
            str[high]=temp;
            low++;
            high--;
        }
    }
    public static void main(String[] args) {
        
    }
}
