package com.rmspl.sqllitedb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class MydbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME="mydatabase";
    private static final int DATABASE_VERSION=2;

    private static final String TABLE_NAME="mydatabase";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_PHONE_NUMBER = "phone_number";


    public MydbHelper( Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {

        sqLiteDatabase.execSQL("CREATE TABLE " + TABLE_NAME + "(" +
                COL_ID + " integer primary key autoincrement, " +
                COL_NAME + " text, " +
                COL_PHONE_NUMBER + " text)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
        onCreate(sqLiteDatabase);

    }

    public void adddata(String name, String phone)
    {
        SQLiteDatabase db=this.getWritableDatabase();

        ContentValues values=new ContentValues();
        values.put(COL_NAME,name);
        values.put(COL_PHONE_NUMBER,phone);

        db.insert(TABLE_NAME,null,values);
        db.close();

    }


    public ArrayList<Modeldb> getdata()
    {
        SQLiteDatabase db=this.getReadableDatabase();

        Cursor cursor= db.rawQuery("SELECT * FROM "+TABLE_NAME,null);

        ArrayList<Modeldb> arrmodel=new ArrayList<>();

        while (cursor.moveToNext()){
            Modeldb model=new Modeldb();
            model.id=cursor.getInt(0);
            model.name=cursor.getString(1);
            model.phone_number=cursor.getString(2);

            arrmodel.add(model);

        }

        return arrmodel;

    }


    //data update method
    public void updatedata(Modeldb Modeldb)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues values=new ContentValues();
        values.put(COL_PHONE_NUMBER,Modeldb.phone_number);
        db.update(TABLE_NAME,values,COL_ID+" = ?",new String[]{String.valueOf(Modeldb.id)});
    }


    //data delete methodd
    public void deletedata(int id)
    {
        SQLiteDatabase db=this.getWritableDatabase();

        db.delete(TABLE_NAME,COL_ID+" = ?",new String[]{String.valueOf(id)});
    }

}
