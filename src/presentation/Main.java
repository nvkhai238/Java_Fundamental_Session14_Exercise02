package presentation;

import business.DataService;
import model.DataProcessor;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> inputList = new ArrayList<>();

        System.out.println("=== CHƯƠNG TRÌNH CHUYỂN ĐỔI SỐ VÀ XỬ LÝ NGOẠI LỆ ===");
        System.out.println("Nhập các chuỗi dữ liệu (Nhập 'exit' để kết thúc và xem kết quả):");

        // Nhập dữ liệu từ bàn phím
        while (true) {
            System.out.print("Nhập chuỗi: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            inputList.add(input);
        }

        // xử lý logic
        DataService dataService = new DataService();
        DataProcessor result = dataService.processStrings(inputList);

        // Hiển thị kết quả thống kê
        System.out.println("\n---------------- KẾT QUẢ THỐNG KÊ ----------------");
        System.out.println("Số lượng chuỗi hợp lệ: " + result.getValidNumbers().size());
        System.out.println("Số lượng chuỗi không hợp lệ: " + result.getInvalidStrings().size());

        System.out.println("Danh sách các số nguyên hợp lệ: " + result.getValidNumbers());
        if (!result.getInvalidStrings().isEmpty()) {
            System.out.println("Danh sách các chuỗi lỗi: " + result.getInvalidStrings());
        }
        System.out.println("--------------------------------------------------");

        scanner.close();
    }
}