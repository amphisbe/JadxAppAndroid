package com.mbridge.msdk.tracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f28795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f28797c = new Object();

    public c(b bVar, String str) {
        this.f28795a = bVar;
        this.f28796b = str;
    }

    private static boolean c(SQLiteDatabase sQLiteDatabase) {
        return sQLiteDatabase == null || !sQLiteDatabase.isOpen() || sQLiteDatabase.isReadOnly();
    }

    private static void d(SQLiteDatabase sQLiteDatabase) {
        if (y.b(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e2) {
            if (a.f28793a) {
                Log.e("TrackManager", "transactionSuccess: ", e2);
            }
        }
    }

    public long a(i iVar) {
        SQLiteDatabase writableDatabase;
        synchronized (this.f28797c) {
            long jInsert = -1;
            if (y.b(this.f28795a)) {
                return -1L;
            }
            try {
                writableDatabase = this.f28795a.getWritableDatabase();
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "insert getWritableDatabase: " + e2.getMessage());
                }
                writableDatabase = null;
            }
            if (c(writableDatabase)) {
                return -1L;
            }
            try {
                try {
                    a(writableDatabase);
                    ContentValues contentValues = new ContentValues(16);
                    e eVarA = iVar.a();
                    contentValues.put("name", eVarA.b());
                    contentValues.put("type", Integer.valueOf(eVarA.h()));
                    contentValues.put("time_stamp", Long.valueOf(eVarA.g()));
                    contentValues.put("properties", eVarA.d().toString());
                    contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(eVarA.c()));
                    contentValues.put("state", Integer.valueOf(iVar.e()));
                    contentValues.put("report_count", Integer.valueOf(iVar.c()));
                    contentValues.put("uuid", eVarA.i());
                    contentValues.put("ignore_max_timeout", Integer.valueOf(!eVarA.k() ? 1 : 0));
                    contentValues.put("ignore_max_retry_times", Integer.valueOf(!eVarA.j() ? 1 : 0));
                    contentValues.put("invalid_time", Long.valueOf(iVar.b()));
                    jInsert = writableDatabase.insert(this.f28796b, null, contentValues);
                    d(writableDatabase);
                    b(writableDatabase);
                } finally {
                    b(writableDatabase);
                }
            } catch (Exception e10) {
                if (a.f28793a) {
                    Log.e("TrackManager", "insert: " + e10.getMessage());
                }
            }
            return jInsert;
        }
    }

    public int b() {
        SQLiteDatabase writableDatabase;
        synchronized (this.f28797c) {
            int iMax = 0;
            if (y.b(this.f28795a)) {
                return 0;
            }
            Cursor cursorQuery = null;
            try {
                writableDatabase = this.f28795a.getWritableDatabase();
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "getAvailableCount getWritableDatabase: " + e2.getMessage());
                }
                writableDatabase = null;
            }
            if (c(writableDatabase)) {
                return 0;
            }
            try {
                try {
                    a(writableDatabase);
                    cursorQuery = writableDatabase.query(this.f28796b, null, "state = ? OR state = ?", new String[]{String.valueOf(3), String.valueOf(0)}, null, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToNext()) {
                        iMax = Math.max(cursorQuery.getCount(), 0);
                    }
                    d(writableDatabase);
                    b(writableDatabase);
                    y.a(cursorQuery);
                } catch (Throwable th) {
                    b(writableDatabase);
                    y.a(cursorQuery);
                    throw th;
                }
            } catch (Exception e10) {
                if (a.f28793a) {
                    Log.e("TrackManager", "getAvailableCount: " + e10.getMessage());
                }
                b(writableDatabase);
                y.a(cursorQuery);
            }
            return iMax;
        }
    }

    public void c(List<i> list) {
        SQLiteDatabase writableDatabase;
        synchronized (this.f28797c) {
            if (y.b(this.f28795a) || y.b((List<?>) list)) {
                return;
            }
            try {
                writableDatabase = this.f28795a.getWritableDatabase();
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "updateReportStateSuccess getWritableDatabase: " + e2.getMessage());
                }
                writableDatabase = null;
            }
            try {
                if (c(writableDatabase)) {
                    return;
                }
                try {
                    a(writableDatabase);
                    for (i iVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("state", (Integer) 2);
                        writableDatabase.update(this.f28796b, contentValues, "uuid = ?", new String[]{iVar.f()});
                    }
                    d(writableDatabase);
                    b(writableDatabase);
                } catch (Exception e10) {
                    if (a.f28793a) {
                        Log.e("TrackManager", "updateReportStateSuccess: " + e10.getMessage());
                    }
                    b(writableDatabase);
                }
            } catch (Throwable th) {
                b(writableDatabase);
                throw th;
            }
        }
    }

    public void c() {
        SQLiteDatabase writableDatabase;
        synchronized (this.f28797c) {
            if (y.b(this.f28795a)) {
                return;
            }
            try {
                writableDatabase = this.f28795a.getWritableDatabase();
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "updateReportStateForReporting getWritableDatabase: " + e2.getMessage());
                }
                writableDatabase = null;
            }
            if (c(writableDatabase)) {
                return;
            }
            try {
                try {
                    a(writableDatabase);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("state", (Integer) 3);
                    contentValues.put("report_error_message", "update from reporting");
                    writableDatabase.update(this.f28796b, contentValues, "state = ?", new String[]{String.valueOf(1)});
                    d(writableDatabase);
                    b(writableDatabase);
                } finally {
                    b(writableDatabase);
                }
            } catch (Exception e10) {
                if (a.f28793a) {
                    Log.e("TrackManager", "updateReportStateForReporting: " + e10.getMessage());
                }
            }
        }
    }

    public void b(List<i> list) {
        SQLiteDatabase writableDatabase;
        synchronized (this.f28797c) {
            if (y.b(this.f28795a) || y.b((List<?>) list)) {
                return;
            }
            try {
                writableDatabase = this.f28795a.getWritableDatabase();
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "updateReportStateReporting getWritableDatabase: " + e2.getMessage());
                }
                writableDatabase = null;
            }
            try {
                if (c(writableDatabase)) {
                    return;
                }
                try {
                    a(writableDatabase);
                    for (i iVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("state", (Integer) 1);
                        writableDatabase.update(this.f28796b, contentValues, "uuid = ?", new String[]{iVar.f()});
                    }
                    d(writableDatabase);
                    b(writableDatabase);
                } catch (Exception e10) {
                    if (a.f28793a) {
                        Log.e("TrackManager", "updateReportStateReporting: " + e10.getMessage());
                    }
                    b(writableDatabase);
                }
            } catch (Throwable th) {
                b(writableDatabase);
                throw th;
            }
        }
    }

    public List<i> a(int i7) {
        SQLiteDatabase writableDatabase;
        Exception exc;
        List<i> list;
        synchronized (this.f28797c) {
            Cursor cursor = null;
            List<i> listB = null;
            cursor = null;
            if (y.b(this.f28795a)) {
                return null;
            }
            try {
                writableDatabase = this.f28795a.getWritableDatabase();
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "getAvailable getWritableDatabase: " + e2.getMessage());
                }
                writableDatabase = null;
            }
            if (c(writableDatabase)) {
                return null;
            }
            try {
                try {
                    a(writableDatabase);
                    Cursor cursorQuery = writableDatabase.query(this.f28796b, null, "state = ? OR state = ?", new String[]{String.valueOf(0), String.valueOf(3)}, null, null, "priority DESC", String.valueOf(i7));
                    try {
                        listB = y.b(cursorQuery);
                        d(writableDatabase);
                        b(writableDatabase);
                        y.a(cursorQuery);
                    } catch (Exception e10) {
                        exc = e10;
                        list = listB;
                        cursor = cursorQuery;
                        if (a.f28793a) {
                            Log.e("TrackManager", "getAvailable: " + exc.getMessage());
                        }
                        b(writableDatabase);
                        y.a(cursor);
                        listB = list;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        b(writableDatabase);
                        y.a(cursor);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e11) {
                exc = e11;
                list = null;
            }
            return listB;
        }
    }

    private static void b(SQLiteDatabase sQLiteDatabase) {
        if (y.b(sQLiteDatabase) || !sQLiteDatabase.inTransaction()) {
            return;
        }
        try {
            sQLiteDatabase.endTransaction();
        } catch (Exception e2) {
            if (a.f28793a) {
                Log.e("TrackManager", "endTransaction: ", e2);
            }
        }
    }

    public void a(List<i> list) {
        SQLiteDatabase writableDatabase;
        synchronized (this.f28797c) {
            if (y.b(this.f28795a) || y.b((List<?>) list)) {
                return;
            }
            try {
                writableDatabase = this.f28795a.getWritableDatabase();
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "updateReportStateFailed getWritableDatabase: " + e2.getMessage());
                }
                writableDatabase = null;
            }
            try {
                if (c(writableDatabase)) {
                    return;
                }
                try {
                    a(writableDatabase);
                    for (i iVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("state", Integer.valueOf(iVar.e()));
                        contentValues.put("report_count", Integer.valueOf(iVar.c()));
                        String strD = iVar.d();
                        if (!TextUtils.isEmpty(strD)) {
                            contentValues.put("report_error_message", strD);
                        }
                        writableDatabase.update(this.f28796b, contentValues, "uuid = ?", new String[]{iVar.f()});
                    }
                    d(writableDatabase);
                    b(writableDatabase);
                } catch (Exception e10) {
                    if (a.f28793a) {
                        Log.e("TrackManager", "updateReportStateFailed: " + e10.getMessage());
                    }
                    b(writableDatabase);
                }
            } catch (Throwable th) {
                b(writableDatabase);
                throw th;
            }
        }
    }

    public int a() {
        SQLiteDatabase writableDatabase;
        synchronized (this.f28797c) {
            int iDelete = -1;
            if (y.b(this.f28795a)) {
                return -1;
            }
            try {
                writableDatabase = this.f28795a.getWritableDatabase();
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "deleteInvalidEvents getWritableDatabase: " + e2.getMessage());
                }
                writableDatabase = null;
            }
            if (c(writableDatabase)) {
                return -1;
            }
            try {
                try {
                    a(writableDatabase);
                    iDelete = writableDatabase.delete(this.f28796b, "state = ? OR state = ?", new String[]{String.valueOf(-1), String.valueOf(2)});
                    d(writableDatabase);
                    b(writableDatabase);
                } finally {
                    b(writableDatabase);
                }
            } catch (Exception e10) {
                if (a.f28793a) {
                    Log.e("TrackManager", "deleteInvalidEvents: " + e10.getMessage());
                }
            }
            return iDelete;
        }
    }

    private static void a(SQLiteDatabase sQLiteDatabase) {
        if (y.b(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
        } catch (Exception e2) {
            if (a.f28793a) {
                Log.e("TrackManager", "beginTransaction: ", e2);
            }
        }
    }
}
