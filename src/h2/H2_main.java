package h2;

public class  H2_main {
    public static void main(String[] args) {
        int i = 3;
        int j = 2;
        int k = 1;
        int min = 4;
        int max = 5;
        if(i<j && i<k) {
            min = i;
        }else if(j<i && j<k){
               min = j;
        }else if(k<i && k<j){
                min = k;
        }
        if(i>k && i>j){
            max = i;
        }else if(j>i && j>k){
            max = j;
        }else if(k>i && k>j){
            max = k;
        }
    }
}
