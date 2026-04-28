package H1;

import C1.w;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f3716g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f3718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f3719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I1.a f3721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3722f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, String str, final d dbRef, final w callback) {
        super(context, str, null, callback.f827b, new DatabaseErrorHandler() { // from class: H1.e
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase dbObj) {
                w callback2 = callback;
                Intrinsics.checkNotNullParameter(callback2, "$callback");
                d dbRef2 = dbRef;
                Intrinsics.checkNotNullParameter(dbRef2, "$dbRef");
                int i7 = h.f3716g;
                Intrinsics.checkNotNullExpressionValue(dbObj, "dbObj");
                c db2 = S3.b.D(dbRef2, dbObj);
                callback2.getClass();
                Intrinsics.checkNotNullParameter(db2, "db");
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + db2 + ".path");
                SQLiteDatabase sQLiteDatabase = db2.f3704a;
                if (!sQLiteDatabase.isOpen()) {
                    String path = sQLiteDatabase.getPath();
                    if (path != null) {
                        w.c(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        db2.close();
                    } catch (IOException unused2) {
                    }
                    if (attachedDbs != null) {
                        return;
                    }
                } finally {
                    if (attachedDbs != null) {
                        Iterator<T> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            Intrinsics.checkNotNullExpressionValue(obj, "p.second");
                            w.c((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase.getPath();
                        if (path2 != null) {
                            w.c(path2);
                        }
                    }
                }
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbRef, "dbRef");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f3717a = context;
        this.f3718b = dbRef;
        this.f3719c = callback;
        if (str == null) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
        }
        this.f3721e = new I1.a(context.getCacheDir(), str, false);
    }

    public final c a(boolean z3) {
        I1.a aVar = this.f3721e;
        try {
            aVar.a((this.f3722f || getDatabaseName() == null) ? false : true);
            this.f3720d = false;
            SQLiteDatabase sQLiteDatabaseE = e(z3);
            if (!this.f3720d) {
                c cVarC = c(sQLiteDatabaseE);
                aVar.b();
                return cVarC;
            }
            close();
            c cVarA = a(z3);
            aVar.b();
            return cVarA;
        } catch (Throwable th) {
            aVar.b();
            throw th;
        }
    }

    public final c c(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        return S3.b.D(this.f3718b, sqLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        I1.a aVar = this.f3721e;
        try {
            aVar.a(aVar.f3890a);
            super.close();
            this.f3718b.f3705a = null;
            this.f3722f = false;
        } finally {
            aVar.b();
        }
    }

    public final SQLiteDatabase d(boolean z3) {
        if (z3) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            Intrinsics.checkNotNullExpressionValue(writableDatabase, "{\n                super.…eDatabase()\n            }");
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Intrinsics.checkNotNullExpressionValue(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    public final SQLiteDatabase e(boolean z3) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z7 = this.f3722f;
        Context context = this.f3717a;
        if (databaseName != null && !z7 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return d(z3);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return d(z3);
            } catch (Throwable th) {
                super.close();
                if (!(th instanceof f)) {
                    if (th instanceof SQLiteException) {
                        throw th;
                    }
                    throw th;
                }
                f fVar = th;
                int iOrdinal = fVar.f3708a.ordinal();
                Throwable th2 = fVar.f3709b;
                if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || !(th2 instanceof SQLiteException)) {
                    throw th2;
                }
                context.deleteDatabase(databaseName);
                try {
                    return d(z3);
                } catch (f e2) {
                    throw e2.f3709b;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        boolean z3 = this.f3720d;
        w wVar = this.f3719c;
        if (!z3 && wVar.f827b != db2.getVersion()) {
            db2.setMaxSqlCacheSize(1);
        }
        try {
            wVar.g(c(db2));
        } catch (Throwable th) {
            throw new f(g.f3710a, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        try {
            this.f3719c.h(c(sqLiteDatabase));
        } catch (Throwable th) {
            throw new f(g.f3711b, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase db2, int i7, int i9) {
        Intrinsics.checkNotNullParameter(db2, "db");
        this.f3720d = true;
        try {
            this.f3719c.i(c(db2), i7, i9);
        } catch (Throwable th) {
            throw new f(g.f3713d, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        if (!this.f3720d) {
            try {
                this.f3719c.j(c(db2));
            } catch (Throwable th) {
                throw new f(g.f3714e, th);
            }
        }
        this.f3722f = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sqLiteDatabase, int i7, int i9) {
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        this.f3720d = true;
        try {
            this.f3719c.l(c(sqLiteDatabase), i7, i9);
        } catch (Throwable th) {
            throw new f(g.f3712c, th);
        }
    }
}
