package com.library.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;

// Chú ý: Import này có thể gây lỗi nếu bạn không có class Request (tên file Request.java)
import main.java.com.library.controller.Request; 
import com.library.service.LibraryService;

// Import này có thể gây lỗi nếu bạn không có các class này
import main.java.com.library.model.LibraryItem; 


public class RequestController {
    // Khai báo dịch vụ (LibraryService)
    private final LibraryService service = LibraryService.getInstance();
    
    // Dùng Map để ánh xạ lệnh (String) sang hàm xử lý (Consumer<Request>)
    private final Map<String, Consumer<Request>> commandMap = new HashMap<>(); 
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Hàm khởi tạo: Định nghĩa các lệnh được hỗ trợ và hàm xử lý tương ứng
     */
    public RequestController() {
        // *** ĐÃ SỬA LỖI: Dùng commandMap.put thay cho CommandAPDU.put ***
        commandMap.put("lookup", this::handleLookup);
        commandMap.put("search", this::handleSearch);
        commandMap.put("add", this::handleAdd);
        commandMap.put("view_page", this::handleViewPage);
        commandMap.put("exit", this::handleExit); // Thêm lệnh thoát
    }

    /**
     * Phương thức bắt đầu vòng lặp lệnh của ứng dụng console
     */
    public void start() {
        System.out.println("Chào mừng đến với Hệ thống Quản lý Thư viện Mini.");
        
        // *** ĐÃ SỬA LỖI: Thêm vòng lặp để giữ chương trình chạy ***
        while (true) {
            System.out.print("\nAction (lookup/search/add/exit): ");
            String input = scanner.nextLine().trim();
            
            if (input.equalsIgnoreCase("exit")) {
                dispatch(new Request("exit", null, null)); // Gọi lệnh thoát
                break;
            }

            // Phân tích input thô thành Request object
            try {
                Request request = parseInput(input);
                dispatch(request);
            } catch (IllegalArgumentException e) {
                System.err.println("Lỗi cú pháp: " + e.getMessage());
            } catch (Exception e) {
                 System.err.println("Lỗi xử lý hệ thống: " + e.getMessage());
            }
        }
    }

    private Request parseInput(String input) throws IllegalArgumentException {
        if (input.isEmpty()) throw new IllegalArgumentException("Lệnh không hợp lệ.");

        // Giả sử định dạng: action [tham số 1] [tham số 2] ... [keyword/ID]
        List<String> parts = Arrays.asList(input.split("\\s+"));
        if (parts.isEmpty()) throw new IllegalArgumentException("Lệnh không hợp lệ.");

        String action = parts.get(0).toLowerCase();
        
        // Các tham số khác
        List<String> params = (parts.size() > 1) ? parts.subList(1, parts.size()) : List.of();
        String keyword = null; // Để đơn giản, keyword sẽ là tham số cuối cùng
        
        if (!params.isEmpty()) {
             keyword = params.get(params.size() - 1);
        }

        return new Request(action, keyword, params);
    }

    private void dispatch(Request request) {
        Consumer<Request> handler = commandMap.get(request.getAction());
        if (handler != null) {
            handler.accept(request);
        } else {
            System.out.println("Hành động không được hỗ trợ: " + request.getAction());
        }
    }

    // --- CÁC PHƯƠNG THỨC XỬ LÝ LỆNH (HANDLER METHODS) ---

    private void handleLookup(Request req) {
        if (req.getKeyword() == null) {
            System.out.println("Vui lòng cung cấp ID/từ khóa để tra cứu (lookup).");
            return;
        }
        LibraryItem item = service.getItemById(req.getKeyword());
        if (item != null) {
            System.out.println("Kết quả:");
            System.out.println(item);
        } else {
            System.out.println("Không tìm thấy mục thư viện với ID: " + req.getKeyword());
        }
    }

    private void handleSearch(Request req) {
        if (req.getKeyword() == null) {
             System.out.println("Vui lòng cung cấp từ khóa để tìm kiếm.");
             return;
        }
        List<LibraryItem> results = service.searchItems(req.getKeyword());
        System.out.println("--- Kết quả Tìm kiếm ('" + req.getKeyword() + "') ---");
        if (results.isEmpty()) {
            System.out.println("Không có kết quả nào.");
        } else {
            results.forEach(System.out::println);
        }
    }

    // *** PHƯƠNG THỨC BỊ THIẾU 1 ***
    private void handleAdd(Request req) {
        // Logic thêm mục thư viện mới
        if (req.getParams().size() < 4) {
             System.out.println("Lỗi: Thiếu tham số cho lệnh add (ví dụ: add ID Title Author Genre)");
             return;
        }
        // Giả định bạn có logic để thêm sách
        System.out.println("Thực hiện thêm mục mới với tham số: " + req.getParams());
    }

    // *** PHƯƠNG THỨC BỊ THIẾU 2 ***
    private void handleViewPage(Request req) {
        // Logic xem trang (ví dụ: xem trang kết quả tìm kiếm thứ N)
        if (req.getParams().isEmpty()) {
             System.out.println("Lỗi: Thiếu tham số trang (ví dụ: view_page 2)");
             return;
        }
        System.out.println("Thực hiện xem trang số: " + req.getParams().get(0));
    }

    private void handleExit(Request req) {
        System.out.println("Tạm biệt! Chương trình đã kết thúc.");
        scanner.close(); // Đóng Scanner
    }
}