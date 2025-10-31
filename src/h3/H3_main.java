package h3;

public class H3_main {
    public static void main(String[] args) {
        int i = 1;
        int j = 50;
        int k = 3;
        boolean a1 = i > j;
        boolean a2 = i > 200;
        boolean a3 = j > 100;
        k = -10;
        if (a1 == true && a2 == false && a3 == false) {
            k = 1;
        } else if (a1 == true && a2 == true && a3 == false) {
            k = 2;
        } else if (a1 == true && a2 == true && a3 == true) {
            k = 3;
        } else if (a1 == false && a2 == false && a3 == false) {
            k = 4;
        }else  {
            k = -10;
        }
    }
}


