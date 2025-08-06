package com.example.dama


import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper



class UserDatabaseHelper (context: Context) : SQLiteOpenHelper(context,DATABASE_NAME, null,DATABASE_VERSION) {

    companion object {

        private const val DATABASE_NAME = "user_db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_USER = "user"
        private const val COLUM_ID = "id"
        private const val COLUM_USERNAME = "username"
        private const val COLUM_PASSWORD = "password"

    }

    override fun onCreate(db: SQLiteDatabase) {
        val createUserTable = """
        CREATE TABLE  $TABLE_USER (
                $COLUM_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUM_USERNAME TEXT NOT NULL,
                $COLUM_PASSWORD TEXT NOT NULL
        
          )  
                """.trimIndent()
        db.execSQL(createUserTable)

        //sample data

        val sampleinsert = """
            INSERT INTO $TABLE_USER ($COLUM_USERNAME,$COLUM_PASSWORD)
            VALUES ('admin','12345') , ('user','password')
            """
        db.execSQL(sampleinsert)


    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
       db.execSQL("DROP TABLE IF EXISTS $TABLE_USER" )
        onCreate(db)

    }
    fun checkUser(username: String, password: String): Boolean{
        val  db = this.readableDatabase
        val query = "SELECT * FROM $TABLE_USER WHERE $COLUM_USERNAME = ? AND $COLUM_PASSWORD = ?"
        val cursor = db.rawQuery(query, arrayOf(username, password))
        val exists = cursor.count>0
        cursor.close()
        db.close()
        return exists

    }
}
