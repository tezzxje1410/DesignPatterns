package vn.edu.patternsdemo;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.collections.FXCollections;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;

public class PrimaryController implements Initializable {

    // Ánh xạ danh sách chọn mẫu thiết kế từ file FXML
    @FXML
    private ListView<String> patternListView; 

    // Ánh xạ khung hiển thị kết quả kiểm thử Console từ file FXML
    @FXML
    private TextArea resultTextArea; 

    /**
     * Hàm khởi tạo giao diện - Tự động chạy ngay khi màn hình được nạp lên
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Đổ dữ liệu 5 mẫu thiết kế Giỏ A vào danh sách hiển thị trên UI
        patternListView.setItems(FXCollections.observableArrayList(
            "Singleton", 
            "Abstract Factory", 
            "Factory Method", 
            "Builder", 
            "Prototype",
            "Composite",
            "Decorator",
            "Bridge",
            "Flyweight",
            "Facade",
            "Adapter",
            "Proxy"
        ));
    }

    /**
     * Hàm xử lý sự kiện khi click nút bấm hành động trên giao diện JavaFX.
     * Mọi logic kiểm thử nghiệp vụ đều được kích hoạt an toàn từ đây.
     */
    @FXML
    private void handleRunTestButton() {
        // 1. Trích xuất tên mẫu thiết kế đang được click chọn trên màn hình
        String selectedPattern = patternListView.getSelectionModel().getSelectedItem();
        
        // 2. Phòng thủ dữ liệu: Tránh lỗi crash ứng dụng nếu sinh viên chưa chọn mục nào
        if (selectedPattern == null) {
            resultTextArea.setText("HỆ THỐNG: Vui lòng chọn một mẫu thiết kế từ danh sách trước khi bấm nút!");
            return;
        }
        
        // 3. Đấu nối luồng: Đẩy tên mẫu sang file DesignPatternTester để chạy các kịch bản nghiệp vụ
        String outputResult = DesignPatternTester.runTest(selectedPattern);
        
        // 4. Kết xuất dữ liệu: Cập nhật văn bản kết quả lên màn hình đồ họa đồ thị JavaFX
        resultTextArea.setText(outputResult);
    }
}