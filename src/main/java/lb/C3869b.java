package lb;

import K9.B;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: lb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3869b implements i, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f34229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34230c;

    public C3869b(i sequence, int i7, int i9) {
        this.f34228a = i9;
        switch (i9) {
            case 1:
                Intrinsics.checkNotNullParameter(sequence, "sequence");
                this.f34229b = sequence;
                this.f34230c = i7;
                if (i7 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i7 + '.').toString());
            default:
                Intrinsics.checkNotNullParameter(sequence, "sequence");
                this.f34229b = sequence;
                this.f34230c = i7;
                if (i7 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i7 + '.').toString());
        }
    }

    @Override // lb.c
    public final i a(int i7) {
        switch (this.f34228a) {
            case 0:
                int i9 = this.f34230c + i7;
                return i9 < 0 ? new C3869b(this, i7, 0) : new C3869b(this.f34229b, i9, 0);
            default:
                int i10 = this.f34230c;
                return i7 >= i10 ? d.f34231a : new o(this.f34229b, i7, i10);
        }
    }

    @Override // lb.c
    public final i b(int i7) {
        switch (this.f34228a) {
            case 0:
                int i9 = this.f34230c;
                int i10 = i9 + i7;
                return i10 < 0 ? new C3869b(this, i7, 1) : new o(this.f34229b, i9, i10);
            default:
                return i7 >= this.f34230c ? this : new C3869b(this.f34229b, i7, 1);
        }
    }

    @Override // lb.i
    public final Iterator iterator() {
        switch (this.f34228a) {
            case 0:
                return new B(this);
            default:
                return new B(this, (byte) 0);
        }
    }
}
