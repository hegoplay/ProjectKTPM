
'use client';

import { useEffect, useState } from 'react';
import { Card, CardContent } from '../components/ui/card';
import { Carousel, CarouselContent, CarouselItem } from '../components/ui/carousel';
import { Button } from '../components/ui/button';
import Header from '../components/ui/HeaderLogin';
import Image from "next/image";
import Footer from '../components/ui/Footer';
import { FaStar } from "react-icons/fa";
import { FaRegStarHalfStroke } from "react-icons/fa6";


export default function HomePage() {

  type Category = {
    id: number;
    name: string;
    image: string;
  };

  type Review = {
    user: string;
    comment: string;
    rating: number;
  };

  type Product = {
    id: number;
    name: string;
    price: number;
    stock: number;
    description: string;
    category: string;
    images: string[];
    rating: number;
    reviews: Review[];
  };

  const [categories, setCategories] = useState<Category[]>([]);
  const [products, setProducts] = useState<Product[]>([]);


  useEffect(() => {
    async function fetchData() {
      try {
        const [categoryRes, productRes] = await Promise.allSettled([
          fetch('https://ea1d9731-43a0-4569-95fd-50267c79d3cc.mock.pstmn.io/api/categories'),
          fetch('https://ea1d9731-43a0-4569-95fd-50267c79d3cc.mock.pstmn.io/api/products'),
        ]);

        if (categoryRes.status === 'fulfilled') {
          const categoryData: Category[] = await categoryRes.value.json();
          setCategories(categoryData || []);
        }

        if (productRes.status === 'fulfilled') {
          const productData: Product[] = await productRes.value.json();
          setProducts(productData || []);
        }
      } catch (error) {
        console.error('Lỗi khi tải dữ liệu:', error);
      }
    }

    fetchData();
  }, []);


  return (
    <div>
      <Header />
      <main className="container mx-auto px-4">
        {/* Banner */}
        <section className="grid grid-cols-[70%_30%] w-full mx-auto mt-6">
          <Image
            src="/images/banner1.png"
            alt="Super Sale"
            width={1200}
            height={300}
            className="rounded-lg"
          />

          <div className="flex flex-col">
            <Image
              src="/images/banner2.png"
              alt="Super Sale"
              width={1200}
              height={300}
              className="rounded-lg"
            />
            <Image
              src="/images/banner3.png"
              alt="Super Sale"
              width={1200}
              height={300}
              className="rounded-lg"
            />

          </div>

        </section>

        {/* Danh mục */}
        <section className="w-full mx-auto mt-10">
          <h2 className="text-xl font-bold mb-4">Danh mục</h2>
          <div className="grid grid-cols-2 sm:grid-cols-4 md:grid-cols-6 gap-6 mb-6">
            {categories.length > 0 ? (
              categories.map((category) => (
                <Card key={category.id} className="p-4 text-center transition hover:shadow-lg bg-white">
                  <CardContent>
                    <img
                      src={category.image}
                      alt={category.name}
                      className="w-20 h-20 mx-auto rounded-full object-cover"
                      onError={(e) => (e.currentTarget.src = '/fallback-category.png')}
                    />
                    <p className="mt-2 font-semibold line-clamp-2">{category.name}</p>
                  </CardContent>
                </Card>
              ))
            ) : (
              <p className="text-center col-span-5">Không có danh mục nào.</p>
            )}
          </div>
        </section>

        {/* Danh sách sản phẩm */}
        <section className="w-full mx-auto mt-10">
  <h2 className="text-xl font-bold mb-4">Được Mua Nhiều Nhất</h2>
  <div className="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-6  gap-4">
    {products.length > 0 ? (
      products.map((product) => (
        <Card key={product.id} className="relative hover:shadow-lg transition">
          <CardContent>
            {/* Ô hiển thị phần trăm giảm giá */}
            <div className="absolute top-2 right-2 bg-yellow-400 text-orange-600 text-[14px] font-bold px-2 py-1 rounded">
              -15%
            </div>

            <img
              src={product.images[1]}
              alt={product.name}
              className="w-full h-50 object-cover rounded-lg"
              onError={(e) => (e.currentTarget.src = '/fallback-product.png')}
            />
            <p className="mt-2 font-semibold h-12 overflow-hidden">{product.name}</p>
            
            {/* Hiển thị rating */}
            <div className="flex items-center gap-1 text-yellow-500">
              {[...Array(Math.floor(product.rating))].map((_, index) => (
                <FaStar key={index} />
              ))}
              {product.rating % 1 !== 0 && <FaRegStarHalfStroke />}
              <span className="text-black text-sm">({product.rating})</span>
            </div>

            {/* Giá tiền và số lượng đã bán */}
            <div className="flex justify-between items-center mt-2">
              <p className="text-red-500 font-bold">{product.price.toLocaleString()}đ</p>
              <p className="text-[13px] text-gray-500">Đã bán 11k</p>
            </div>
          </CardContent>
        </Card>
      ))
    ) : (
      <p className="text-center col-span-5">Không có sản phẩm nào.</p>
    )}
  </div>
</section>

        
      </main>
      <Footer />
    </div>
  );
}
