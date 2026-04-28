package com.bytedance.bdtracker;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.bdtracker.l0;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class x3 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f18064a;

    public x3(e0 e0Var, String str, SQLiteDatabase.CursorFactory cursorFactory, int i7) {
        super(e0Var.b(), str, cursorFactory, i7);
        this.f18064a = e0Var;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.beginTransaction();
            Iterator<t3> it = t3.j().values().iterator();
            while (it.hasNext()) {
                String strA = it.next().a();
                if (strA != null) {
                    sQLiteDatabase.execSQL(strA);
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i7, int i9) {
        onUpgrade(sQLiteDatabase, i7, i9);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i9) {
        this.f18064a.f17524d.f17455D.debug(5, "Database upgrade from:{} to:{}", Integer.valueOf(i7), Integer.valueOf(i9));
        try {
            sQLiteDatabase.beginTransaction();
            Iterator<t3> it = t3.j().values().iterator();
            while (it.hasNext()) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next().f());
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
            } catch (Throwable th) {
            }
        }
        l0.b.a(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }
}
