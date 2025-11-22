package com.parth.expensetracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.parth.expensetracker.data.dao.ExpenseDao
import com.parth.expensetracker.data.model.ExpenseEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [ExpenseEntity::class], version = 2) // ✅ version updated to 2
abstract class ExpenseDataBase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao

    companion object {
        const val DATABASE_NAME = "expense_database"
        @Volatile
        private var INSTANCE: ExpenseDataBase? = null

        @JvmStatic
        fun getDatabase(context: Context): ExpenseDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ExpenseDataBase::class.java,
                    DATABASE_NAME
                )
                    .fallbackToDestructiveMigration(false) // ✅ handles schema changes
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            initBasicData()
                        }

                        private fun initBasicData() {
                            CoroutineScope(Dispatchers.IO).launch {
//                                val dao = getDatabase(context).expenseDao()
//                                dao.insertExpense(
//                                    ExpenseEntity(
//                                        1, "Salary", "Salary", "Income", 2911.11,
//                                        System.currentTimeMillis().toString()
//                                    )
//                                )
//                                dao.insertExpense(
//                                    ExpenseEntity(
//                                        2, "Paypal", "UPI", "Income", 400.00,
//                                        System.currentTimeMillis().toString()
//                                    )
//                                )
//                                dao.insertExpense(
//                                    ExpenseEntity(
//                                        3, "Netflix", "Entertainment", "Expense", 80.99,
//                                        System.currentTimeMillis().toString()
//                                    )
//                                )
//                                dao.insertExpense(
//                                    ExpenseEntity(
//                                        4, "Starbucks", "Coffee", "Expense", 35.00,
//                                        System.currentTimeMillis().toString()
//                                    )
//                                )
                            }
                        }
                    })
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
