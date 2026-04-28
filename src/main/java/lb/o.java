package lb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements i, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f34259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34261c;

    public o(i sequence, int i7, int i9) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f34259a = sequence;
        this.f34260b = i7;
        this.f34261c = i9;
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "startIndex should be non-negative, but is ").toString());
        }
        if (i9 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i9, "endIndex should be non-negative, but is ").toString());
        }
        if (i9 < i7) {
            throw new IllegalArgumentException(Z1.a.e(i9, i7, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // lb.c
    public final i a(int i7) {
        int i9 = this.f34261c;
        int i10 = this.f34260b;
        if (i7 >= i9 - i10) {
            return d.f34231a;
        }
        return new o(this.f34259a, i10 + i7, i9);
    }

    @Override // lb.c
    public final i b(int i7) {
        int i9 = this.f34261c;
        int i10 = this.f34260b;
        if (i7 >= i9 - i10) {
            return this;
        }
        return new o(this.f34259a, i10, i7 + i10);
    }

    @Override // lb.i
    public final Iterator iterator() {
        return new h(this);
    }
}
