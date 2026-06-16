package business;

import model.DataProcessor;
import java.util.ArrayList;

public class DataService {

    public DataProcessor processStrings(ArrayList<String> inputList) {
        DataProcessor processor = new DataProcessor();

        for (String str : inputList) {
            try {
                // Thử chuyển đổi chuỗi sang số nguyên
                int number = Integer.parseInt(str.trim());
                // Nếu thành công, thêm vào danh sách hợp lệ
                processor.addValidNumber(number);
            } catch (NumberFormatException e) {
                // Nếu xảy ra lỗi
                processor.addInvalidString(str);
            }
        }

        return processor;
    }
}