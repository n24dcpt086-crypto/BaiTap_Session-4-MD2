import java.util.Scanner;

public class BaiTap3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số phần tử của mảng: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i+1) +": ");
            arr[i] = sc.nextInt();
        }
        selectionSortDesc(arr);
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println("\nNhập số cần tìm: ");
        int key = sc.nextInt();
        int linearResult = linearSearch(arr, key);
        int binaryResult = binarySearchDesc(arr, key); // sửa ar -> arr
        System.out.println("----- KẾT QUẢ -----");
        if (linearResult != -1) {
            System.out.println("Tìm tuyến tính: Tìm thấy tại vị trí " + linearResult);
        } else {
            System.out.println("Tìm tuyến tính: Không tìm thấy");
        }
        if (binaryResult != -1) {
            System.out.println("Tìm nhị phân: Tìm thấy tại vị trí " + binaryResult);
        } else {
            System.out.println("Tìm nhị phân: Không tìm thấy");
        }
    }
    public static void selectionSortDesc(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }
    }
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }
    public static int binarySearchDesc(int[] arr, int key) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}