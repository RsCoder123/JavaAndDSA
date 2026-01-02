class Controller {
    public static void main(String[] args) {

        int n = 5;
        int[][] resultArr = new int[n][n];

        int top = 0;
        int bottom = n - 1;
        int num = 1;
        boolean forward = true;

        while (top <= bottom) {

            if (forward) {
                for (int j = 0; j < n; j++)
                    resultArr[top][j] = num++;
                top++;
            } else {
                // fill bottom row left to right
                for (int j = 0; j < n; j++)
                    resultArr[bottom][j] = num++;
                bottom--;
            }

            forward = !forward;
        }

        // print
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(resultArr[i][j] + " ");
            System.out.println();
        }
    }
}
