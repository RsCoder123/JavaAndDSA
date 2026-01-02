package ProblemSolving;

public class RightandLeftShiftElement {
    public static void main(String[] args) {
        int arr[] = new int[]{1, 2, 3, 4, 5};
        int  k =7;
        int right = Math.abs(arr.length - k);
        String direction = "left";
        if(direction.equals("left")) {
            for (int i = 0; i < k; i++) {
                shiftingLeftDirectArray(arr);
            }
        }
        if(direction.equals("right")) {
            for (int i = 0; i < right; i++) {
                shiftingLeftDirectArray(arr);
            }
        }
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
public static void shiftingLeftDirectArray(int arr[]){
    int temp = arr[0];
    for(int i =0;i<arr.length-1;i++){
        arr[i] = arr[i+1];
    }
    arr[arr.length -1] = temp;
}
}
