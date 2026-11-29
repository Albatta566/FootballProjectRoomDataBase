package com.example.mydatabaseroom;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import androidx.room.TypeConverter;

import java.io.ByteArrayOutputStream;

public class Convertor {

    @TypeConverter

    public static byte[] getBitmaptoArray(Bitmap bitmap){
        ByteArrayOutputStream outputStream=new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG,0,outputStream);

        return outputStream.toByteArray();
    }
    @TypeConverter

    public static Bitmap getByteArrayAsBitmap(byte [] bytes){

        return BitmapFactory.decodeByteArray(bytes,0,bytes.length);
    }
}