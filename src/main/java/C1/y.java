package C1;

import android.database.Cursor;
import kotlin.jvm.internal.Intrinsics;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public final class y extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0359e f831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f834f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(C0359e configuration, w delegate, String identityHash, String legacyHash) {
        super(delegate.f827b, 2);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyHash, "legacyHash");
        this.f831c = configuration;
        this.f832d = delegate;
        this.f833e = identityHash;
        this.f834f = legacyHash;
    }

    @Override // C1.w
    public final void g(H1.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.g(db2);
    }

    @Override // C1.w
    public final void h(H1.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(db2, "db");
        Cursor cursorQ = db2.q("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            Cursor cursor = cursorQ;
            boolean z3 = false;
            if (cursor.moveToFirst()) {
                if (cursor.getInt(0) == 0) {
                    z3 = true;
                }
            }
            u0.e(cursorQ, null);
            w wVar = this.f832d;
            wVar.b(db2);
            if (!z3) {
                x xVarM = wVar.m(db2);
                if (!xVarM.f830c) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + xVarM.f829b);
                }
            }
            o(db2);
            wVar.h(db2);
        } finally {
        }
    }

    @Override // C1.w
    public final void i(H1.c db2, int i7, int i9) {
        Intrinsics.checkNotNullParameter(db2, "db");
        l(db2, i7, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    @Override // C1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(H1.c r7) {
        /*
            r6 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
            android.database.Cursor r0 = r7.q(r0)
            java.io.Closeable r0 = (java.io.Closeable) r0
            r1 = r0
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch: java.lang.Throwable -> L25
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L25
            r3 = 0
            if (r2 == 0) goto L28
            int r1 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L25
            if (r1 == 0) goto L28
            r1 = 1
            goto L29
        L25:
            r7 = move-exception
            goto L9f
        L28:
            r1 = r3
        L29:
            r2 = 0
            y6.u0.e(r0, r2)
            C1.w r0 = r6.f832d
            if (r1 == 0) goto L78
            G1.a r1 = new G1.a
            java.lang.String r4 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r5 = 0
            r1.<init>(r4, r5)
            android.database.Cursor r1 = r7.p(r1)
            java.io.Closeable r1 = (java.io.Closeable) r1
            r4 = r1
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: java.lang.Throwable -> L4d
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L4d
            if (r5 == 0) goto L4f
            java.lang.String r3 = r4.getString(r3)     // Catch: java.lang.Throwable -> L4d
            goto L50
        L4d:
            r7 = move-exception
            goto L72
        L4f:
            r3 = r2
        L50:
            y6.u0.e(r1, r2)
            java.lang.String r1 = r6.f833e
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r4 != 0) goto L83
            java.lang.String r4 = r6.f834f
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r4 == 0) goto L64
            goto L83
        L64:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            java.lang.String r2 = ", found: "
            java.lang.String r0 = w1.AbstractC4549a.h(r0, r1, r2, r3)
            r7.<init>(r0)
            throw r7
        L72:
            throw r7     // Catch: java.lang.Throwable -> L73
        L73:
            r0 = move-exception
            y6.u0.e(r1, r7)
            throw r0
        L78:
            C1.x r1 = r0.m(r7)
            boolean r3 = r1.f830c
            if (r3 == 0) goto L89
            r6.o(r7)
        L83:
            r0.j(r7)
            r6.f831c = r2
            return
        L89:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r0.<init>(r2)
            java.lang.String r1 = r1.f829b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L9f:
            throw r7     // Catch: java.lang.Throwable -> La0
        La0:
            r1 = move-exception
            y6.u0.e(r0, r7)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.y.j(H1.c):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0042 A[EDGE_INSN: B:72:0x0042->B:18:0x0042 BREAK  A[LOOP:1: B:12:0x002a->B:75:?], SYNTHETIC] */
    @Override // C1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(H1.c r17, int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.y.l(H1.c, int, int):void");
    }

    public final void o(H1.c cVar) {
        cVar.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        String hash = this.f833e;
        Intrinsics.checkNotNullParameter(hash, "hash");
        cVar.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')");
    }
}
