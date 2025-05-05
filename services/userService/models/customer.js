module.exports = class Customer {
    constructor(id, soLuongDonHang, diemTichLuy, address, hoaDon, user, cart, bank) {
      this.customerId = id;
      this.soLuongDonHang = soLuongDonHang;
      this.diemTichLuy = diemTichLuy;
      this.address = address;
      this.user = user;
      this.cart = cart;
      this.bank = bank;
    }
  };
  