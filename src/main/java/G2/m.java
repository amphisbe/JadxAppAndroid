package g2;

import dc.C3337h;
import dc.C3340k;
import dc.InterfaceC3339j;
import java.io.EOFException;
import r6.C4350b;

/* JADX INFO: loaded from: classes.dex */
public final class m extends dc.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3340k f32186b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3337h f32187a;

    static {
        C3340k c3340k = C3340k.f31224d;
        f32186b = C4350b.q("0021F904");
    }

    public m(InterfaceC3339j interfaceC3339j) {
        super(interfaceC3339j);
        this.f32187a = new C3337h();
    }

    public final boolean f(long j) {
        C3337h c3337h = this.f32187a;
        long j9 = c3337h.f31223b;
        if (j9 >= j) {
            return true;
        }
        long j10 = j - j9;
        return super.read(c3337h, j10) == j10;
    }

    @Override // dc.p, dc.J
    public final long read(C3337h c3337h, long j) throws EOFException {
        long j9;
        f(j);
        C3337h c3337h2 = this.f32187a;
        long j10 = -1;
        if (c3337h2.f31223b == 0) {
            return j == 0 ? 0L : -1L;
        }
        long j11 = 0;
        while (true) {
            C3340k c3340k = f32186b;
            long jP = j10;
            while (true) {
                jP = this.f32187a.p(c3340k.f31225a[0], jP + 1, Long.MAX_VALUE);
                if (jP == j10 || (f(c3340k.f31225a.length) && c3337h2.N(jP, c3340k))) {
                    break;
                }
                j10 = -1;
            }
            if (jP == j10) {
                break;
            }
            long j12 = c3337h2.read(c3337h, jP + ((long) 4));
            if (j12 < 0) {
                j12 = 0;
            }
            j11 += j12;
            if (f(5L) && c3337h2.o(4L) == 0) {
                if (((c3337h2.o(1L) & 255) | ((c3337h2.o(2L) & 255) << 8)) < 2) {
                    c3337h.U(c3337h2.o(0L));
                    c3337h.U(10);
                    c3337h.U(0);
                    c3337h2.skip(3L);
                }
            }
            j10 = -1;
        }
        if (j11 < j) {
            long j13 = c3337h2.read(c3337h, j - j11);
            j9 = 0;
            if (j13 < 0) {
                j13 = 0;
            }
            j11 += j13;
        } else {
            j9 = 0;
        }
        if (j11 == j9) {
            return -1L;
        }
        return j11;
    }
}
