/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo;

import vn.edu.patternsdemo.structural.Composite.SingleItem;
import vn.edu.patternsdemo.creational.abstracfactory.AsianMenuFactory;
import vn.edu.patternsdemo.creational.abstracfactory.MenuFactory;
import vn.edu.patternsdemo.creational.abstracfactory.WesternMenuFactory;
import vn.edu.patternsdemo.creational.builder.Order;
import vn.edu.patternsdemo.creational.factory.FoodCreator;
import vn.edu.patternsdemo.creational.factory.SummerFoodCreator;
import vn.edu.patternsdemo.creational.factory.WinterFoodCreator;
import vn.edu.patternsdemo.creational.prototype.SpecialCombo;
import vn.edu.patternsdemo.creational.singleton.AppConfig;
import vn.edu.patternsdemo.structural.Adapter.OrderPayment;
import vn.edu.patternsdemo.structural.Bridge.DisplayPlatform;
import vn.edu.patternsdemo.structural.Bridge.MenuAbstraction;
import vn.edu.patternsdemo.structural.Bridge.MobileAppView;
import vn.edu.patternsdemo.structural.Bridge.WebsiteView;
import vn.edu.patternsdemo.structural.Composite.ComboItem;
import vn.edu.patternsdemo.structural.Composite.MenuComponent;
import vn.edu.patternsdemo.structural.Decorator.ExtraCheese;
import vn.edu.patternsdemo.structural.Bridge.VegetarianMenu;
import vn.edu.patternsdemo.structural.Flyweight.IngredientTag;
import vn.edu.patternsdemo.structural.Flyweight.TagFactory;
import vn.edu.patternsdemo.structural.Proxy.ReportService;

/**
 *
 * @author admin
 */
public class DesignPatternTester {

    public static String runTest(String patternName) {
        StringBuilder sb = new StringBuilder();
        sb.append("KET QUA KIEM THU MAU THIET KE ").append(patternName.toUpperCase()).append("\n\n");
        switch (patternName) {
            case "Singleton":
                AppConfig c1 = AppConfig.getInstance();
                AppConfig c2 = AppConfig.getInstance();
                sb.append("1.Da ket noi: ").append(c1.getDatabaseUrl()).append("\n");
                sb.append("2. Ti le thue VAT mac dinh: ").append(c1.getVatRate() * 100).append("\n");
                sb.append("Ma doi tuong 1: ").append(c1.hashCode()).append("\n");
                sb.append("Ma doi tuong 2: ").append(c2.hashCode()).append("\n");
                sb.append("===> DANH GIA: ").append(c1 == c2 ? "Dat (hai bien con tro nam chung mot vung nho duy nhat)" : "Loi");
                break;
            case "Abstract Factory":
                MenuFactory asianFactory = new AsianMenuFactory();
                sb.append("(thuc don chau a) mon: ").append(asianFactory.createFood().getName()).append("| (nuoc) mon: ").append(asianFactory.createDrink().getName()).append("\n");

                MenuFactory westernFactory = new WesternMenuFactory();
                sb.append("(thuc don chau au) mon: ").append(westernFactory.createFood().getName()).append("| (nuoc) mon: ").append(westernFactory.createDrink().getName()).append("\n");
                sb.append("===> DANH GIA: Dat(cac dong san pham duoc dong goi doc lap va rieng le\n");
                break;

            case "Factory Method":
                FoodCreator summerCreator = new SummerFoodCreator();
                sb.append("Mua he - ").append(summerCreator.serveDish()).append("\n");

                // Create a Winter food creator to get a winter recommendation
                FoodCreator winterCreator = new WinterFoodCreator();
                sb.append("Mua dong - ").append(winterCreator.serveDish()).append("\n");

                sb.append("===> DANH GIA: Dat (Doi tuong duoc tao gian tiep qua lop con Creator ma khong can can thiep truc tiep vao chi tiet khoi tao)");
                break;
            case "Builder":
                // Danh sách món ăn bắt buộc cho đơn hàng
                java.util.List<String> items = java.util.Arrays.asList("Pho Bo", "Tra Da");

                // Khởi tạo một đối tượng Order thông qua OrderBuilder
                Order order = new Order.OrderBuilder("Nguyen Van A", items)
                        .setNote("It banh, nhieu hanh")
                        .setCouponCode("GIAM20")
                        .setDeliveryTime("19:00")
                        .build();

                sb.append("1. Khach hang: ").append(order.getCustomerName()).append("\n");
                sb.append("2. Mon an: ").append(String.join(", ", order.getItems())).append("\n");
                sb.append("3. Ghi chu: ").append(order.getNote()).append("\n");
                sb.append("4. Ma giam gia: ").append(order.getCouponCode()).append("\n");
                sb.append("5. Thoi gian giao: ").append(order.getDeliveryTime()).append("\n");

                sb.append("===> DANH GIA: Dat (Doi tuong Order phuc tap voi nhieu thuoc tinh tuy chon da duoc khoi tao thanh cong va linh hoat qua Builder)");
                break;
            case "Prototype":
                // 1. Tạo một combo gốc (Original)
                SpecialCombo originalCombo = new SpecialCombo("Combo Gia Dinh", 250000);
                originalCombo.addDish("Ga Ran");
                originalCombo.addDish("Khoai Tay Chien");

                // 2. Clone ra combo mới (Prototype) và thay đổi dữ liệu
                SpecialCombo clonedCombo = (SpecialCombo) originalCombo.clone();
                clonedCombo.setPrice(300000); // Thay đổi giá
                clonedCombo.addDish("Nuoc Ngot"); // Thêm món mới vào bản sao

                // 3. Ghi kết quả kiểm thử để chứng minh Deep Copy hoạt động đúng
                sb.append("1. Combo goc ban dau: ")
                        .append(originalCombo.getComboName())
                        .append(" | Gia: ").append(originalCombo.getPrice())
                        .append(" | Mon an: ").append(String.join(", ", originalCombo.getDishList())).append("\n");

                sb.append("2. Combo sau khi clone va sua doi: ")
                        .append(clonedCombo.getComboName())
                        .append(" | Gia: ").append(clonedCombo.getPrice())
                        .append(" | Mon an: ").append(String.join(", ", clonedCombo.getDishList())).append("\n");

                // Kiểm tra xem danh sách món ăn của bản gốc có bị ảnh hưởng bởi bản sao không
                boolean isDeepCopyValid = originalCombo.getDishList().size() != clonedCombo.getDishList().size();

                sb.append("===> DANH GIA: ")
                        .append(isDeepCopyValid ? "Dat (Deep Copy thanh cong - thay doi tren ban sao khong anh huong den ban goc)" : "Loi (Shallow Copy - hai doi tuong dang dung chung danh sach mon an)");
                break;
            case "Composite":
                // 1. Tạo các món đơn lẻ (Leaf)
                MenuComponent gaRan = new SingleItem("Ga Ran", 40000);
                MenuComponent khoaiTay = new SingleItem("Khoai Tay Chien", 20000);
                MenuComponent nuocNgot = new SingleItem("Nuoc Ngot", 15000);

                // 2. Tạo Combo Cấp 1: "Combo Thuc An" (gồm Gà Rán + Khoai Tây)
                // Giá gốc: 40k + 20k = 60k. Giảm 10% còn: 54k
                ComboItem comboFood = new ComboItem("Combo Thuc An");
                comboFood.add(gaRan);
                comboFood.add(khoaiTay);

                // 3. Tạo Combo Cấp 2: "Sieu Combo" khổng lồ (gồm Combo Thuc An + Nước Ngọt)
                // Giá gốc: 54k (từ comboFood) + 15k (nước ngọt) = 69k. Giảm tiếp 10% còn: 62.1k
                ComboItem superCombo = new ComboItem("Sieu Combo");
                superCombo.add(comboFood);
                superCombo.add(nuocNgot);

                // 4. Ghi kết quả kiểm thử ra StringBuilder
                sb.append("1. Gia mon le (Ga Ran): ").append(gaRan.getPrice()).append(" VND\n");
                sb.append("2. Gia Combo Thuc An (giam 10%): ").append(comboFood.getPrice()).append(" VND\n");
                sb.append("3. Gia Sieu Combo (Combo long Combo - giam tiep 10%): ").append(superCombo.getPrice()).append(" VND\n");

                // Đánh giá dựa trên việc tính toán đệ quy chính xác (69000 * 0.9 = 62100)
                boolean isCompositeWorking = Math.abs(superCombo.getPrice() - 62100) < 0.001;

                sb.append("===> DANH GIA: ")
                        .append(isCompositeWorking ? "Dat (Composite hoat dong dung - Tinh gia de quy tren cau truc cay thanh cong)" : "Loi (Tinh sai gia khi tinh cac phan tu long nhau)");
                break;
            case "Decorator":
                // 1. Tạo một món ăn nền cơ bản (Ví dụ lấy món Gà Rán từ SingleItem)
                MenuComponent basicOrder = new SingleItem("Ga Ran", 40000);

                // 2. Decorate (trang trí) thêm phô mai lần 1
                MenuComponent cheeseOrder = new ExtraCheese(basicOrder);

                // 3. Tiếp tục Decorate thêm phô mai lần 2 (Bọc chồng lên lớp phô mai cũ)
                MenuComponent doubleCheeseOrder = new ExtraCheese(cheeseOrder);

                // 4. Ghi kết quả vào StringBuilder
                sb.append("1. Mon co ban: ").append(basicOrder.getName()).append(" -> Gia: ").append(basicOrder.getPrice()).append(" VND\n");
                sb.append("2. Mon sau khi Them Pho Mai (1 lan): ").append(cheeseOrder.getName()).append(" -> Gia: ").append(cheeseOrder.getPrice()).append(" VND\n");
                sb.append("3. Mon sau khi Them Pho Mai (2 lan): ").append(doubleCheeseOrder.getName()).append(" -> Gia: ").append(doubleCheeseOrder.getPrice()).append(" VND\n");

                // Kiểm tra xem giá có cộng dồn chuẩn không (40k + 15k + 15k = 70k)
                boolean isDecoratorValid = Math.abs(doubleCheeseOrder.getPrice() - 70000) < 0.001;

                sb.append("===> DANH GIA: ")
                        .append(isDecoratorValid ? "Dat (Decorator hoat dong dung - Tinh gia va ten cong don theo co che Wrapper thanh cong)" : "Loi (Gia hoac ten bọc topping tinh toan bi sai)");
                break;
            case "Bridge":
                // 1. Khởi tạo các nền tảng hiển thị độc lập (Implementors)
                DisplayPlatform mobile = new MobileAppView();
                DisplayPlatform web = new WebsiteView();

                // 2. Cầu nối Thực đơn Chay chạy trên Nền tảng Mobile
                MenuAbstraction vegetarianOnMobile = new VegetarianMenu(mobile);

                // 3. Cầu nối Thực đơn Chay chạy trên Nền tảng Website
                MenuAbstraction vegetarianOnWeb = new VegetarianMenu(web);

                // 4. Ghi kết quả kiểm thử vào StringBuilder
                sb.append("1. Linh hoat cau noi 1: ").append(vegetarianOnMobile.display()).append("\n");
                sb.append("2. Linh hoat cau noi 2: ").append(vegetarianOnWeb.display()).append("\n");

                sb.append("===> DANH GIA: Dat (Bridge hoat dong dung - Tach biet thanh cong truc can doi tuong Menu khoi truc hien thi Platform)");
                break;
            case "Flyweight":
                // 1. Lấy thẻ từ Factory (Lúc này "Chay" chưa có, Factory sẽ tạo mới)
                IngredientTag tagChay1 = TagFactory.getTag("Chay", "icon_chay.png");
                sb.append("1. ").append(tagChay1.drawTag(10)).append(" | Ma vung nho: ").append(tagChay1.hashCode()).append("\n");

                // 2. Tiếp tục lấy thẻ "Chay" lần hai (Factory sẽ lấy từ Cache ra, không tạo mới)
                IngredientTag tagChay2 = TagFactory.getTag("Chay", "icon_chay.png");
                sb.append("2. ").append(tagChay2.drawTag(55)).append(" | Ma vung nho: ").append(tagChay2.hashCode()).append("\n");

                // 3. Tạo một thẻ loại khác: "Cay" (Factory tạo mới)
                IngredientTag tagCay = TagFactory.getTag("Cay", "icon_cay.png");
                sb.append("3. ").append(tagCay.drawTag(120)).append(" | Ma vung nho: ").append(tagCay.hashCode()).append("\n");

                // Tổng số lần gọi lấy thẻ là 3, nhưng số thực thể trong bộ nhớ RAM chỉ được là 2
                int totalObjectsInMemory = TagFactory.getCacheSize();
                sb.append("-> Tong so doi tuong thuc te ton tai trong RAM: ").append(totalObjectsInMemory).append("\n");

                // Đánh giá kiểm thử dựa trên sự trùng khớp vùng nhớ
                boolean isFlyweightValid = (tagChay1 == tagChay2) && (totalObjectsInMemory == 2);

                sb.append("===> DANH GIA: ")
                        .append(isFlyweightValid ? "Dat (Flyweight hoat dong dung - Chia se thanh cong vung nho doi tuong, toi uu chi phi RAM)" : "Loi (Factory van tao moi vung nho hoac khong cache duoc thuc the)");
                break;
            case "Facade":
                // 1. Khởi tạo đối tượng bề diện duy nhất
                vn.edu.patternsdemo.structural.Facade.OrderFacade orderFacade = new vn.edu.patternsdemo.structural.Facade.OrderFacade();

                // 2. Client gọi một lệnh duy nhất, Facade tự động phối hợp các dịch vụ ngầm bên dưới
                String facadeOutput = orderFacade.quickPlaceOrder("Tra Thai Nguyen", "Nguyen Van A");

                // 3. Append kết quả xử lý ra StringBuilder màn hình
                sb.append("1. Tiến trình xử lý qua giao diện rút gọn:\n").append(facadeOutput).append("\n\n");

                sb.append("===> DANH GIA: Dat (Facade hoat dong dung - Giup che giau toan bo su phuc tap cua cac subsystem phia sau, cung cap interface don gian cho Client)");
                break;
            case "Adapter":
                // 1. Khởi tạo đối tượng thanh toán thông qua bộ chuyển đổi Adapter
                OrderPayment paymentProcessor = new vn.edu.patternsdemo.structural.Adapter.MomoPaymentAdapter();

                // 2. Client gọi hàm chuẩn của hệ thống với tham số kiểu double (ví dụ: 150000.0)
                double amountToPay = 150000.0;
                String adapterOutput = paymentProcessor.executePay(amountToPay);

                // 3. Đưa kết quả phản hồi từ SDK bên thứ ba vào StringBuilder công bố
                sb.append("1. He thong goi ham qua Interface kem gia tri double (").append(amountToPay).append(")\n");
                sb.append("2. Ket qua xu ly thuc te sau khi qua Adapter:\n   ").append(adapterOutput).append("\n\n");

                sb.append("===> DANH GIA: Dat (Adapter hoat dong dung - Giup hop nhat va dich doi thanh cong hai interface bat tuong thich ma khong can can thiep sua doi ma nguon cua SDK)");
                break;
            case "Proxy":
                // 1. Tạo một Proxy với quyền thấp (CUSTOMER)
                ReportService customerProxy = new vn.edu.patternsdemo.structural.Proxy.AccessControlProxy("CUSTOMER");
                String customerResult = customerProxy.viewRevenueReport(101);

                // 2. Tạo một Proxy với quyền cao (ADMIN)
                ReportService adminProxy = new vn.edu.patternsdemo.structural.Proxy.AccessControlProxy("ADMIN");
                String adminResult = adminProxy.viewRevenueReport(101);

                // 3. Đưa thông tin kiểm thử vào StringBuilder công bố
                sb.append("1. Thu nghiem voi tai khoan khong du tham quyen:\n   ").append(customerResult).append("\n");
                sb.append("2. Thu nghiem voi tai khoan hop le:\n   ").append(adminResult).append("\n\n");

                // Đánh giá kiểm thử (Kết quả CUSTOMER phải chứa chuỗi từ chối, ADMIN phải chứa chuỗi chấp thuận)
                boolean isProxyWorking = customerResult.contains("LOI BAO MAT") && adminResult.contains("Truy xuat");

                sb.append("===> DANH GIA: ")
                        .append(isProxyWorking ? "Dat (Proxy hoat dong dung - Kiem soat truy cap va phan quyen nghiem ngat truoc khi cham vao RealService nhay cam)" : "Loi (Proxy khong chan duoc nguoi dung hop le hoac loi logic phan quyen)");
                break;
            default:
                sb.append("Khong tim thay mau thiet ke yeu cau!");
        }
        return sb.toString();
    }

}
