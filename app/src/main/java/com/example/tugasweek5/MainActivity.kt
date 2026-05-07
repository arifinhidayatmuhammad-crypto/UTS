package com.example.tugasweek5

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var layoutNama: TextInputLayout
    private lateinit var editNama: TextInputEditText
    private lateinit var layoutEmail: TextInputLayout
    private lateinit var editEmail: TextInputEditText
    private lateinit var layoutPass: TextInputLayout
    private lateinit var editPass: TextInputEditText
    private lateinit var layoutConfirm: TextInputLayout
    private lateinit var editConfirm: TextInputEditText
    private lateinit var radioGroupJK: RadioGroup
    private lateinit var cbMembaca: CheckBox
    private lateinit var cbOlahraga: CheckBox
    private lateinit var cbMusik: CheckBox
    private lateinit var spinnerPekerjaan: Spinner
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inisialisasiView()
        setupSpinner()
        setupRealTimeValidation()

        btnSubmit.setOnClickListener {
            if (cekSemuaValidasi()) {
                tampilkanDialogKonfirmasi()
            } else {
                Toast.makeText(this, "Mohon perbaiki data yang error / belum lengkap", Toast.LENGTH_SHORT).show()
            }
        }

        // FIX 5: Long press reset
        btnSubmit.setOnLongClickListener {
            Toast.makeText(this, "Aksi Long Press: Form di-reset!", Toast.LENGTH_LONG).show()
            resetForm()
            true
        }
    }

    private fun inisialisasiView() {
        layoutNama = findViewById(R.id.layoutNama)
        editNama = findViewById(R.id.editNama)
        layoutEmail = findViewById(R.id.layoutEmail)
        editEmail = findViewById(R.id.editEmail)
        layoutPass = findViewById(R.id.layoutPass)
        editPass = findViewById(R.id.editPass)
        layoutConfirm = findViewById(R.id.layoutConfirm)
        editConfirm = findViewById(R.id.editConfirm)
        radioGroupJK = findViewById(R.id.radioGroupJK)
        cbMembaca = findViewById(R.id.cbMembaca)
        cbOlahraga = findViewById(R.id.cbOlahraga)
        cbMusik = findViewById(R.id.cbMusik)
        spinnerPekerjaan = findViewById(R.id.spinnerPekerjaan)
        btnSubmit = findViewById(R.id.btnSubmit)
    }

    private fun setupSpinner() {
        val daftarPekerjaan = arrayOf("Pilih Pekerjaan...", "Mahasiswa", "Programmer", "Desainer", "Lainnya")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, daftarPekerjaan)
        spinnerPekerjaan.adapter = adapter
    }

    private fun setupRealTimeValidation() {
        editNama.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                if (s.toString().trim().isEmpty()) {
                    layoutNama.error = "Nama tidak boleh kosong"
                } else {
                    layoutNama.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        editEmail.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val email = s.toString().trim()
                if (email.isEmpty()) {
                    layoutEmail.error = "Email tidak boleh kosong"
                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    layoutEmail.error = "Format email tidak valid (contoh: user@mail.com)"
                } else {
                    layoutEmail.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // FIX 4: Validasi panjang password minimal 8 karakter
        editPass.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val pass = s.toString()
                if (pass.isEmpty()) {
                    layoutPass.error = "Password tidak boleh kosong"
                } else if (pass.length < 8) {
                    layoutPass.error = "Password minimal 8 karakter"
                } else {
                    layoutPass.error = null
                }
                // Re-validasi confirm password jika password berubah
                val confirm = editConfirm.text.toString()
                if (confirm.isNotEmpty() && confirm != pass) {
                    layoutConfirm.error = "Password tidak cocok!"
                } else if (confirm == pass) {
                    layoutConfirm.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        editConfirm.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val pass = editPass.text.toString()
                val confirm = s.toString()
                if (confirm != pass) {
                    layoutConfirm.error = "Password tidak cocok!"
                } else {
                    layoutConfirm.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun cekSemuaValidasi(): Boolean {
        var isValid = true

        if (editNama.text.toString().trim().isEmpty()) {
            layoutNama.error = "Nama tidak boleh kosong"
            isValid = false
        }
        if (editEmail.text.toString().trim().isEmpty() || layoutEmail.error != null) {
            isValid = false
        }
        // FIX 4: Cek minimal 8 karakter
        if (editPass.text.toString().isEmpty()) {
            layoutPass.error = "Password tidak boleh kosong"
            isValid = false
        } else if (editPass.text.toString().length < 8) {
            layoutPass.error = "Password minimal 8 karakter"
            isValid = false
        }
        if (editConfirm.text.toString() != editPass.text.toString() || editConfirm.text.toString().isEmpty()) {
            layoutConfirm.error = "Password tidak cocok!"
            isValid = false
        }
        if (radioGroupJK.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Pilih Jenis Kelamin", Toast.LENGTH_SHORT).show()
            isValid = false
        }
        if (!cbMembaca.isChecked && !cbOlahraga.isChecked && !cbMusik.isChecked) {
            Toast.makeText(this, "Pilih minimal 1 hobi", Toast.LENGTH_SHORT).show()
            isValid = false
        }
        if (spinnerPekerjaan.selectedItemPosition == 0) {
            Toast.makeText(this, "Silakan pilih pekerjaan", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        return isValid
    }

    private fun tampilkanDialogKonfirmasi() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Konfirmasi Pendaftaran")
        builder.setMessage("Apakah data yang Anda masukkan sudah benar?")

        builder.setPositiveButton("Ya, Submit") { dialog, _ ->
            dialog.dismiss()

            // Ambil hobi yang dicentang
            val hobiList = mutableListOf<String>()
            if (cbMembaca.isChecked) hobiList.add("Membaca")
            if (cbOlahraga.isChecked) hobiList.add("Olahraga")
            if (cbMusik.isChecked) hobiList.add("Musik")

            // Ambil jenis kelamin
            val rbJK = findViewById<RadioButton>(radioGroupJK.checkedRadioButtonId)

            // FIX 2: Kirim data ke HomeActivity via Intent
            val intent = Intent(this, HomeActivity::class.java).apply {
                putExtra("EXTRA_NAMA", editNama.text.toString())
                putExtra("EXTRA_EMAIL", editEmail.text.toString())
                putExtra("EXTRA_JK", rbJK.text.toString())
                putExtra("EXTRA_HOBI", hobiList.joinToString(", "))
                putExtra("EXTRA_PEKERJAAN", spinnerPekerjaan.selectedItem.toString())
            }
            startActivity(intent)
            finish()
        }

        builder.setNegativeButton("Batal") { dialog, _ ->
            dialog.dismiss()
        }
        builder.show()
    }

    private fun resetForm() {
        editNama.text?.clear()
        editEmail.text?.clear()
        editPass.text?.clear()
        editConfirm.text?.clear()
        radioGroupJK.clearCheck()
        cbMembaca.isChecked = false
        cbOlahraga.isChecked = false
        cbMusik.isChecked = false
        spinnerPekerjaan.setSelection(0)
        layoutNama.error = null
        layoutEmail.error = null
        layoutPass.error = null
        layoutConfirm.error = null
    }
}