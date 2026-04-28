package D0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f1171c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f1173b;

    public f() {
        this.f1172a = new HashMap();
        this.f1173b = new ArrayList();
    }

    public void a(Object obj, String str) {
        HashMap map = (HashMap) this.f1172a;
        obj.getClass();
        map.put(str, obj);
        ((ArrayList) this.f1173b).remove(str);
    }

    public HashMap b() throws B0.a {
        try {
            ((String) this.f1173b).getClass();
            Cursor cursorQuery = ((B0.b) this.f1172a).getReadableDatabase().query((String) this.f1173b, f1171c, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new e(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                cursorQuery.close();
                return map;
            } finally {
            }
        } catch (SQLException e2) {
            throw new B0.a(e2);
        }
    }

    public void c(long j) throws B0.a {
        B0.b bVar = (B0.b) this.f1172a;
        try {
            String hexString = Long.toHexString(j);
            String strValueOf = String.valueOf(hexString);
            this.f1173b = strValueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(strValueOf) : new String("ExoPlayerCacheFileMetadata");
            if (B0.c.a(bVar.getReadableDatabase(), hexString, 2) != 1) {
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    B0.c.b(writableDatabase, hexString, 2);
                    String strValueOf2 = String.valueOf((String) this.f1173b);
                    writableDatabase.execSQL(strValueOf2.length() != 0 ? "DROP TABLE IF EXISTS ".concat(strValueOf2) : new String("DROP TABLE IF EXISTS "));
                    String str = (String) this.f1173b;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 108);
                    sb2.append("CREATE TABLE ");
                    sb2.append(str);
                    sb2.append(" (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.execSQL(sb2.toString());
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (SQLException e2) {
            throw new B0.a(e2);
        }
    }

    public void d(Set set) throws B0.a {
        ((String) this.f1173b).getClass();
        try {
            SQLiteDatabase writableDatabase = ((B0.b) this.f1172a).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete((String) this.f1173b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e2) {
            throw new B0.a(e2);
        }
    }

    public void e(long j, long j9, String str) throws B0.a {
        ((String) this.f1173b).getClass();
        try {
            SQLiteDatabase writableDatabase = ((B0.b) this.f1172a).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j9));
            writableDatabase.replaceOrThrow((String) this.f1173b, null, contentValues);
        } catch (SQLException e2) {
            throw new B0.a(e2);
        }
    }

    public f(B0.b bVar) {
        this.f1172a = bVar;
    }
}
