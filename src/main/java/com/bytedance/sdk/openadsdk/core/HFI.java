package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private static final Object JXf = new Object();
    private JXf ZAy;
    private Context ed;

    public class ed extends AbstractCursor {
        private ed() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i7) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i7) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i7) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i7) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i7) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i7) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i7) {
            return true;
        }
    }

    public HFI(Context context) {
        try {
            this.ed = context == null ? uLe.ZAy() : context.getApplicationContext();
            if (this.ZAy == null) {
                this.ZAy = new JXf();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context JXf() {
        Context context = this.ed;
        return context == null ? uLe.ZAy() : context;
    }

    public class JXf {
        private SQLiteDatabase ed = null;

        public JXf() {
        }

        private synchronized boolean HFI() {
            SQLiteDatabase sQLiteDatabase = this.ed;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized void ys() {
            try {
                synchronized (HFI.JXf) {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.ed;
                        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                            HFI hfi = HFI.this;
                            SQLiteDatabase writableDatabase = hfi.new ZAy(hfi.JXf()).getWritableDatabase();
                            this.ed = writableDatabase;
                            writableDatabase.setLockingEnabled(false);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("DBHelper", th.getMessage());
                if (HFI()) {
                    throw th;
                }
            }
        }

        public synchronized void JXf() {
            ys();
            SQLiteDatabase sQLiteDatabase = this.ed;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.setTransactionSuccessful();
        }

        public SQLiteDatabase ZAy() {
            ys();
            return this.ed;
        }

        public synchronized void ed() {
            ys();
            SQLiteDatabase sQLiteDatabase = this.ed;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.beginTransaction();
        }

        public synchronized void pc() {
            ys();
            SQLiteDatabase sQLiteDatabase = this.ed;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }

        public synchronized void ZAy(String str) throws SQLException {
            try {
                ys();
                this.ed.execSQL(str);
            } catch (Throwable th) {
                if (HFI()) {
                    throw th;
                }
            }
        }

        public synchronized Cursor ZAy(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursorQuery;
            try {
                ys();
                cursorQuery = this.ed.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("DBHelper", th.getMessage());
                ed edVar = new ed();
                if (HFI()) {
                    throw th;
                }
                cursorQuery = edVar;
            }
            return cursorQuery;
        }

        public synchronized int ZAy(String str, ContentValues contentValues, String str2, String[] strArr) {
            int iUpdate;
            try {
                ys();
                iUpdate = this.ed.update(str, contentValues, str2, strArr);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.JXf("DBHelper", e2.getMessage());
                if (HFI()) {
                    throw e2;
                }
                iUpdate = 0;
            }
            return iUpdate;
        }

        public synchronized long ZAy(String str, String str2, ContentValues contentValues) {
            long jReplace;
            try {
                ys();
                jReplace = this.ed.replace(str, str2, contentValues);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.JXf("DBHelper", e2.getMessage());
                if (HFI()) {
                    throw e2;
                }
                jReplace = -1;
            }
            return jReplace;
        }

        public synchronized int ZAy(String str, String str2, String[] strArr) {
            int iDelete;
            try {
                ys();
                iDelete = this.ed.delete(str, str2, strArr);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.JXf("DBHelper", e2.getMessage());
                if (HFI()) {
                    throw e2;
                }
                iDelete = 0;
            }
            return iDelete;
        }
    }

    public JXf ZAy() {
        return this.ZAy;
    }

    public class ZAy extends SQLiteOpenHelper {
        final Context ZAy;

        public ZAy(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 11);
            this.ZAy = context;
        }

        private void JXf(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayListPc = pc(sQLiteDatabase);
            if (arrayListPc == null || arrayListPc.size() <= 0) {
                return;
            }
            Iterator<String> it = arrayListPc.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next() + " ;");
            }
        }

        private void ZAy(SQLiteDatabase sQLiteDatabase, Context context) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.pc.ZAy());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.cMH.JXf());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.GEA.ZAy());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.bzE.ZAy());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.ycf.ed.ZAy());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.uLe.JXf());
            sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.ZAy.ed.ed.JXf());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.cMH.ZAy.JXf.JXf());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.NJ.ZAy());
        }

        private void ed(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.cMH.ZAy.JXf.pc());
        }

        private ArrayList<String> pc(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayList = new ArrayList<>();
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(0);
                        if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                            arrayList.add(string);
                        }
                    }
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return arrayList;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                ZAy(sQLiteDatabase, this.ZAy);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("DBHelper", th.getMessage());
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i7, int i9) {
            if (i7 > i9) {
                try {
                    JXf(sQLiteDatabase);
                    ZAy(sQLiteDatabase, HFI.this.ed);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0012 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        @Override // android.database.sqlite.SQLiteOpenHelper
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            /*
                r0 = this;
                if (r2 <= r3) goto L5
                r0.JXf(r1)     // Catch: java.lang.Throwable -> L43
            L5:
                com.bytedance.sdk.openadsdk.core.HFI r3 = com.bytedance.sdk.openadsdk.core.HFI.this     // Catch: java.lang.Throwable -> L43
                android.content.Context r3 = com.bytedance.sdk.openadsdk.core.HFI.ed(r3)     // Catch: java.lang.Throwable -> L43
                r0.ZAy(r1, r3)     // Catch: java.lang.Throwable -> L43
                switch(r2) {
                    case 1: goto L40;
                    case 2: goto L37;
                    case 3: goto L2c;
                    case 4: goto L21;
                    case 5: goto L16;
                    case 6: goto L12;
                    default: goto L11;
                }     // Catch: java.lang.Throwable -> L43
            L11:
                goto L43
            L12:
                r0.ZAy(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L16:
                java.lang.String r3 = com.bytedance.sdk.openadsdk.pc.bzE.ZAy()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.ZAy(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L21:
                java.lang.String r3 = com.bytedance.sdk.component.adexpress.ZAy.ed.ed.JXf()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.ZAy(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L2c:
                java.lang.String r3 = com.bytedance.sdk.openadsdk.pc.GEA.ZAy()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.ZAy(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L37:
                java.lang.String r3 = "DROP TABLE IF EXISTS 'ad_video_info';"
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.ZAy(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L40:
                r0.ZAy(r1)     // Catch: java.lang.Throwable -> L43
            L43:
                r3 = 11
                if (r2 >= r3) goto L58
                r0.ed(r1)     // Catch: java.lang.Throwable -> L4e
                com.bytedance.sdk.openadsdk.ycf.ed.ZAy(r1)     // Catch: java.lang.Throwable -> L4e
                goto L58
            L4e:
                r1 = move-exception
                java.lang.String r2 = "DBHelper"
                java.lang.String r1 = r1.getMessage()
                com.bytedance.sdk.component.utils.VN.JXf(r2, r1)
            L58:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.HFI.ZAy.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
        }

        private void ZAy(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.pc.ed());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.cMH.pc());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.GEA.ed());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pc.bzE.ed());
        }
    }
}
