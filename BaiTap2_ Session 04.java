import java.util.Scanner;

public class Bai2_Session4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số hàng: ");
        int n = sc.nextInt();
        System.out.print("Nhập sô cột: ");
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        System.out.println("Nhập phần tử của mảng: ");
        for(int i= 0;i<n;i++) {
            for(int j=0;j<m;j++) {
                System.out.print("Phần tử ["+ i +"][" + j +"]: ");
                arr[i][j] = sc.nextInt();
            }
        }
        int tongChan = 0;
        int tongLe = 0;
        for (int i=0; i<n;i++){
            for(int j=0;j<m;j++) {
                if (arr[i][j]%2 ==0) {
                    tongChan += arr[i][j];
                } else {
                        tongLe += arr[i][j];
                }
            }
        }
        System.out.println("Tồng các số chăn là: " +tongChan);
        System.out.println("Tổng các số lẻ là: " +tongLe);
    }
}
