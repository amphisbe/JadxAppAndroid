package B0;

import A0.A;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import y0.AbstractC4638A;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f426a = 0;

    static {
        AbstractC4638A.a("media3.database");
    }

    public static int a(SQLiteDatabase sQLiteDatabase, String str, int i7) throws a {
        try {
            int i9 = A.f7a;
        } catch (SQLException e2) {
            throw new a(e2);
        }
        if (!(DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0)) {
            return -1;
        }
        Cursor cursorQuery = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", new String[]{Integer.toString(i7), str}, null, null, null);
        try {
            if (cursorQuery.getCount() == 0) {
                cursorQuery.close();
                return -1;
            }
            cursorQuery.moveToNext();
            int i10 = cursorQuery.getInt(0);
            cursorQuery.close();
            return i10;
        } finally {
        }
        throw new a(e2);
    }

    public static void b(SQLiteDatabase sQLiteDatabase, String str, int i7) throws a {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_FEATURE, Integer.valueOf(i7));
            contentValues.put("instance_uid", str);
            contentValues.put("version", (Integer) 1);
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e2) {
            throw new a(e2);
        }
    }
}
