const Customer = require('../models/customer');
const Address = require('../models/address');
const User = require('../models/user');
const CartDetail = require('../models/cartDetail');
const BankAccount = require('../models/bankAccount');

// Dữ liệu mẫu tạm thời
let customers = [
  new Customer(
    "1", 
    5, 
    200, 
    [new Address("addr001", "Nguyễn Văn A", "0912345678", "123 Đường Lê Lợi, Quận 1", 0)],
    [], 
    new User("user123", "Nguyễn Văn A", "a@gmail.com", "0912345678", ["CUSTOMER"], new Date(), new Date()), 
    new CartDetail("prod123", 2, "1", "Electronics", "Mobile Phones"), 
    new BankAccount("123456789", new Date("2025-12-31"), "Nguyễn Văn A", "123 Đường Lê Lợi, Quận 1", 700000)
  )
];

// Lấy danh sách tất cả customer
exports.getAllCustomers = (req, res) => {
  res.json(customers);
};

// Lấy customer theo id
exports.getCustomerById = (req, res) => {
  const customerId = req.params.id;
  const customer = customers.find(c => c.customerId === customerId);
  if (customer) {
    res.json(customer);
  } else {
    res.status(404).json({ message: "Customer not found" });
  }
};

// Thêm customer mới
exports.addCustomer = (req, res) => {
  const { customerId, soLuongDonHang, diemTichLuy, address, hoaDon, user, cart, bank } = req.body;

  const newCustomer = new Customer(customerId, soLuongDonHang, diemTichLuy, address, hoaDon, user, cart, bank);
  customers.push(newCustomer);
  res.status(201).json(newCustomer);
};

// Cập nhật thông tin customer
exports.updateCustomer = (req, res) => {
  const customerId = req.params.id;
  const { soLuongDonHang, diemTichLuy, address, hoaDon, user, cart, bank } = req.body;

  let customer = customers.find(c => c.customerId === customerId);
  if (customer) {
    customer.soLuongDonHang = soLuongDonHang || customer.soLuongDonHang;
    customer.diemTichLuy = diemTichLuy || customer.diemTichLuy;
    customer.address = address || customer.address;
    customer.hoaDon = hoaDon || customer.hoaDon;
    customer.user = user || customer.user;
    customer.cart = cart || customer.cart;
    customer.bank = bank || customer.bank;
    res.json(customer);
  } else {
    res.status(404).json({ message: "Customer not found" });
  }
};

// Xóa customer
exports.deleteCustomer = (req, res) => {
  const customerId = req.params.id;
  customers = customers.filter(c => c.customerId !== customerId);
  res.status(200).json({ message: "Customer deleted successfully" });
};
