package dc;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f31187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E f31192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E f31193g;

    public E() {
        this.f31187a = new byte[8192];
        this.f31191e = true;
        this.f31190d = false;
    }

    public final E a() {
        E e2 = this.f31192f;
        if (e2 == this) {
            e2 = null;
        }
        E e10 = this.f31193g;
        Intrinsics.checkNotNull(e10);
        e10.f31192f = this.f31192f;
        E e11 = this.f31192f;
        Intrinsics.checkNotNull(e11);
        e11.f31193g = this.f31193g;
        this.f31192f = null;
        this.f31193g = null;
        return e2;
    }

    public final void b(E segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.f31193g = this;
        segment.f31192f = this.f31192f;
        E e2 = this.f31192f;
        Intrinsics.checkNotNull(e2);
        e2.f31193g = segment;
        this.f31192f = segment;
    }

    public final E c() {
        this.f31190d = true;
        return new E(this.f31187a, this.f31188b, this.f31189c, true);
    }

    public final void d(E sink, int i7) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.f31191e) {
            throw new IllegalStateException("only owner can write");
        }
        int i9 = sink.f31189c;
        int i10 = i9 + i7;
        byte[] bArr = sink.f31187a;
        if (i10 > 8192) {
            if (sink.f31190d) {
                throw new IllegalArgumentException();
            }
            int i11 = sink.f31188b;
            if (i10 - i11 > 8192) {
                throw new IllegalArgumentException();
            }
            Yb.d.K(bArr, 0, i11, bArr, i9);
            sink.f31189c -= sink.f31188b;
            sink.f31188b = 0;
        }
        int i12 = sink.f31189c;
        int i13 = this.f31188b;
        Yb.d.K(this.f31187a, i12, i13, bArr, i13 + i7);
        sink.f31189c += i7;
        this.f31188b += i7;
    }

    public E(byte[] data, int i7, int i9, boolean z3) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f31187a = data;
        this.f31188b = i7;
        this.f31189c = i9;
        this.f31190d = z3;
        this.f31191e = false;
    }
}
