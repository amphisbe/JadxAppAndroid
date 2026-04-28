package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class pc extends SQLiteOpenHelper {
    final Context ZAy;

    public pc(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.ZAy = context;
    }

    private ArrayList<String> JXf(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private void ZAy(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy.ed(CjQ.qQ().pc().ed()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.pc.JXf(CjQ.qQ().pc().ZAy()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.qQ.JXf(CjQ.qQ().pc().pc()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.HFI.ZAy(CjQ.qQ().pc().ys()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.HFI.ZAy.HFI.HFI.ed());
    }

    private void ed(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListJXf = JXf(sQLiteDatabase);
        if (arrayListJXf == null || arrayListJXf.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListJXf.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next() + " ;");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            ZAy(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i9) {
        try {
            if (i7 <= i9) {
                ZAy(sQLiteDatabase);
            } else {
                ed(sQLiteDatabase);
                ZAy(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }
}
