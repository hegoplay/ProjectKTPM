const Voucher = require('./Voucher');

function Vendor({
  joinedDate,
  shopName,
  shopDescription,
  vouchers = []
}) {
  this.joinedDate = joinedDate;
  this.shopName = shopName;
  this.shopDescription = shopDescription;
  this.vouchers = vouchers;

  // Method: đăng sản phẩm
  this.dangSanPham = function () {
    console.log(`${this.shopName} đã đăng một sản phẩm mới.`);
  };

  // Method: cập nhật sản phẩm
  this.capNhatSanPham = function () {
    console.log(`${this.shopName} đã cập nhật một sản phẩm.`);
  };

  // Method: xóa sản phẩm
  this.xoaSanPham = function () {
    console.log(`${this.shopName} đã xóa một sản phẩm.`);
  };

  // Method: xem đánh giá
  this.xemDanhGia = function () {
    console.log(`${this.shopName} đang xem đánh giá của người dùng.`);
  };

  // Method: thống kê doanh thu
  this.thongKeDoanhThu = function () {
    // Đây là giả lập, bạn có thể thay bằng logic thật
    const doanhThu = Math.floor(Math.random() * 10000000);
    console.log(`Doanh thu hiện tại của ${this.shopName} là ${doanhThu} VND.`);
    return doanhThu;
  };
}

module.exports = Vendor;
