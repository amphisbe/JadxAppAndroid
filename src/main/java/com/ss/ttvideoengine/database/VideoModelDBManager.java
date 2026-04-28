package com.ss.ttvideoengine.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* JADX INFO: loaded from: classes4.dex */
public class VideoModelDBManager {
    private static final int MAX_CACHE_SIZE = 200;
    private static final int MIN_CACHE_SIZE = 20;
    private static final String NAME = "videomodel";
    private static final String TAG = "VideoModelDBManager";
    private static int mCacheSize = 200;
    private static SQLiteDatabase mDB = null;
    private static VideoModelDBManager mInstance = null;
    private static boolean sEnableSizeLimit = true;

    public static class CacheInfo {
        public long time = 0;
        public String videoModelStr = null;
        public String vid = null;
    }

    private VideoModelDBManager(Context context) {
        DBHelper dBHelper;
        if (context == null || (dBHelper = DBHelper.getInstance(context)) == null) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = dBHelper.getWritableDatabase();
            mDB = writableDatabase;
            if (writableDatabase != null) {
                writableDatabase.execSQL("CREATE TABLE IF NOT EXISTS videomodel(vid TEXT PRIMARY KEY,videomodel TEXT,time INTEGER)");
            }
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
        }
    }

    public static void clear() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2 = mDB;
        if (sQLiteDatabase2 == null) {
            return;
        }
        try {
            sQLiteDatabase2.beginTransaction();
            try {
                try {
                    mDB.execSQL("DELETE FROM videomodel ");
                    mDB.setTransactionSuccessful();
                    TTVideoEngineLog.i(TAG, "all cleared");
                    sQLiteDatabase = mDB;
                } catch (Exception e2) {
                    TTVideoEngineLog.d(e2);
                    sQLiteDatabase = mDB;
                }
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                mDB.endTransaction();
                throw th;
            }
        } catch (Exception e10) {
            TTVideoEngineLog.d(e10);
        }
    }

    public static int count() {
        SQLiteDatabase sQLiteDatabase = mDB;
        if (sQLiteDatabase == null) {
            return -1;
        }
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM videomodel", null);
            i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
            cursorRawQuery.close();
        } catch (Exception e2) {
            TTVideoEngineLog.d(e2);
        }
        e.p(i, "count:", TAG);
        return i;
    }

    public static void delete(String str) {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2 = mDB;
        if (sQLiteDatabase2 == null) {
            return;
        }
        try {
            sQLiteDatabase2.beginTransaction();
            try {
                try {
                    mDB.execSQL("DELETE FROM videomodel WHERE vid='" + str + "'");
                    mDB.setTransactionSuccessful();
                    sQLiteDatabase = mDB;
                } catch (Throwable th) {
                    mDB.endTransaction();
                    throw th;
                }
            } catch (Exception e2) {
                TTVideoEngineLog.d(e2);
                sQLiteDatabase = mDB;
            }
            sQLiteDatabase.endTransaction();
        } catch (Exception e10) {
            TTVideoEngineLog.d(e10);
        }
        e.A("deleted vid:", str, TAG);
    }

    public static VideoModelDBManager getInstance(Context context) {
        if (mInstance == null) {
            synchronized (VideoModelDBManager.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new VideoModelDBManager(context);
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void insert(java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "videomodel"
            android.database.sqlite.SQLiteDatabase r1 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB
            if (r1 == 0) goto La5
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            if (r1 != 0) goto La5
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L14
            goto La5
        L14:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "insert vid:"
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = " videomodel:"
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "VideoModelDBManager"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r2, r1)
            android.database.sqlite.SQLiteDatabase r1 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB     // Catch: java.lang.Exception -> L76
            r1.beginTransaction()     // Catch: java.lang.Exception -> L76
            java.lang.String r1 = "REPLACE INTO %s VALUES ('%s','%s',%d)"
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r5, r6, r3}     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            java.lang.String r5 = java.lang.String.format(r1, r5)     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            android.database.sqlite.SQLiteDatabase r6 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            r6.execSQL(r5)     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            boolean r5 = com.ss.ttvideoengine.database.VideoModelDBManager.sEnableSizeLimit     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            if (r5 == 0) goto L6b
            java.lang.String r5 = "DELETE FROM %s WHERE vid IN (SELECT vid FROM %s ORDER BY time DESC LIMIT -1 OFFSET %d)"
            int r6 = com.ss.ttvideoengine.database.VideoModelDBManager.mCacheSize     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r0, r6}     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            java.lang.String r5 = java.lang.String.format(r5, r6)     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            android.database.sqlite.SQLiteDatabase r6 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            r6.execSQL(r5)     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            goto L6b
        L65:
            r5 = move-exception
            goto L87
        L67:
            r5 = move-exception
            goto L78
        L69:
            r5 = move-exception
            goto L7e
        L6b:
            android.database.sqlite.SQLiteDatabase r5 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            r5.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L65 java.lang.IllegalStateException -> L67 android.database.SQLException -> L69
            android.database.sqlite.SQLiteDatabase r5 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB     // Catch: java.lang.Exception -> L76
        L72:
            r5.endTransaction()     // Catch: java.lang.Exception -> L76
            goto La5
        L76:
            r5 = move-exception
            goto L8d
        L78:
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r5)     // Catch: java.lang.Throwable -> L65
            android.database.sqlite.SQLiteDatabase r5 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB     // Catch: java.lang.Exception -> L76
            goto L72
        L7e:
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r5)     // Catch: java.lang.Throwable -> L65
            android.database.sqlite.SQLiteDatabase r5 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB     // Catch: java.lang.Exception -> L76
            r5.endTransaction()     // Catch: java.lang.Exception -> L76
            goto L90
        L87:
            android.database.sqlite.SQLiteDatabase r6 = com.ss.ttvideoengine.database.VideoModelDBManager.mDB     // Catch: java.lang.Exception -> L76
            r6.endTransaction()     // Catch: java.lang.Exception -> L76
            throw r5     // Catch: java.lang.Exception -> L76
        L8d:
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r5)
        L90:
            int r5 = count()
            java.lang.String r6 = "sqlExcHappen count "
            com.mbridge.msdk.video.bt.component.e.p(r5, r6, r2)
            if (r5 <= 0) goto La5
            int r5 = r5 + (-10)
            com.ss.ttvideoengine.database.VideoModelDBManager.mCacheSize = r5
            r6 = 20
            if (r5 >= r6) goto La5
            com.ss.ttvideoengine.database.VideoModelDBManager.mCacheSize = r6
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.database.VideoModelDBManager.insert(java.lang.String, java.lang.String):void");
    }

    public static CacheInfo query(String str) {
        CacheInfo cacheInfo = null;
        if (TextUtils.isEmpty(str) || mDB == null) {
            return null;
        }
        try {
            Cursor cursorRawQuery = mDB.rawQuery("SELECT * FROM videomodel WHERE vid='" + str + "'", null);
            CacheInfo cacheInfo2 = new CacheInfo();
            try {
                cacheInfo2.vid = str;
                if (cursorRawQuery.moveToFirst()) {
                    cacheInfo2.videoModelStr = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NAME));
                    cacheInfo2.time = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time"));
                }
                cursorRawQuery.close();
                TTVideoEngineLog.d(TAG, "query vid:" + str + " videomodel:" + cacheInfo2.videoModelStr);
                return cacheInfo2;
            } catch (Exception e2) {
                e = e2;
                cacheInfo = cacheInfo2;
                TTVideoEngineLog.d(e);
                return cacheInfo;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    public static void setCacheSize(int i7) {
        mCacheSize = i7;
    }

    public static void setEnableSizeLimit(boolean z3) {
        sEnableSizeLimit = z3;
    }
}
