'use client'

import { useState } from "react";
import Image from "next/image";
import { Checkbox } from "@/src/components/ui/checkbox";
import { Trash2 } from "lucide-react";
import { Button } from "@/src/components/ui/button";

type CartItem = {
  id: number;
  shop: string;
  name: string;
  price: number;
  originalPrice: number;
  image: string;
  quantity: number;
};

const initialCart: CartItem[] = [
  { id: 1, shop: "Hanashop", name: "Kệ sách xương cá", price: 367000, originalPrice: 400000, image: "/images/banner1.png", quantity: 1 },
  { id: 2, shop: "Hanashop", name: "Đầm nữ thắt eo dáng chữ A", price: 367000, originalPrice: 400000, image: "/images/banner2.png", quantity: 1 },
  { id: 3, shop: "Hshop", name: "Đầm nữ thắt eo dáng chữ A", price: 367000, originalPrice: 400000, image: "/images/banner3.png", quantity: 1 },
  { id: 4, shop: "Sbook", name: "Đầm nữ thắt eo dáng chữ A", price: 367000, originalPrice: 400000, image: "/images/banner1.png", quantity: 1 },
];

export default function Cart() {
  const [cart, setCart] = useState(initialCart);
  const [selectedItems, setSelectedItems] = useState<number[]>([]);

  const toggleSelect = (id: number) => {
    setSelectedItems((prev) =>
      prev.includes(id) ? prev.filter((item) => item !== id) : [...prev, id]
    );
  };

  const removeItem = (id: number) => {
    setCart(cart.filter((item) => item.id !== id));
    setSelectedItems(selectedItems.filter((item) => item !== id));
  };

  const totalAmount = selectedItems.reduce((acc, id) => {
    const item = cart.find((i) => i.id === id);
    return acc + (item ? item.price * item.quantity : 0);
  }, 0);

  return (
    <div className="max-w-6xl mx-auto p-6 h-[830px]">
      
     <div className="grid grid-cols-2 w-[300px] justify-center mb-5">
     <button className="cursor-pointer">
       <Image
          src="/images/logoShopee.png"
          alt="LogoShopee"
          height={60}
          width={130}
         
          className="mr-10"
          />
       </button>
       <h2 className="text-2xl font-bold c"> Giỏ hàng</h2>
     </div>
      <div className="border-b pb-2 mb-4">
        <Checkbox
          checked={selectedItems.length === cart.length}
          onCheckedChange={() =>
            setSelectedItems(selectedItems.length === cart.length ? [] : cart.map((i) => i.id))
          }
        />
        <span className="ml-2">Chọn tất cả ({cart.length})</span>
      </div>

      {cart.reduce((acc: any[], item) => {
        const shopIndex = acc.findIndex((group) => group.shop === item.shop);
        if (shopIndex > -1) {
          acc[shopIndex].items.push(item);
        } else {
          acc.push({ shop: item.shop, items: [item] });
        }
        return acc;
      }, []).map((group) => (
        <div key={group.shop} className="border rounded-lg p-4 mb-4 shadow-sm bg-[#F0F0F0] ">
          <h3 className="text-lg font-semibold">{group.shop}</h3>
          {group.items.map((item: CartItem) => (
            <div key={item.id} className="flex items-center justify-between border-t py-3">
              <div className="flex items-center gap-4">
                <Checkbox
                  checked={selectedItems.includes(item.id)}
                  onCheckedChange={() => toggleSelect(item.id)}
                />
                <Image src={item.image} alt={item.name} width={50} height={50} className="rounded" />
                <div>
                  <p className="font-medium">{item.name}</p>
                  <p className="text-sm text-gray-500 line-through">{item.originalPrice.toLocaleString()} đ</p>
                  <p className="text-red-500 font-semibold">{item.price.toLocaleString()} đ</p>
                </div>
              </div>

              <div className="flex items-center gap-2">
                <Button variant="outline" size="sm">-</Button>
                <span>{item.quantity}</span>
                <Button variant="outline" size="sm">+</Button>
                <Trash2 className="text-red-500 cursor-pointer" onClick={() => removeItem(item.id)} />
              </div>
            </div>
          ))}
        </div>
      ))}

      <div className="text-right mt-6">
        <p className="text-lg font-medium">Tổng tiền: <span className="font-bold">{totalAmount.toLocaleString()} đ</span></p>
        <Button className="mt-3 bg-[#D75130] hover:bg-orange-600 text-white w-[100px]">Mua hàng</Button>
      </div>
    </div>
  );
}
