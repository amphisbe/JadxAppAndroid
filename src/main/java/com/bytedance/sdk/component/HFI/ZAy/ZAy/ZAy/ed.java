package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class ed {
    private C0074ed ZAy;
    private Context ed;

    public class ZAy extends AbstractCursor {
        private ZAy() {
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

    public ed(Context context) {
        try {
            this.ed = context.getApplicationContext();
            if (this.ZAy == null) {
                this.ZAy = new C0074ed();
            }
        } catch (Throwable unused) {
        }
    }

    public C0074ed ZAy() {
        return this.ZAy;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ed$ed, reason: collision with other inner class name */
    public class C0074ed {
        private volatile SQLiteDatabase ed = null;

        public C0074ed() {
        }

        private void ZAy() {
            try {
                if (this.ed != null && this.ed.isOpen()) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.ed == null || !this.ed.isOpen()) {
                            this.ed = CjQ.qQ().pc().ZAy(CjQ.qQ().HFI());
                            this.ed.setLockingEnabled(false);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                if (ed()) {
                    throw th;
                }
            }
        }

        private boolean ed() {
            SQLiteDatabase sQLiteDatabase = this.ed;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        public void ZAy(String str) throws SQLException {
            try {
                ZAy();
                this.ed.execSQL(str);
            } catch (Throwable th) {
                if (ed()) {
                    throw th;
                }
            }
        }

        public Cursor ZAy(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                ZAy();
                return this.ed.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                ZAy zAy = new ZAy();
                if (ed()) {
                    throw th;
                }
                return zAy;
            }
        }

        public int ZAy(String str, ContentValues contentValues, String str2, String[] strArr) throws Exception {
            try {
                ZAy();
                return this.ed.update(str, contentValues, str2, strArr);
            } catch (Exception e2) {
                if (ed()) {
                    throw e2;
                }
                return 0;
            }
        }

        public long ZAy(String str, String str2, ContentValues contentValues) throws Exception {
            try {
                ZAy();
                return this.ed.insert(str, str2, contentValues);
            } catch (Exception e2) {
                if (ed()) {
                    throw e2;
                }
                return -1L;
            }
        }

        public synchronized void ZAy(String str, String str2, List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
            JSONObject jSONObjectQQ;
            try {
                try {
                    ZAy();
                    this.ed.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    for (int i7 = 0; i7 < list.size(); i7++) {
                        com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy = list.get(i7);
                        if (zAy != null && (jSONObjectQQ = zAy.qQ()) != null) {
                            contentValues.put("id", zAy.JXf());
                            String strEd = CjQ.qQ().NJ().ed(jSONObjectQQ.toString());
                            if (!TextUtils.isEmpty(strEd)) {
                                contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, strEd);
                                contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                contentValues.put("retry", (Integer) 0);
                                contentValues.put("encrypt", (Integer) 1);
                                if (com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.pc() && zAy.cMH() > 0 && (zAy.pc() == 0 || zAy.pc() == 3)) {
                                    contentValues.put("channel", Integer.valueOf(zAy.cMH()));
                                }
                                this.ed.insert(str, str2, contentValues);
                            }
                            contentValues.clear();
                        }
                    }
                    this.ed.setTransactionSuccessful();
                    list.size();
                    if (this.ed != null) {
                        this.ed.endTransaction();
                    }
                } catch (Exception e2) {
                    list.size();
                    if (!ed()) {
                        if (this.ed != null) {
                            this.ed.endTransaction();
                        }
                    } else {
                        throw e2;
                    }
                }
            } catch (Throwable th) {
                if (this.ed != null) {
                    this.ed.endTransaction();
                }
                throw th;
            }
        }

        public int ZAy(String str, String str2, String[] strArr) throws Exception {
            try {
                ZAy();
                return this.ed.delete(str, str2, strArr);
            } catch (Exception e2) {
                if (ed()) {
                    throw e2;
                }
                return 0;
            }
        }
    }
}
