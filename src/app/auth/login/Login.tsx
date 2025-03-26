import Image from "next/image";
import React from "react";
import { LuEyeClosed } from "react-icons/lu";

export default function Login(){
  return (
    <div className="flex items-center justify-center w-full mt-30 mb-30">
      <div className="grid grid-cols-2 rounded-lg overflow-hidden justify-center h-130">
        {/* Logo Shopee */}
        <div className="flex items-center justify-center p-10 w-200 ">
          <Image
          src="/images/logoShopee.png"
          alt="LogoShopee"
          width={400}
          height={300}
          />
        </div>

        {/* Form đăng nhập */}
        <div className="bg-[#D56242] rounded-lg p-10 text-white flex flex-col w-150">
          <h2 className="text-3xl font-bold text-center mb-10 mt-10">ĐĂNG NHẬP</h2>

          <input
            type="text"
            placeholder="Email/Số điện thoại/Tên đăng nhập"
            className="w-full p-3 mb-6 rounded border border-gray-300 text-black focus:outline-none"
          />
          <div className="relative">
            <input
              type="password"
              placeholder="Mật khẩu"
              className="w-full p-3 mb-6 rounded border border-gray-300 text-black focus:outline-none"
            />
            <span className="absolute right-4 top-4 cursor-pointer">
                <LuEyeClosed/>
            </span>
          </div>

          <button className="bg-[#72B3BC] w-full py-3 rounded text-white font-semibold cursor-pointer hover:bg-[#68b5de]">
            Đăng nhập
          </button>

          <a href="#" className="text-sm text-center mt-4">
            Quên mật khẩu?
          </a>

          <div className="text-center mt-6">
            <span>Bạn mới biết đến Shopee?</span>
            <a href="#" className="ml-2 text-white font-semibold border px-3 py-1 rounded bg-black-200 text-[#D56242]">
              Đăng ký
            </a>
          </div>
        </div>
      </div>
    </div>
  );
};


