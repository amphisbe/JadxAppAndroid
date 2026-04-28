package p0;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import q0.C4234a;

/* JADX INFO: renamed from: p0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4183l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35787a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4186o f35788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4186o f35789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4186o f35790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35792f;

    public C4183l(C4186o c4186o) {
        this.f35788b = c4186o;
        this.f35789c = c4186o;
    }

    public final int a(int i7) {
        SparseArray sparseArray = this.f35789c.f35805a;
        C4186o c4186o = sparseArray == null ? null : (C4186o) sparseArray.get(i7);
        int i9 = 1;
        int i10 = 2;
        if (this.f35787a == 2) {
            if (c4186o != null) {
                this.f35789c = c4186o;
                this.f35792f++;
            } else if (i7 == 65038) {
                b();
            } else if (i7 != 65039) {
                C4186o c4186o2 = this.f35789c;
                if (c4186o2.f35806b != null) {
                    i10 = 3;
                    if (this.f35792f != 1) {
                        this.f35790d = c4186o2;
                        b();
                    } else if (c()) {
                        this.f35790d = this.f35789c;
                        b();
                    } else {
                        b();
                    }
                } else {
                    b();
                }
            }
            i9 = i10;
        } else if (c4186o == null) {
            b();
        } else {
            this.f35787a = 2;
            this.f35789c = c4186o;
            this.f35792f = 1;
            i9 = i10;
        }
        this.f35791e = i7;
        return i9;
    }

    public final void b() {
        this.f35787a = 1;
        this.f35789c = this.f35788b;
        this.f35792f = 0;
    }

    public final boolean c() {
        C4234a c4234aC = this.f35789c.f35806b.c();
        int iA = c4234aC.a(6);
        return !(iA == 0 || ((ByteBuffer) c4234aC.f5383d).get(iA + c4234aC.f5380a) == 0) || this.f35791e == 65039;
    }
}
