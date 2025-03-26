import Image from "next/image";
import { Search, ShoppingCart, Bell, MessageCircle, User } from "lucide-react";

export default function Header() {
  return (
    <header className="bg-[#B6E0EB] pt-1 pl-10 pr-10 pb-3 flex justify-between items-center w-full">
      {/* Logo + Ngôn ngữ */}
      <div className="flex flex-col items-center space-x-30">
        <div>
        <span className="text-sm text-gray-700 cursor-pointer">Kênh người bán</span>
        <span className="text-sm text-gray-700 cursor-pointer">| Tiếng Việt</span>
        </div>
       <button className="cursor-pointer">
       <Image
          src="/images/logoShopee.png"
          alt="LogoShopee"
          height={60}
          width={130}
         
          className="ml-20"
          />
       </button>
      </div>
      
      {/* Thanh tìm kiếm */}
      <div className="relative flex items-center w-[1000px] bg-white rounded-lg">
        <input
          type="text"
          placeholder="Nhập sản phẩm, thương hiệu, tên shop muốn tìm kiếm"
          className="border p-2 rounded-md w-full text-gray-700"
        />
        <button className="absolute right-2 bg-[#66B2C9] p-2 rounded-md cursor-pointer">
          <Search size={20} color="white" />
        </button>
      </div>
      
      {/* Icon chức năng */}
      <div className="flex items-center space-x-6">
        <div className="relative cursor-pointer">
          <ShoppingCart size={24} className="text-gray-700" />
          <span className="absolute -top-2 -right-2 bg-red-500 text-white text-xs rounded-full px-1">1</span>
        </div>
        <div className="relative cursor-pointer">
          <Bell size={24} className="text-gray-700" />
          <span className="absolute -top-2 -right-2 bg-red-500 text-white text-xs rounded-full px-1">1</span>
        </div>
        <div className="relative cursor-pointer">
          <MessageCircle size={24} className="text-gray-700" />
          <span className="absolute -top-2 -right-2 bg-red-500 text-white text-xs rounded-full px-1">1</span>
        </div>
        <div className="flex items-center space-x-2 cursor-pointer">
          <User size={24} className="text-gray-700" />
          <span className="text-gray-700">dongtran_2007</span>
        </div>
      </div>
    </header>
  );
}