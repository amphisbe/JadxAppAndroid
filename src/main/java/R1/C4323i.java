package r1;

import java.util.Arrays;

/* JADX INFO: renamed from: r1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4323i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f36694e = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f36698d;

    public final void a(byte[] bArr, int i7, int i9) {
        if (this.f36695a) {
            int i10 = i9 - i7;
            byte[] bArr2 = this.f36698d;
            int length = bArr2.length;
            int i11 = this.f36696b + i10;
            if (length < i11) {
                this.f36698d = Arrays.copyOf(bArr2, i11 * 2);
            }
            System.arraycopy(bArr, i7, this.f36698d, this.f36696b, i10);
            this.f36696b += i10;
        }
    }
}
