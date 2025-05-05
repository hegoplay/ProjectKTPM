const express = require('express');
const router = express.Router();
const customerController = require('../controllers/customerController');

// Lấy danh sách customer
router.get('/', customerController.getAllCustomers);

// Lấy thông tin customer theo id
router.get('/:id', customerController.getCustomerById);

// Thêm mới customer
router.post('/', customerController.addCustomer);

// Cập nhật thông tin customer
router.put('/:id', customerController.updateCustomer);

// Xóa customer
router.delete('/:id', customerController.deleteCustomer);

module.exports = router;
