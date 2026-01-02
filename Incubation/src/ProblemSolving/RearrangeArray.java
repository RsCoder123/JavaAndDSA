package ProblemSolving;

public class RearrangeArray {
    public static void main(String[] args) {
        int arr[] = new int[]{1,2,3,4,5,6};
        int count =0;
        int i=0;
        int j = arr.length-1;
        int res[] = new int[arr.length];
        //{7, 1, 6, 2, 5, 3, 4}
        while(i<=j){
            if(i != j) {
                res[count++] = arr[j];
                res[count++] = arr[i];
            } else {
                res[count] = arr[i];
            }
            i++;
            j--;
        }
        for(int k =0;k<arr.length;k++){
            System.out.print(res[k]+",");
        }
    }
}
