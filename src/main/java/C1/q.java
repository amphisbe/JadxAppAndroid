package C1;

import a5.AbstractC0702b;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.arch.core.internal.SafeIterableMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f782o = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile H1.k f790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f791i;
    public final qc.c j;
    public final SafeIterableMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f793m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p f794n;

    public q(v database, HashMap shadowTablesMap, HashMap viewTables, String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f783a = database;
        this.f784b = shadowTablesMap;
        this.f785c = viewTables;
        this.f788f = new AtomicBoolean(false);
        this.f791i = new l(tableNames.length);
        this.j = new qc.c(database);
        this.k = new SafeIterableMap();
        this.f792l = new Object();
        this.f793m = new Object();
        this.f786d = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i7 = 0; i7 < length; i7++) {
            String str = tableNames[i7];
            Locale locale = Locale.US;
            String strJ = AbstractC4549a.j(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
            this.f786d.put(strJ, Integer.valueOf(i7));
            String str2 = (String) this.f784b.get(tableNames[i7]);
            String strJ2 = str2 != null ? AbstractC4549a.j(locale, "US", str2, locale, "this as java.lang.String).toLowerCase(locale)") : null;
            if (strJ2 != null) {
                strJ = strJ2;
            }
            strArr[i7] = strJ;
        }
        this.f787e = strArr;
        for (Map.Entry entry : this.f784b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String strJ3 = AbstractC4549a.j(locale2, "US", str3, locale2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f786d.containsKey(strJ3)) {
                String strJ4 = AbstractC4549a.j(locale2, "US", (String) entry.getKey(), locale2, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f786d;
                linkedHashMap.put(strJ4, K9.F.y(linkedHashMap, strJ3));
            }
        }
        this.f794n = new p(this, 0);
    }

    public final C a(String[] tableNames, Callable computeFunction) {
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(computeFunction, "computeFunction");
        String[] tableNames2 = c(tableNames);
        for (String str : tableNames2) {
            LinkedHashMap linkedHashMap = this.f786d;
            Locale locale = Locale.US;
            if (!linkedHashMap.containsKey(AbstractC4549a.j(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"))) {
                throw new IllegalArgumentException("There is no table with name ".concat(str).toString());
            }
        }
        qc.c cVar = this.j;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(tableNames2, "tableNames");
        Intrinsics.checkNotNullParameter(computeFunction, "computeFunction");
        return new C((v) cVar.f36529b, cVar, computeFunction, tableNames2);
    }

    public final boolean b() {
        if (!this.f783a.l()) {
            return false;
        }
        if (!this.f789g) {
            this.f783a.g().getWritableDatabase();
        }
        if (this.f789g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final String[] c(String[] strArr) {
        L9.l lVar = new L9.l();
        for (String str : strArr) {
            Locale locale = Locale.US;
            String strJ = AbstractC4549a.j(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
            HashMap map = this.f785c;
            if (map.containsKey(strJ)) {
                Object obj = map.get(AbstractC4549a.j(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"));
                Intrinsics.checkNotNull(obj);
                lVar.addAll((Collection) obj);
            } else {
                lVar.add(str);
            }
        }
        return (String[]) AbstractC0702b.f(lVar).toArray(new String[0]);
    }

    public final void d(H1.c cVar, int i7) {
        cVar.l("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i7 + ", 0)");
        String str = this.f787e[i7];
        String[] strArr = f782o;
        for (int i9 = 0; i9 < 3; i9++) {
            String str2 = strArr[i9];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + k.b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i7 + " AND invalidated = 0; END";
            Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            cVar.l(str3);
        }
    }

    public final void e(H1.c database) {
        Intrinsics.checkNotNullParameter(database, "database");
        if (database.n()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock lock = this.f783a.f824i.readLock();
            Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
            lock.lock();
            try {
                synchronized (this.f792l) {
                    int[] iArrA = this.f791i.a();
                    if (iArrA == null) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter(database, "database");
                    if (database.o()) {
                        database.h();
                    } else {
                        database.d();
                    }
                    try {
                        int length = iArrA.length;
                        int i7 = 0;
                        int i9 = 0;
                        while (i7 < length) {
                            int i10 = iArrA[i7];
                            int i11 = i9 + 1;
                            if (i10 == 1) {
                                d(database, i9);
                            } else if (i10 == 2) {
                                String str = this.f787e[i9];
                                String[] strArr = f782o;
                                for (int i12 = 0; i12 < 3; i12++) {
                                    String str2 = "DROP TRIGGER IF EXISTS " + k.b(str, strArr[i12]);
                                    Intrinsics.checkNotNullExpressionValue(str2, "StringBuilder().apply(builderAction).toString()");
                                    database.l(str2);
                                }
                            }
                            i7++;
                            i9 = i11;
                        }
                        database.s();
                        database.k();
                    } catch (Throwable th) {
                        database.k();
                        throw th;
                    }
                }
            } finally {
                lock.unlock();
            }
        } catch (SQLiteException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        } catch (IllegalStateException e10) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
        }
    }
}
