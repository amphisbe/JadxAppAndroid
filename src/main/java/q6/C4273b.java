package q6;

import G0.o;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import r5.EnumC4344c;
import u5.C4501f;
import w5.InterfaceC4564b;

/* JADX INFO: renamed from: q6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4273b implements h, InterfaceC4564b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f36355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36357e;

    public /* synthetic */ C4273b(g gVar, Object obj, long j, TimeUnit timeUnit, int i7) {
        this.f36353a = i7;
        this.f36354b = gVar;
        this.f36357e = obj;
        this.f36355c = j;
        this.f36356d = timeUnit;
    }

    @Override // q6.h
    public ScheduledFuture a(final o7.h hVar) {
        switch (this.f36353a) {
            case 0:
                g gVar = (g) this.f36354b;
                gVar.getClass();
                return gVar.f36375b.schedule(new e(gVar, (Runnable) this.f36357e, hVar, 1), this.f36355c, (TimeUnit) this.f36356d);
            default:
                final g gVar2 = (g) this.f36354b;
                gVar2.getClass();
                final Callable callable = (Callable) this.f36357e;
                return gVar2.f36375b.schedule(new Callable() { // from class: q6.f
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        g gVar3 = gVar2;
                        gVar3.getClass();
                        return gVar3.f36374a.submit(new com.vungle.ads.internal.b(16, callable, hVar));
                    }
                }, this.f36355c, (TimeUnit) this.f36356d);
        }
    }

    @Override // w5.InterfaceC4564b
    public Object execute() {
        C4501f c4501f = (C4501f) this.f36354b;
        v5.h hVar = (v5.h) c4501f.f37834c;
        hVar.getClass();
        Iterable iterable = (Iterable) this.f36357e;
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + v5.h.k(iterable);
            SQLiteDatabase sQLiteDatabaseD = hVar.d();
            sQLiteDatabaseD.beginTransaction();
            try {
                sQLiteDatabaseD.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseD.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                try {
                    Cursor cursor = cursorRawQuery;
                    while (cursor.moveToNext()) {
                        hVar.i(cursor.getInt(0), EnumC4344c.MAX_RETRIES_REACHED, cursor.getString(1));
                    }
                    cursorRawQuery.close();
                    sQLiteDatabaseD.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                    sQLiteDatabaseD.setTransactionSuccessful();
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            } finally {
                sQLiteDatabaseD.endTransaction();
            }
        }
        hVar.f(new o(c4501f.f37838g.getTime() + this.f36355c, (o5.i) this.f36356d));
        return null;
    }

    public /* synthetic */ C4273b(C4501f c4501f, Iterable iterable, o5.i iVar, long j) {
        this.f36353a = 2;
        this.f36354b = c4501f;
        this.f36357e = iterable;
        this.f36356d = iVar;
        this.f36355c = j;
    }
}
