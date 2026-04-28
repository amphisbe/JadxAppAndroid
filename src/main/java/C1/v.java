package C1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile H1.c f816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G f818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public G1.d f819d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f822g;
    public final Map k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f825l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f820e = d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f823h = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReentrantReadWriteLock f824i = new ReentrantReadWriteLock();
    public final ThreadLocal j = new ThreadLocal();

    public v() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.k = mapSynchronizedMap;
        this.f825l = new LinkedHashMap();
    }

    public static Object o(Class cls, G1.d dVar) {
        if (cls.isInstance(dVar)) {
            return dVar;
        }
        if (dVar instanceof InterfaceC0360f) {
            return o(cls, ((InterfaceC0360f) dVar).getDelegate());
        }
        return null;
    }

    public final void a() {
        if (!this.f821f && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!g().getWritableDatabase().n() && this.j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void c() {
        a();
        a();
        H1.c writableDatabase = g().getWritableDatabase();
        this.f820e.e(writableDatabase);
        if (writableDatabase.o()) {
            writableDatabase.h();
        } else {
            writableDatabase.d();
        }
    }

    public abstract q d();

    public abstract G1.d e(C0359e c0359e);

    public List f(LinkedHashMap autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return K9.w.f4882a;
    }

    public final G1.d g() {
        G1.d dVar = this.f819d;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalOpenHelper");
        return null;
    }

    public Set h() {
        return K9.y.f4884a;
    }

    public Map i() {
        K9.F.x();
        return K9.x.f4883a;
    }

    public final void j() {
        g().getWritableDatabase().k();
        if (g().getWritableDatabase().n()) {
            return;
        }
        q qVar = this.f820e;
        if (qVar.f788f.compareAndSet(false, true)) {
            Executor executor = qVar.f783a.f817b;
            if (executor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executor = null;
            }
            executor.execute(qVar.f794n);
        }
    }

    public final void k(H1.c database) {
        Intrinsics.checkNotNullParameter(database, "db");
        q qVar = this.f820e;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(database, "database");
        synchronized (qVar.f793m) {
            if (qVar.f789g) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            database.l("PRAGMA temp_store = MEMORY;");
            database.l("PRAGMA recursive_triggers='ON';");
            database.l("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            qVar.e(database);
            qVar.f790h = database.i("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            qVar.f789g = true;
        }
    }

    public final boolean l() {
        H1.c cVar = this.f816a;
        return cVar != null && cVar.f3704a.isOpen();
    }

    public final Cursor m(G1.f query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        a();
        b();
        if (cancellationSignal == null) {
            return g().getWritableDatabase().p(query);
        }
        H1.c writableDatabase = g().getWritableDatabase();
        writableDatabase.getClass();
        Intrinsics.checkNotNullParameter(query, "query");
        String sql = query.d();
        String[] selectionArgs = H1.c.f3703b;
        Intrinsics.checkNotNull(cancellationSignal);
        H1.a cursorFactory = new H1.a(query, 0);
        SQLiteDatabase sQLiteDatabase = writableDatabase.f3704a;
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(selectionArgs, "selectionArgs");
        Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        Intrinsics.checkNotNullParameter(cursorFactory, "cursorFactory");
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, sql, selectionArgs, null, cancellationSignal);
        Intrinsics.checkNotNullExpressionValue(cursorRawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
        return cursorRawQueryWithFactory;
    }

    public final void n() {
        g().getWritableDatabase().s();
    }
}
