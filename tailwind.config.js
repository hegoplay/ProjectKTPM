module.exports = {
    content: [
      "./src/**/*.{html,js,ts,jsx,tsx}", // Đường dẫn đến các file chứa mã nguồn
    ],
    theme: {
      extend: {},
    },
    plugins: [
      require('@tailwindcss/line-clamp'), // Thêm plugin line-clamp nếu cần
    ],
  };