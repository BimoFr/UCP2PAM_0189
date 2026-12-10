const { body } = require('express-validator');

exports.createHewan = [
  body('nama').trim().notEmpty().withMessage('Nama hewan wajib diisi'),
  body('jenis').trim().notEmpty().withMessage('Jenis hewan wajib diisi'),
  body('harga').isNumeric().withMessage('Harga harus berupa angka').custom(val => val >= 0).withMessage('Harga tidak boleh negatif'),
  body('tanggal_lahir').optional({ values: 'null' }).isDate().withMessage('Format tanggal salah (YYYY-MM-DD)'),
];