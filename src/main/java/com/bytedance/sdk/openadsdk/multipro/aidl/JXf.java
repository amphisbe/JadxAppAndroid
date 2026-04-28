package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements Cursor {
    int JXf = 0;
    Map<String, List<String>> ZAy;
    String[] ed;

    public JXf(Map<String, List<String>> map) {
        if (map == null || map.keySet() == null) {
            this.ZAy = new HashMap();
            return;
        }
        this.ZAy = map;
        try {
            this.ed = (String[]) map.keySet().toArray(new String[map.keySet().size()]);
        } catch (Exception unused) {
        }
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i7, CharArrayBuffer charArrayBuffer) {
    }

    @Override // android.database.Cursor
    public void deactivate() {
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i7) {
        return new byte[0];
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        String[] strArr = this.ed;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        String[] strArr = this.ed;
        if (strArr == null || strArr.length == 0) {
            return -1;
        }
        int i7 = 0;
        while (true) {
            String[] strArr2 = this.ed;
            if (i7 >= strArr2.length) {
                return 0;
            }
            if (str.equals(strArr2[i7])) {
                return i7;
            }
            i7++;
        }
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        return 0;
    }

    @Override // android.database.Cursor
    public String getColumnName(int i7) {
        if (i7 < 0) {
            return "";
        }
        String[] strArr = this.ed;
        return i7 < strArr.length ? strArr[i7] : "";
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.ed;
    }

    @Override // android.database.Cursor
    public int getCount() {
        try {
            String[] strArr = this.ed;
            if (strArr != null && strArr.length != 0) {
                return this.ZAy.get(strArr[0]).size();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.database.Cursor
    public double getDouble(int i7) {
        try {
            return Double.parseDouble(getString(i7));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return null;
    }

    @Override // android.database.Cursor
    public float getFloat(int i7) {
        try {
            return Float.parseFloat(getString(i7));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    @Override // android.database.Cursor
    public int getInt(int i7) {
        try {
            return Integer.parseInt(getString(i7));
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.database.Cursor
    public long getLong(int i7) {
        try {
            return Long.parseLong(getString(i7));
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.JXf;
    }

    @Override // android.database.Cursor
    public short getShort(int i7) {
        try {
            return Short.parseShort(getString(i7));
        } catch (Exception unused) {
            return (short) 0;
        }
    }

    @Override // android.database.Cursor
    public String getString(int i7) {
        return (i7 < 0 || i7 >= getColumnCount()) ? "" : this.ZAy.get(this.ed[i7]).get(getPosition());
    }

    @Override // android.database.Cursor
    public int getType(int i7) {
        return 0;
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.JXf == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.JXf == getCount() - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i7) {
        return getString(i7) == null;
    }

    @Override // android.database.Cursor
    public boolean move(int i7) {
        if (this.JXf + i7 >= getCount()) {
            return false;
        }
        this.JXf += i7;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        if (getCount() <= 0) {
            return false;
        }
        this.JXf = 0;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        if (getCount() <= 0) {
            return false;
        }
        this.JXf = this.ZAy.get(this.ed[0]).size() - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        if (this.JXf + 1 >= getCount()) {
            return false;
        }
        this.JXf++;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i7) {
        if (i7 >= getCount()) {
            return false;
        }
        this.JXf = i7;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i7 = this.JXf;
        if (i7 - 1 < 0) {
            return false;
        }
        this.JXf = i7 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // android.database.Cursor
    public boolean requery() {
        return false;
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        return null;
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle bundle) {
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }
}
