package DSA.BitManupulation;

public class SetBit {
    public static void main(String[] args) {
        int a =13;
        //using left shift operator
       // 1 1 0 1
        if((a & (1 << 1)) !=0){
            System.out.println("Setbit");
        } else {
            System.out.println("Not set bit");
        }

        //using right shift
        if (((a >> 2) & 1) != 0) {
            System.out.println("setBit");
        } else {
            System.out.println(" not set bit");
        }
    }
}
