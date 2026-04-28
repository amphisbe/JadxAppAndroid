package C1;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class z implements G1.f, G1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TreeMap f835i = new TreeMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[] f839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f843h;

    public z(int i7) {
        this.f836a = i7;
        int i9 = i7 + 1;
        this.f842g = new int[i9];
        this.f838c = new long[i9];
        this.f839d = new double[i9];
        this.f840e = new String[i9];
        this.f841f = new byte[i9][];
    }

    public static final z a(int i7, String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        TreeMap treeMap = f835i;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i7));
            if (entryCeilingEntry == null) {
                z zVar = new z(i7);
                Intrinsics.checkNotNullParameter(query, "query");
                zVar.f837b = query;
                zVar.f843h = i7;
                return zVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            z sqliteQuery = (z) entryCeilingEntry.getValue();
            sqliteQuery.getClass();
            Intrinsics.checkNotNullParameter(query, "query");
            sqliteQuery.f837b = query;
            sqliteQuery.f843h = i7;
            Intrinsics.checkNotNullExpressionValue(sqliteQuery, "sqliteQuery");
            return sqliteQuery;
        }
    }

    @Override // G1.e
    public final void E(int i7, long j) {
        this.f842g[i7] = 2;
        this.f838c[i7] = j;
    }

    @Override // G1.e
    public final void H(int i7, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f842g[i7] = 5;
        this.f841f[i7] = value;
    }

    @Override // G1.e
    public final void O(int i7) {
        this.f842g[i7] = 1;
    }

    @Override // G1.e
    public final void b(int i7, double d9) {
        this.f842g[i7] = 3;
        this.f839d[i7] = d9;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // G1.f
    public final String d() {
        String str = this.f837b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // G1.f
    public final void e(G1.e statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int i7 = this.f843h;
        if (1 > i7) {
            return;
        }
        int i9 = 1;
        while (true) {
            int i10 = this.f842g[i9];
            if (i10 == 1) {
                statement.O(i9);
            } else if (i10 == 2) {
                statement.E(i9, this.f838c[i9]);
            } else if (i10 == 3) {
                statement.b(i9, this.f839d[i9]);
            } else if (i10 == 4) {
                String str = this.f840e[i9];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.g(i9, str);
            } else if (i10 == 5) {
                byte[] bArr = this.f841f[i9];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.H(i9, bArr);
            }
            if (i9 == i7) {
                return;
            } else {
                i9++;
            }
        }
    }

    @Override // G1.e
    public final void g(int i7, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f842g[i7] = 4;
        this.f840e[i7] = value;
    }

    public final void release() {
        TreeMap treeMap = f835i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f836a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                Intrinsics.checkNotNullExpressionValue(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i7 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i7;
                }
            }
        }
    }
}
