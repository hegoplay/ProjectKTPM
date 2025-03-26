import React from "react";
import Link from "next/link";
import { FaFacebookF, FaInstagram, FaPhoneAlt } from "react-icons/fa";



export default function Footer() {
  return (
    <footer className="bg-gray-500 text-white py-8 w-full mb-0">
      <div className="container mx-auto px-6 grid grid-cols-1 md:grid-cols-3 gap-6 text-sm">
        
        {/* Dịch vụ khách hàng */}
        <div>
          <h3 className="font-semibold mb-2">DỊCH VỤ KHÁCH HÀNG</h3>
          <ul className="space-y-1">
            <li>
              <Link href="/help-center" className="hover:underline">Trung tâm trợ giúp</Link>
            </li>
            <li>
              <Link href="/orders" className="hover:underline">Đơn hàng</Link>
            </li>
            <li>
              <Link href="/refund-policy" className="hover:underline">Trả hàng hoàn tiền</Link>
            </li>
            <li>
              <Link href="/shopee-policy" className="hover:underline">Chính sách Shopee</Link>
            </li>
            <li>
              <Link href="/security" className="hover:underline">Bảo mật Shopee</Link>
            </li>
          </ul>
        </div>

        {/* Thanh toán */}
        <div>
          <h3 className="font-semibold mb-2">THANH TOÁN</h3>
          <div className="flex items-center space-x-2">
            <Link href="https://momo.vn" target="_blank" rel="noopener noreferrer">
              <img src="/images/momo.png" alt="MoMo" className="h-6" />
            </Link>
          </div>
        </div>

        {/* Liên hệ */}
        <div>
          <h3 className="font-semibold mb-2">LIÊN HỆ</h3>
          <ul className="space-y-2">
            <li className="flex items-center space-x-2">
              {/* <FaFacebookF /> */}
              <img src="/images/facebook.png" alt="MoMo" className="h-5" />
              <Link href="https://facebook.com/shopee" target="_blank" rel="noopener noreferrer" className="hover:underline">Facebook</Link>
            </li>
            <li className="flex items-center space-x-2">
            <img src="/images/instagram.png" alt="MoMo" className="h-5" />
              <Link href="https://instagram.com/shopee" target="_blank" rel="noopener noreferrer" className="hover:underline">Instagram</Link>
            </li>
            <li className="flex items-center space-x-2">
              <FaPhoneAlt />
            1900 1221
            </li>
          </ul>
        </div>
      </div>

      {/* Địa chỉ - Không dùng thẻ <a> vì đây là thông tin thuần túy */}
      <div className="mt-6 text-center text-xs px-6">
        <p>
          Địa chỉ: Tầng 4-5-6, Tòa nhà Capital Place, số 29 đường Liễu Giai, Phường Ngọc Khánh, Quận Ba Đình, Hà Nội, Việt Nam.
        </p>
        <p>Tổng đài hỗ trợ: 19001221 - Email: cskh@hotro.shopee.vn</p>
        <p>Chịu Trách Nhiệm Quản Lý Nội Dung: Nguyễn Bùi Anh Tuấn</p>
        <p>
          Mã số doanh nghiệp: 0106773786 do Sở Kế hoạch & Đầu tư TP Hà Nội cấp lần đầu ngày 10/02/2015
        </p>
        <p>© 2015 - Bản quyền thuộc về Công ty TNHH Shopee</p>
      </div>
    </footer>
  );
};

