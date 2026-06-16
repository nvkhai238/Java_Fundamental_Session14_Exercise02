package model;

import java.util.ArrayList;

public class DataProcessor {
    // Đổi sang Integer để lưu trữ số nguyên đã chuyển đổi thành công
    private final ArrayList<Integer> validNumbers;
    private final ArrayList<String> invalidStrings;

    public DataProcessor() {
        this.validNumbers = new ArrayList<>();
        this.invalidStrings = new ArrayList<>();
    }

    public ArrayList<Integer> getValidNumbers() {
        return validNumbers;
    }

    public ArrayList<String> getInvalidStrings() {
        return invalidStrings;
    }

    // Phương thức bổ trợ để thêm dữ liệu
    public void addValidNumber(int number) {
        this.validNumbers.add(number);
    }

    public void addInvalidString(String str) {
        this.invalidStrings.add(str);
    }
}