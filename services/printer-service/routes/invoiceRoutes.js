const express = require('express');
const router = express.Router();
const invoiceController = require('../controllers/invoiceController');

router.post('/generate', invoiceController.generateInvoicePdf);

module.exports = router;