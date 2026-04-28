package P2;

/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f6301b = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6302a;

    public /* synthetic */ d(int i7) {
        this.f6302a = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    @Override // P2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final D2.B l(D2.B r5, B2.h r6) {
        /*
            r4 = this;
            int r6 = r4.f6302a
            switch(r6) {
                case 0: goto L6a;
                default: goto L5;
            }
        L5:
            java.lang.Object r5 = r5.get()
            O2.b r5 = (O2.b) r5
            L1.e r5 = r5.f6064a
            java.lang.Object r5 = r5.f5245b
            O2.g r5 = (O2.g) r5
            A2.d r5 = r5.f6083a
            java.nio.ByteBuffer r5 = r5.f120d
            java.nio.ByteBuffer r5 = r5.asReadOnlyBuffer()
            K2.A r6 = new K2.A
            java.util.concurrent.atomic.AtomicReference r0 = X2.b.f8288a
            boolean r0 = r5.isReadOnly()
            if (r0 != 0) goto L41
            boolean r0 = r5.hasArray()
            if (r0 == 0) goto L41
            A0.u r0 = new A0.u
            byte[] r1 = r5.array()
            int r2 = r5.arrayOffset()
            int r3 = r5.limit()
            r0.<init>()
            r0.f70c = r1
            r0.f68a = r2
            r0.f69b = r3
            goto L42
        L41:
            r0 = 0
        L42:
            if (r0 == 0) goto L54
            int r1 = r0.f68a
            if (r1 != 0) goto L54
            byte[] r1 = r0.f70c
            int r1 = r1.length
            int r0 = r0.f69b
            if (r0 != r1) goto L54
            byte[] r5 = r5.array()
            goto L66
        L54:
            java.nio.ByteBuffer r5 = r5.asReadOnlyBuffer()
            int r0 = r5.limit()
            byte[] r0 = new byte[r0]
            r1 = 0
            r5.position(r1)
            r5.get(r0)
            r5 = r0
        L66:
            r6.<init>(r5)
            return r6
        L6a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.d.l(D2.B, B2.h):D2.B");
    }
}
