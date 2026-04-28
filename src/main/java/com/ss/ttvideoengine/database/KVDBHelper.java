package com.ss.ttvideoengine.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes4.dex */
public class KVDBHelper extends SQLiteOpenHelper {
    private static final String TAG = "KVDBHelper";
    private static Integer Version = 1;

    public KVDBHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i7) {
        super(context, str, cursorFactory, i7);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i9) {
    }

    public KVDBHelper(Context context, String str, int i7) {
        this(context, str, null, i7);
    }

    public KVDBHelper(Context context, String str) {
        this(context, str, Version.intValue());
    }
}
