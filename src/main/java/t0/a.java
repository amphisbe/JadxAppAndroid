package T0;

import R0.C0621d;
import R0.C0622e;
import R0.InterfaceC0623f;
import R0.h;
import R0.k;
import R0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0621d f7409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f7410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0622e f7411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7412d;

    public a(InterfaceC0623f interfaceC0623f, h hVar, long j, long j9, long j10, long j11, long j12, int i7) {
        this.f7410b = hVar;
        this.f7412d = i7;
        this.f7409a = new C0621d(interfaceC0623f, j, j9, j10, j11, j12);
    }

    public static int a(int i7, byte[] bArr) {
        return (bArr[i7 + 3] & 255) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7 + 2] & 255) << 8);
    }

    public static int c(k kVar, long j, q qVar) {
        if (j == kVar.f6869d) {
            return 0;
        }
        qVar.f6876a = j;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cf, code lost:
    
        return c(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.k r28, R0.q r29) throws java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.a.b(R0.k, R0.q):int");
    }

    public final void d(long j) {
        C0622e c0622e = this.f7411c;
        if (c0622e == null || c0622e.f6841a != j) {
            C0621d c0621d = this.f7409a;
            this.f7411c = new C0622e(j, c0621d.f6835a.d(j), c0621d.f6837c, c0621d.f6838d, c0621d.f6839e, c0621d.f6840f);
        }
    }
}
