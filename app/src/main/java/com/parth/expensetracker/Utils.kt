package com.parth.expensetracker

import android.net.ParseException
import com.parth.expensetracker.R.drawable.salary
import com.parth.expensetracker.data.model.ExpenseEntity
import java.util.Locale
import java.text.SimpleDateFormat
import java.util.Date


object Utils {
//    fun formatDateToHumanReadableForm(dateInMillis: Long) : String{
//        val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
//        return dateFormatter.format(dateInMillis)
//    }
//
//    fun formatToDecimalValue(d: Double) : String {
//        return String.format("%.2f", d)
//    }
//
//    fun getMillisFromDate(date: String): Long {
//        return getMilliFromDate(date)
//    }
//
//    fun getMilliFromDate(dateFormat: String?): Long {
//        var date = Date()
//        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
//        try {
//            date = formatter.parse(dateFormat)
//        } catch (e: ParseException) {
//            e.printStackTrace()
//        }
//        println("Today is $date")
//        return date.time
//    }

    fun formatDateToHumanReadableForm(dateInMillis: Long): String {
        val dateFormatter = SimpleDateFormat("dd/MM/YYYY", Locale.getDefault())
        return dateFormatter.format(dateInMillis)
    }

    fun formatDateForChart(dateInMillis: Long): String {
        val dateFormatter = SimpleDateFormat("dd-MMM", Locale.getDefault())
        return dateFormatter.format(dateInMillis)
    }

    fun formatToDecimalValue(d: Double): String {
        return String.format("%.2f", d)
    }

    fun getMillisFromDate(date: String): Long {
        return getMilliFromDate(date)
    }

    fun getMilliFromDate(dateFormat: String?): Long {
        var date = Date()
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        try {
            date = formatter.parse(dateFormat)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        println("Today is $date")
        return date.time
    }

    fun getItemIcon(item: ExpenseEntity): Int{
        if(item.category == "Salary") return salary
        else if(item.category == "Food") return R.drawable.food
        else if(item.category == "Grocery") return R.drawable.grocery
        else if(item.category == "Transport") return R.drawable.transport
        else if(item.category == "Bills") return R.drawable.bills
        else if(item.category == "UPI") return R.drawable.upi
        else if(item.category == "Freelance") return R.drawable.freelance
        else if(item.category == "Education") return R.drawable.education
        else if(item.category == "E-Commerce") return R.drawable.ecommerce
        else if(item.category == "Shopping") return R.drawable.shopping
        else if(item.category == "Investments") return R.drawable.investments
        else if(item.category == "Entertainment") return R.drawable.entertainment
        else if(item.category == "Coffee") return R.drawable.coffee
        else return R.drawable.personal
    }
}