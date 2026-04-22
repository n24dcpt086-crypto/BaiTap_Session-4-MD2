import java.util.Scanner;

public class BaiTap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập phần tư của mảng: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int i;
        for (i = 1; i < n; i++) {
            System.out.print("Nhâp phần tử thứ " + i + ": ");
            arr[i] = sc.nextInt();
        }
        for (i = 1; i < n-1; i++) {
            for(int j =1; j<n-i-1; j++) {
                if (arr[j]< arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("Mảng sau khi sắp xếp giảm dần: ");
        for(i =1; i< n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
