package r1;

import java.util.Arrays;

/* JADX INFO: renamed from: r1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4325k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f36714f = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f36719e;

    public final void a(byte[] bArr, int i7, int i9) {
        if (this.f36715a) {
            int i10 = i9 - i7;
            byte[] bArr2 = this.f36719e;
            int length = bArr2.length;
            int i11 = this.f36717c + i10;
            if (length < i11) {
                this.f36719e = Arrays.copyOf(bArr2, i11 * 2);
            }
            System.arraycopy(bArr, i7, this.f36719e, this.f36717c, i10);
            this.f36717c += i10;
        }
    }
}
