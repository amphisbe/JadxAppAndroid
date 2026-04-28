package com.bytedance.sdk.openadsdk.uLe.ZAy;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.bytedance.sdk.component.utils.VN;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy extends SQLiteOpenHelper {
    private static volatile ZAy ed;
    final Context ZAy;

    private ZAy(Context context) {
        super(context, "pag_monitor.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.ZAy = context;
    }

    private static ZAy JXf() {
        if (ed == null) {
            synchronized (ZAy.class) {
                try {
                    if (ed == null) {
                        ed = new ZAy(com.bytedance.sdk.openadsdk.uLe.ZAy.ZAy());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    public static SQLiteDatabase ZAy() {
        try {
            ZAy zAyJXf = JXf();
            if (zAyJXf == null) {
                return null;
            }
            SQLiteDatabase writableDatabase = zAyJXf.getWritableDatabase();
            if (writableDatabase.isOpen()) {
                return writableDatabase;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    public static SQLiteDatabase ed() {
        try {
            ZAy zAyJXf = JXf();
            if (zAyJXf == null) {
                return null;
            }
            SQLiteDatabase readableDatabase = zAyJXf.getReadableDatabase();
            if (readableDatabase.isOpen()) {
                return readableDatabase;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )");
        } catch (Throwable th) {
            Log.e("MonitorSQLiteOpenHelper", th.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i7, int i9) {
        try {
            if (i7 <= i9) {
                onCreate(sQLiteDatabase);
            } else {
                ZAy(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i9) {
    }

    private void ZAy(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListEd = ed(sQLiteDatabase);
        if (arrayListEd == null || arrayListEd.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListEd.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next() + " ;");
        }
    }

    private ArrayList<String> ed(SQLiteDatabase sQLiteDatabase) {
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
        } catch (Exception e2) {
            VN.JXf("MonitorSQLiteOpenHelper", e2.getMessage());
        }
        return arrayList;
    }
}
