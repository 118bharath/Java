public class Example {
    public static void main(String[] args) {
        int n=3;
        int m=3;

        int[][] arr=new int[n][m];
        int it=1;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=it;
                it++;
            }
        }

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    } 
}
