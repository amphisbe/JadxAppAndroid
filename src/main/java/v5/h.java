package v5;

import G0.m;
import G0.t;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.bytedance.vodsetting.Module;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import l5.C3845b;
import r5.EnumC4344c;
import w5.C4563a;
import w5.InterfaceC4564b;
import w5.InterfaceC4565c;
import x5.InterfaceC4591a;
import y5.AbstractC4675a;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements d, InterfaceC4565c, c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3845b f38196f = new C3845b("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f38197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4591a f38198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC4591a f38199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4525a f38200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I9.a f38201e;

    public h(InterfaceC4591a interfaceC4591a, InterfaceC4591a interfaceC4591a2, C4525a c4525a, j jVar, I9.a aVar) {
        this.f38197a = jVar;
        this.f38198b = interfaceC4591a;
        this.f38199c = interfaceC4591a2;
        this.f38200d = c4525a;
        this.f38201e = aVar;
    }

    public static Long e(SQLiteDatabase sQLiteDatabase, o5.i iVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(iVar.f35503a, String.valueOf(AbstractC4675a.a(iVar.f35505c))));
        byte[] bArr = iVar.f35504b;
        if (bArr != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb2.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            Cursor cursor = cursorQuery;
            return !cursor.moveToNext() ? null : Long.valueOf(cursor.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String k(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(((b) it.next()).f38190a);
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static Object l(Cursor cursor, f fVar) {
        try {
            return fVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f38197a.close();
    }

    public final SQLiteDatabase d() {
        j jVar = this.f38197a;
        Objects.requireNonNull(jVar);
        InterfaceC4591a interfaceC4591a = this.f38199c;
        long time = interfaceC4591a.getTime();
        while (true) {
            try {
                return jVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (interfaceC4591a.getTime() >= ((long) this.f38200d.f38187c) + time) {
                    throw new C4563a("Timed out while trying to open db.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object f(f fVar) {
        SQLiteDatabase sQLiteDatabaseD = d();
        sQLiteDatabaseD.beginTransaction();
        try {
            Object objApply = fVar.apply(sQLiteDatabaseD);
            sQLiteDatabaseD.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseD.endTransaction();
        }
    }

    public final ArrayList h(SQLiteDatabase sQLiteDatabase, o5.i iVar, int i7) {
        ArrayList arrayList = new ArrayList();
        Long lE = e(sQLiteDatabase, iVar);
        if (lE == null) {
            return arrayList;
        }
        l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", Module.ResponseKey.Code, "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lE.toString()}, null, null, null, String.valueOf(i7)), new m(12, this, arrayList, iVar));
        return arrayList;
    }

    public final void i(long j, EnumC4344c enumC4344c, String str) {
        f(new t(str, j, enumC4344c));
    }

    public final Object j(InterfaceC4564b interfaceC4564b) {
        SQLiteDatabase sQLiteDatabaseD = d();
        InterfaceC4591a interfaceC4591a = this.f38199c;
        long time = interfaceC4591a.getTime();
        while (true) {
            try {
                sQLiteDatabaseD.beginTransaction();
                try {
                    Object objExecute = interfaceC4564b.execute();
                    sQLiteDatabaseD.setTransactionSuccessful();
                    return objExecute;
                } finally {
                    sQLiteDatabaseD.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (interfaceC4591a.getTime() >= ((long) this.f38200d.f38187c) + time) {
                    throw new C4563a("Timed out while trying to acquire the lock.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
