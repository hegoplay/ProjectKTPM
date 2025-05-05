const express = require('express');
const app = express();
const customerRoutes = require('./routers/customer');

app.use(express.json());  // Middleware để xử lý dữ liệu JSON

// Sử dụng các route cho customer
app.use('/api/users/customer', customerRoutes);

// Chạy server tại cổng 3000
app.listen(3000, () => {
  console.log('Server is running on http://localhost:3000');
});
