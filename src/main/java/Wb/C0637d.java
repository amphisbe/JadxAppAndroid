package Wb;

import R0.C0618a;
import dc.C3337h;
import dc.C3340k;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Wb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0637d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dc.D f8162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0636c[] f8163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8166g;

    public C0637d(t source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f8160a = 4096;
        this.f8161b = new ArrayList();
        this.f8162c = U8.b.d(source);
        this.f8163d = new C0636c[8];
        this.f8164e = 7;
    }

    public final int a(int i7) {
        int i9;
        int i10 = 0;
        if (i7 > 0) {
            int length = this.f8163d.length;
            while (true) {
                length--;
                i9 = this.f8164e;
                if (length < i9 || i7 <= 0) {
                    break;
                }
                C0636c c0636c = this.f8163d[length];
                Intrinsics.checkNotNull(c0636c);
                int i11 = c0636c.f8159c;
                i7 -= i11;
                this.f8166g -= i11;
                this.f8165f--;
                i10++;
            }
            C0636c[] c0636cArr = this.f8163d;
            System.arraycopy(c0636cArr, i9 + 1, c0636cArr, i9 + 1 + i10, this.f8165f);
            this.f8164e += i10;
        }
        return i10;
    }

    public final C3340k b(int i7) throws IOException {
        if (i7 >= 0) {
            C0636c[] c0636cArr = f.f8176a;
            if (i7 <= c0636cArr.length - 1) {
                return c0636cArr[i7].f8157a;
            }
        }
        int length = this.f8164e + 1 + (i7 - f.f8176a.length);
        if (length >= 0) {
            C0636c[] c0636cArr2 = this.f8163d;
            if (length < c0636cArr2.length) {
                C0636c c0636c = c0636cArr2[length];
                Intrinsics.checkNotNull(c0636c);
                return c0636c.f8157a;
            }
        }
        throw new IOException("Header index too large " + (i7 + 1));
    }

    public final void c(C0636c c0636c) {
        this.f8161b.add(c0636c);
        int i7 = this.f8160a;
        int i9 = c0636c.f8159c;
        if (i9 > i7) {
            C0636c[] c0636cArr = this.f8163d;
            Yb.d.V(null, c0636cArr, 0, c0636cArr.length);
            this.f8164e = this.f8163d.length - 1;
            this.f8165f = 0;
            this.f8166g = 0;
            return;
        }
        a((this.f8166g + i9) - i7);
        int i10 = this.f8165f + 1;
        C0636c[] c0636cArr2 = this.f8163d;
        if (i10 > c0636cArr2.length) {
            C0636c[] c0636cArr3 = new C0636c[c0636cArr2.length * 2];
            System.arraycopy(c0636cArr2, 0, c0636cArr3, c0636cArr2.length, c0636cArr2.length);
            this.f8164e = this.f8163d.length - 1;
            this.f8163d = c0636cArr3;
        }
        int i11 = this.f8164e;
        this.f8164e = i11 - 1;
        this.f8163d[i11] = c0636c;
        this.f8165f++;
        this.f8166g += i9;
    }

    public final C3340k d() {
        int i7;
        dc.D source = this.f8162c;
        byte b8 = source.readByte();
        byte[] bArr = Qb.c.f6778a;
        int i9 = b8 & 255;
        int i10 = 0;
        boolean z3 = (b8 & ByteCompanionObject.MIN_VALUE) == 128;
        long jE = e(i9, 127);
        if (!z3) {
            return source.x(jE);
        }
        C3337h sink = new C3337h();
        int[] iArr = A.f8136a;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        C0618a c0618a = A.f8138c;
        C0618a c0618a2 = c0618a;
        int i11 = 0;
        for (long j = 0; j < jE; j++) {
            byte b10 = source.readByte();
            byte[] bArr2 = Qb.c.f6778a;
            i10 = (i10 << 8) | (b10 & 255);
            i11 += 8;
            while (i11 >= 8) {
                C0618a[] c0618aArr = (C0618a[]) c0618a2.f6807d;
                Intrinsics.checkNotNull(c0618aArr);
                c0618a2 = c0618aArr[(i10 >>> (i11 - 8)) & 255];
                Intrinsics.checkNotNull(c0618a2);
                if (((C0618a[]) c0618a2.f6807d) == null) {
                    sink.U(c0618a2.f6805b);
                    i11 -= c0618a2.f6806c;
                    c0618a2 = c0618a;
                } else {
                    i11 -= 8;
                }
            }
        }
        while (i11 > 0) {
            C0618a[] c0618aArr2 = (C0618a[]) c0618a2.f6807d;
            Intrinsics.checkNotNull(c0618aArr2);
            C0618a c0618a3 = c0618aArr2[(i10 << (8 - i11)) & 255];
            Intrinsics.checkNotNull(c0618a3);
            if (((C0618a[]) c0618a3.f6807d) != null || (i7 = c0618a3.f6806c) > i11) {
                break;
            }
            sink.U(c0618a3.f6805b);
            i11 -= i7;
            c0618a2 = c0618a;
        }
        return sink.x(sink.f31223b);
    }

    public final int e(int i7, int i9) {
        int i10 = i7 & i9;
        if (i10 < i9) {
            return i10;
        }
        int i11 = 0;
        while (true) {
            byte b8 = this.f8162c.readByte();
            byte[] bArr = Qb.c.f6778a;
            int i12 = b8 & 255;
            if ((b8 & ByteCompanionObject.MIN_VALUE) == 0) {
                return i9 + (i12 << i11);
            }
            i9 += (b8 & ByteCompanionObject.MAX_VALUE) << i11;
            i11 += 7;
        }
    }
}
