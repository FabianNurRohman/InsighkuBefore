package com.dicoding.myinsight.data

import java.io.Serializable
import java.util.Date

data class Transaction(
    var id: Int,
    var value: Float,
    var title: String,
    var isExpense: Boolean,
    var date: Date,
    var desc: String,
    var category: Int
): Serializable