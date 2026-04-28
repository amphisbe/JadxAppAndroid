package L0;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: L0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0541m implements C0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0.j f5190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H f5192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f5193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5194e;

    public C0541m(C0.j jVar, int i7, H h9) {
        A0.b.e(i7 > 0);
        this.f5190a = jVar;
        this.f5191b = i7;
        this.f5192c = h9;
        this.f5193d = new byte[1];
        this.f5194e = i7;
    }

    @Override // C0.j
    public final long a(C0.m mVar) {
        throw new UnsupportedOperationException();
    }

    @Override // C0.j
    public final void b(C0.E e2) {
        e2.getClass();
        this.f5190a.b(e2);
    }

    @Override // C0.j
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // C0.j
    public final Map getResponseHeaders() {
        return this.f5190a.getResponseHeaders();
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f5190a.getUri();
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) {
        int i10 = this.f5194e;
        C0.j jVar = this.f5190a;
        if (i10 == 0) {
            byte[] bArr2 = this.f5193d;
            int i11 = 0;
            if (jVar.read(bArr2, 0, 1) != -1) {
                int i12 = (bArr2[0] & 255) << 4;
                if (i12 != 0) {
                    byte[] bArr3 = new byte[i12];
                    int i13 = i12;
                    while (i13 > 0) {
                        int i14 = jVar.read(bArr3, i11, i13);
                        if (i14 != -1) {
                            i11 += i14;
                            i13 -= i14;
                        }
                    }
                    while (i12 > 0 && bArr3[i12 - 1] == 0) {
                        i12--;
                    }
                    if (i12 > 0) {
                        A0.u uVar = new A0.u(bArr3, i12);
                        H h9 = this.f5192c;
                        long jMax = !h9.f5037m ? h9.f5035i : Math.max(h9.f5038n.i(), h9.f5035i);
                        int iA = uVar.a();
                        S s3 = h9.f5036l;
                        s3.getClass();
                        s3.c(iA, uVar);
                        s3.d(jMax, 1, iA, 0, null);
                        h9.f5037m = true;
                    }
                }
                this.f5194e = this.f5191b;
            }
            return -1;
        }
        int i15 = jVar.read(bArr, i7, Math.min(this.f5194e, i9));
        if (i15 != -1) {
            this.f5194e -= i15;
        }
        return i15;
    }
}
