Phan 1: Thiet ke Kien truc & Logic

    1. Danh sach cong cu va Annotation su dung:

        Ma Tour (tourCode):

        @NotBlank: Annotation chuan (Field-level) de chan chuoi rong hoac chi chua khoang trang.

        @Pattern: Annotation chuan (Field-level) dung regex ^(VN|INT)_\d{5}$ de ep kieu dinh dang ma tour.
        
        Gia tien (adultPrice, childPrice):
        
        @NotNull: Annotation chuan (Field-level) de chan viec khong gui du lieu.
        
        @Positive: Annotation chuan (Field-level) bat buoc so tien phai lon hon 0.
        
        @ValidPriceRatio: Custom Annotation (Class-level) gan len DTO de kiem tra logic cheo (gia tre em <= gia nguoi lon).

    2. Lich trinh (startDate, endDate):

        @NotNull: Annotation chuan (Field-level).
        
        @FutureOrPresent: Annotation chuan (Field-level) de dam bao ngay khoi hanh khong phai la ngay trong qua khu.
        
        @ValidDateRange: Custom Annotation (Class-level) de kiem tra logic cheo (ngay ket thuc phai sau ngay khoi hanh).

2. Luong du lieu (Data Flow):

    Client: Nguoi dung nhap thong tin vao form HTML va an "Submit Form". Trinh duyet gui mot POST request kem payload den
    /tour/create.
    
    DispatcherServlet: Spring MVC tiep nhan request va tim den TourController.
    
    Validation Interceptor: Truoc khi chay vao ham, Spring thay the @Valid truoc TourDto nen se kich hoat Hibernate
    Validator.
    
    Validator Execution: He thong kiem tra lan luot cac Field-level annotation. Neu pass, tiep tuc kiem tra cac Class-level
    annotation.
    
    BindingResult: Neu co bat ky luat nao bi vi pham, Spring dong goi loi (kem cau thong bao) vao doi tuong BindingResult.
    
    Controller Logic: Trong ham processCreateTour, lenh if (bindingResult.hasErrors()) tra ve true. Controller return
    chuoi "create-tour" thay vi luu xuong DB.
    
    View Render: Thymeleaf nhan lai model tour (chua du lieu khach vua nhap) va cac ma loi. Ve lai giao dien kem the th:
    errors mau do roi tra ve cho trinh duyet.

Phan 3: Kich ban Test rui ro (Test Cases)
He thong da duoc thiet ke de chong chiu cac luong du lieu doc hai, dam bao Controller luon an toan va khong bao gio gay
ra loi 500 Internal Server Error (Crash Server).

    Kich ban 1: Nguoi dung co tinh xoa thuoc tinh "required" tren HTML va de trong toan bo form (Null Injection)
    
        Du lieu gui len: Payload rong hoac cac truong deu la null.
    
        Cach he thong chong chiu: * Cac annotation @NotBlank va @NotNull se lap tuc bat loi "khong duoc de trong".
    
        Diem mau chot: Ben trong code cua 2 Custom Validator (ValidDateRangeValidator va ValidPriceRatioValidator), ta da dat
        the IF de return true neu cac gia tri bi null. Viec nay giup he thong khong bi loi NullPointerException khi thuc hien
        cac phep tinh toan hoac so sanh thoi gian.
        
        Ket qua: Server tra ve ma 400 Bad Request (hien thi lai form kem loi mau do), khong bi 500.
    
    Kich ban 2: Nguoi dung am hieu IT dung Postman gui request co gia tre em am va dat hon nguoi lon
    
        Du lieu gui len: adultPrice = 1000, childPrice = -5000.
        
        Cach he thong chong chiu:
        
        Thuat toan se bi chan lai ngay o vong gui xe vi @Positive phat hien childPrice bi am.
        
        Cho du khach hang co sua lai thanh childPrice = 5000 de vuot qua @Positive, thi khi vao vong hai, Custom Annotation
        @ValidPriceRatio se mang 2 bien nay ra so sanh. Bieu thuc 5000 <= 1000 tra ve false.
        
        Ket qua: He thong tra loi ve Global Errors cua form, chan viec luu rac vao co so du lieu.
    
    Kich ban 3: Nhap ngay hoan thanh tour dien ra truoc ca ngay bat dau (Logic thoi gian phi ly)
    
        Du lieu gui len: startDate = 25-12-2026, endDate = 20-12-2026.
        
        Cach he thong chong chiu:
        
        Du lieu nay hoan toan vuot qua kiem tra @FutureOrPresent vi ca 2 ngay deu nam o tuong lai. Nhung day la mot bieu hien
        sai lech ve mat nghiep vu ma thuat toan tieu chuan khong the bat duoc.
        
        He thong se dua 2 bien nay vao @ValidDateRange. Ham isAfter() se phat hien ngay 20 khong the dung sau ngay 25.
        
        Ket qua: Bao loi "Ngay ket thuc phai sau ngay khoi hanh". Database duoc an toan tuyet doi truoc cac luong data bat hop
        ly nay. Luong xu ly bi ngat o Controller va chuyen huong ve View hien thi canh bao.