package com.example.librarymanager

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var listView: ListView
    lateinit var btnAdd: Button
    lateinit var edtStaff: EditText
    lateinit var btnChange: Button

    val books = ArrayList<String>()
    var count = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ÁNH XẠ VIEW
        edtStaff = findViewById(R.id.edtStaff)
        btnChange = findViewById(R.id.btnChange)
        listView = findViewById(R.id.listBooks)
        btnAdd = findViewById(R.id.btnAdd)

        // DỮ LIỆU MẪU
        books.add("Sách 01")
        books.add("Sách 02")

        // ADAPTER LISTVIEW
        listView.adapter = object : BaseAdapter() {

            override fun getCount() = books.size
            override fun getItem(position: Int) = books[position]
            override fun getItemId(position: Int) = position.toLong()

            override fun getView(
                position: Int,
                convertView: View?,
                parent: ViewGroup?
            ): View {
                val view = LayoutInflater.from(this@MainActivity)
                    .inflate(R.layout.item_book, parent, false)

                val cb = view.findViewById<CheckBox>(R.id.cbBook)
                val txt = view.findViewById<TextView>(R.id.txtBook)

                txt.text = books[position]

                return view
            }
        }

        // NÚT ĐỔI NHÂN VIÊN
        btnChange.setOnClickListener {
            Toast.makeText(
                this,
                "Nhân viên: ${edtStaff.text}",
                Toast.LENGTH_SHORT
            ).show()
        }

        // NÚT THÊM SÁCH
        btnAdd.setOnClickListener {
            count++
            books.add("Sách ${String.format("%02d", count)}")
            (listView.adapter as BaseAdapter).notifyDataSetChanged()
        }
    }
}
