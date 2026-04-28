package e1;

import R0.k;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: e1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3350e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f31401d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f31402a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31404c;

    public static long a(byte[] bArr, int i7, boolean z3) {
        long j = ((long) bArr[0]) & 255;
        if (z3) {
            j &= ~f31401d[i7 - 1];
        }
        for (int i9 = 1; i9 < i7; i9++) {
            j = (j << 8) | (((long) bArr[i9]) & 255);
        }
        return j;
    }

    public static int b(int i7) {
        for (int i9 = 0; i9 < 8; i9++) {
            if ((f31401d[i9] & ((long) i7)) != 0) {
                return i9 + 1;
            }
        }
        return -1;
    }

    public final long c(k kVar, boolean z3, boolean z7, int i7) throws EOFException, InterruptedIOException {
        int i9 = this.f31403b;
        byte[] bArr = this.f31402a;
        if (i9 == 0) {
            if (!kVar.readFully(bArr, 0, 1, z3)) {
                return -1L;
            }
            int iB = b(bArr[0] & 255);
            this.f31404c = iB;
            if (iB == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f31403b = 1;
        }
        int i10 = this.f31404c;
        if (i10 > i7) {
            this.f31403b = 0;
            return -2L;
        }
        if (i10 != 1) {
            kVar.readFully(bArr, 1, i10 - 1, false);
        }
        this.f31403b = 0;
        return a(bArr, this.f31404c, z7);
    }
}
