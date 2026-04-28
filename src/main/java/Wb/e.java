package Wb;

import dc.C3337h;
import dc.C3340k;
import java.io.EOFException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3337h f8168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0636c[] f8172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8175i;

    public e(C3337h out) {
        Intrinsics.checkNotNullParameter(out, "out");
        this.f8167a = true;
        this.f8168b = out;
        this.f8169c = Integer.MAX_VALUE;
        this.f8171e = 4096;
        this.f8172f = new C0636c[8];
        this.f8173g = 7;
    }

    public final void a(int i7) {
        int i9;
        if (i7 > 0) {
            int length = this.f8172f.length - 1;
            int i10 = 0;
            while (true) {
                i9 = this.f8173g;
                if (length < i9 || i7 <= 0) {
                    break;
                }
                C0636c c0636c = this.f8172f[length];
                Intrinsics.checkNotNull(c0636c);
                i7 -= c0636c.f8159c;
                int i11 = this.f8175i;
                C0636c c0636c2 = this.f8172f[length];
                Intrinsics.checkNotNull(c0636c2);
                this.f8175i = i11 - c0636c2.f8159c;
                this.f8174h--;
                i10++;
                length--;
            }
            C0636c[] c0636cArr = this.f8172f;
            int i12 = i9 + 1;
            System.arraycopy(c0636cArr, i12, c0636cArr, i12 + i10, this.f8174h);
            C0636c[] c0636cArr2 = this.f8172f;
            int i13 = this.f8173g + 1;
            Arrays.fill(c0636cArr2, i13, i13 + i10, (Object) null);
            this.f8173g += i10;
        }
    }

    public final void b(C0636c c0636c) {
        int i7 = this.f8171e;
        int i9 = c0636c.f8159c;
        if (i9 > i7) {
            C0636c[] c0636cArr = this.f8172f;
            Yb.d.V(null, c0636cArr, 0, c0636cArr.length);
            this.f8173g = this.f8172f.length - 1;
            this.f8174h = 0;
            this.f8175i = 0;
            return;
        }
        a((this.f8175i + i9) - i7);
        int i10 = this.f8174h + 1;
        C0636c[] c0636cArr2 = this.f8172f;
        if (i10 > c0636cArr2.length) {
            C0636c[] c0636cArr3 = new C0636c[c0636cArr2.length * 2];
            System.arraycopy(c0636cArr2, 0, c0636cArr3, c0636cArr2.length, c0636cArr2.length);
            this.f8173g = this.f8172f.length - 1;
            this.f8172f = c0636cArr3;
        }
        int i11 = this.f8173g;
        this.f8173g = i11 - 1;
        this.f8172f[i11] = c0636c;
        this.f8174h++;
        this.f8175i += i9;
    }

    public final void c(C3340k source) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "data");
        C3337h c3337h = this.f8168b;
        if (this.f8167a) {
            int[] iArr = A.f8136a;
            Intrinsics.checkNotNullParameter(source, "bytes");
            int iD = source.d();
            long j = 0;
            for (int i7 = 0; i7 < iD; i7++) {
                byte bI = source.i(i7);
                byte[] bArr = Qb.c.f6778a;
                j += (long) A.f8137b[bI & 255];
            }
            if (((int) ((j + ((long) 7)) >> 3)) < source.d()) {
                C3337h sink = new C3337h();
                int[] iArr2 = A.f8136a;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(sink, "sink");
                int iD2 = source.d();
                long j9 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < iD2; i10++) {
                    byte bI2 = source.i(i10);
                    byte[] bArr2 = Qb.c.f6778a;
                    int i11 = bI2 & 255;
                    int i12 = A.f8136a[i11];
                    byte b8 = A.f8137b[i11];
                    j9 = (j9 << b8) | ((long) i12);
                    i9 += b8;
                    while (i9 >= 8) {
                        i9 -= 8;
                        sink.U((int) (j9 >> i9));
                    }
                }
                if (i9 > 0) {
                    sink.U((int) ((255 >>> i9) | (j9 << (8 - i9))));
                }
                C3340k c3340kX = sink.x(sink.f31223b);
                e(c3340kX.d(), 127, 128);
                c3337h.P(c3340kX);
                return;
            }
        }
        e(source.d(), 127, 0);
        c3337h.P(source);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.ArrayList r14) throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.e.d(java.util.ArrayList):void");
    }

    public final void e(int i7, int i9, int i10) {
        C3337h c3337h = this.f8168b;
        if (i7 < i9) {
            c3337h.U(i7 | i10);
            return;
        }
        c3337h.U(i10 | i9);
        int i11 = i7 - i9;
        while (i11 >= 128) {
            c3337h.U(128 | (i11 & 127));
            i11 >>>= 7;
        }
        c3337h.U(i11);
    }
}
