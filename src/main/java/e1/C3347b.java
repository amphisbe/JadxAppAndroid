package e1;

import R0.k;
import d4.C3303a;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: e1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3347b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f31291a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f31292b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3350e f31293c = new C3350e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3303a f31294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f31297g;

    public final long a(k kVar, int i7) throws EOFException, InterruptedIOException {
        byte[] bArr = this.f31291a;
        kVar.readFully(bArr, 0, i7, false);
        long j = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            j = (j << 8) | ((long) (bArr[i9] & 255));
        }
        return j;
    }
}
