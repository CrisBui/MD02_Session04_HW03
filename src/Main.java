import java.util.Scanner;

public class Main {
    public static int binarySearch(int[] array, int value) {
        int left = 0;
        int right = array.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (array[mid] == value) {
                return mid;
            }
            if (array[mid] < value) {
                right = mid - 1;
            }
            if (array[mid] > value) {
                left = mid + 1;
            }

        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int lengthArray = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập các phần tử của mảng");
        int[] arr = new int[lengthArray];
        for (int i = 0 ; i < lengthArray; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            arr[i] = Integer.parseInt(sc.nextLine());
        }
        for(int i = lengthArray - 1; i > 0; i--){
            for(int j = i - 1; j >= 0; j-- ){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for(int i = 0; i < lengthArray; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.print("\nNhập số cần tìm: ");
        int n  = Integer.parseInt(sc.nextLine());
        boolean check = true;
        for(int i = 0; i < lengthArray; i++){
            if(n == arr[i]){
                System.out.printf("Tìm kiếm tuyến tính: Số %d có tại vị trí %d\n", n, i);
                check = false;
            }
        }
        if(check){
            System.out.printf("Mảng không tồn tại số %d \n", n);
            System.exit(0);
        }
        int i =  binarySearch(arr, n);
        System.out.printf("Tìm kiếm nhị phân: Số %d có tại vị trí %d", n, i);

    }
}