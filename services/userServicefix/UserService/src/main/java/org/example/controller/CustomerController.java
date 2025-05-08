package org.example.controller;

import org.example.model.Customer;
import org.example.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Thêm mới customer
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer addCustomer(@RequestBody Customer customer) {
        // Lấy customer từ yêu cầu và gọi service để lưu vào database
        return customerService.addCustomer(customer);
    }

    // Cập nhật thông tin customer
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable String id, @RequestBody Customer updatedCustomer) {
        // Gọi service để cập nhật thông tin customer
        Customer customer = customerService.updateCustomer(id, updatedCustomer);

        // Nếu customer tồn tại, trả về customer đã được cập nhật
        if (customer != null) {
            return customer;
        }

        // Nếu không tìm thấy customer, trả về lỗi 404 (Not Found)
        throw new RuntimeException("Customer not found with id " + id);
    }

    // Xóa customer theo ID
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(@PathVariable String id) {
        // Gọi service để xóa customer theo id
        if (!customerService.deleteCustomer(id)) {
            // Nếu không tìm thấy customer, trả về lỗi 404 (Not Found)
            throw new RuntimeException("Customer not found with id " + id);
        }
    }

    // Lấy tất cả customer
    @GetMapping
    public Iterable<Customer> getAllCustomers() {
        // Lấy danh sách tất cả customer từ service
        return customerService.getAllCustomers();
    }

    // Lấy customer theo ID
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable String id) {
        // Lấy customer theo id từ service
        Customer customer = customerService.getCustomerById(id);
        if (customer != null) {
            return customer;
        }
        // Nếu không tìm thấy customer, trả về lỗi 404 (Not Found)
        throw new RuntimeException("Customer not found with id " + id);
    }
}
