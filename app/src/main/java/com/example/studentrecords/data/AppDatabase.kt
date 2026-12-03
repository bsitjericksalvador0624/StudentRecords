package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        private val sampleDataCallback = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                db.execSQL("INSERT INTO students (name, course, yearLevel) VALUES ('Juan Dela Cruz', 'BSIT', 1)")
                db.execSQL("INSERT INTO students (name, course, yearLevel) VALUES ('Maria Santos', 'BSCS', 2)")
                db.execSQL("INSERT INTO students (name, course, yearLevel) VALUES ('Jose Reyes', 'BSIT', 3)")
                db.execSQL("INSERT INTO students (name, course, yearLevel) VALUES ('Ana Garcia', 'BSEd', 4)")
                db.execSQL("INSERT INTO students (name, course, yearLevel) VALUES ('Pedro Lopez', 'BSBA', 5)")
            }
        }

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_records.db"
                )
                    .addCallback(sampleDataCallback)
                    .build()
                    .also { INSTANCE = it }
            }
    }
}