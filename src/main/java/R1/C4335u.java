package r1;

import java.util.Arrays;

/* JADX INFO: renamed from: r1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4335u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f36836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36837e;

    public C4335u(int i7) {
        this.f36833a = i7;
        byte[] bArr = new byte[131];
        this.f36836d = bArr;
        bArr[2] = 1;
    }

    public final void a(byte[] bArr, int i7, int i9) {
        if (this.f36834b) {
            int i10 = i9 - i7;
            byte[] bArr2 = this.f36836d;
            int length = bArr2.length;
            int i11 = this.f36837e;
            if (length < i11 + i10) {
                this.f36836d = Arrays.copyOf(bArr2, (i11 + i10) * 2);
            }
            System.arraycopy(bArr, i7, this.f36836d, this.f36837e, i10);
            this.f36837e += i10;
        }
    }

    public final boolean b(int i7) {
        if (!this.f36834b) {
            return false;
        }
        this.f36837e -= i7;
        this.f36834b = false;
        this.f36835c = true;
        return true;
    }

    public final void c() {
        this.f36834b = false;
        this.f36835c = false;
    }

    public final void d(int i7) {
        A0.b.g(!this.f36834b);
        boolean z3 = i7 == this.f36833a;
        this.f36834b = z3;
        if (z3) {
            this.f36837e = 3;
            this.f36835c = false;
        }
    }
}
