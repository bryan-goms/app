package com.example.petcare

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText

inline fun EditText.doAfterTextChanged(crossinline block: (String) -> Unit) {
    addTextChangedListener(object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        override fun afterTextChanged(s: Editable?) { block(s?.toString().orEmpty()) }
    })
}
