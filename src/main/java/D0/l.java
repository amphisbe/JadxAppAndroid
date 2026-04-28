package D0;

import A0.A;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class l implements n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f1195e = {"id", "key", TtmlNode.TAG_METADATA};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.b f1196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f1197b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f1199d;

    public l(B0.b bVar) {
        this.f1196a = bVar;
    }

    public final void a(SQLiteDatabase sQLiteDatabase, k kVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Ba.d.j(kVar.f1194e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(kVar.f1190a));
        contentValues.put("key", kVar.f1191b);
        contentValues.put(TtmlNode.TAG_METADATA, byteArray);
        String str = this.f1199d;
        str.getClass();
        sQLiteDatabase.replaceOrThrow(str, null, contentValues);
    }

    public final void b(SQLiteDatabase sQLiteDatabase) throws B0.a {
        String str = this.f1198c;
        str.getClass();
        B0.c.b(sQLiteDatabase, str, 1);
        String str2 = this.f1199d;
        str2.getClass();
        sQLiteDatabase.execSQL(str2.length() != 0 ? "DROP TABLE IF EXISTS ".concat(str2) : new String("DROP TABLE IF EXISTS "));
        String str3 = this.f1199d;
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(88, str3));
        sb2.append("CREATE TABLE ");
        sb2.append(str3);
        sb2.append(" (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        sQLiteDatabase.execSQL(sb2.toString());
    }

    @Override // D0.n
    public final void i() throws B0.a {
        B0.b bVar = this.f1196a;
        String str = this.f1198c;
        str.getClass();
        try {
            String strConcat = str.length() != 0 ? "ExoPlayerCacheIndex".concat(str) : new String("ExoPlayerCacheIndex");
            SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i7 = B0.c.f426a;
                try {
                    int i9 = A.f7a;
                    if (DatabaseUtils.queryNumEntries(writableDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    String strValueOf = String.valueOf(strConcat);
                    writableDatabase.execSQL(strValueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(strValueOf) : new String("DROP TABLE IF EXISTS "));
                    writableDatabase.setTransactionSuccessful();
                } catch (SQLException e2) {
                    throw new B0.a(e2);
                }
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e10) {
            throw new B0.a(e10);
        }
    }

    @Override // D0.n
    public final boolean j() {
        SQLiteDatabase readableDatabase = this.f1196a.getReadableDatabase();
        String str = this.f1198c;
        str.getClass();
        return B0.c.a(readableDatabase, str, 1) != -1;
    }

    @Override // D0.n
    public final void k(HashMap map) throws B0.a {
        SparseArray sparseArray = this.f1197b;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.f1196a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                try {
                    k kVar = (k) sparseArray.valueAt(i7);
                    if (kVar == null) {
                        int iKeyAt = sparseArray.keyAt(i7);
                        String str = this.f1199d;
                        str.getClass();
                        writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                    } else {
                        a(writableDatabase, kVar);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e2) {
            throw new B0.a(e2);
        }
    }

    @Override // D0.n
    public final void l(long j) {
        String hexString = Long.toHexString(j);
        this.f1198c = hexString;
        String strValueOf = String.valueOf(hexString);
        this.f1199d = strValueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(strValueOf) : new String("ExoPlayerCacheIndex");
    }

    @Override // D0.n
    public final void m(k kVar, boolean z3) {
        SparseArray sparseArray = this.f1197b;
        int i7 = kVar.f1190a;
        if (z3) {
            sparseArray.delete(i7);
        } else {
            sparseArray.put(i7, null);
        }
    }

    @Override // D0.n
    public final void n(HashMap map) throws B0.a {
        try {
            SQLiteDatabase writableDatabase = this.f1196a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                b(writableDatabase);
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    a(writableDatabase, (k) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                this.f1197b.clear();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e2) {
            throw new B0.a(e2);
        }
    }

    @Override // D0.n
    public final void o(k kVar) {
        this.f1197b.put(kVar.f1190a, kVar);
    }

    @Override // D0.n
    public final void p(HashMap map, SparseArray sparseArray) throws B0.a {
        B0.b bVar = this.f1196a;
        A0.b.g(this.f1197b.size() == 0);
        try {
            SQLiteDatabase readableDatabase = bVar.getReadableDatabase();
            String str = this.f1198c;
            str.getClass();
            if (B0.c.a(readableDatabase, str, 1) != 1) {
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    b(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            SQLiteDatabase readableDatabase2 = bVar.getReadableDatabase();
            String str2 = this.f1199d;
            str2.getClass();
            Cursor cursorQuery = readableDatabase2.query(str2, f1195e, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    int i7 = cursorQuery.getInt(0);
                    String string = cursorQuery.getString(1);
                    string.getClass();
                    map.put(string, new k(i7, string, Ba.d.i(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
                    sparseArray.put(i7, string);
                } finally {
                }
            }
            cursorQuery.close();
        } catch (SQLiteException e2) {
            map.clear();
            sparseArray.clear();
            throw new B0.a(e2);
        }
    }
}
