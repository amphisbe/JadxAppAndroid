package mb;

import aa.C0710f;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: mb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3931b implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34527a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0710f f34530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C3932c f34532f;

    public C3931b(C3932c c3932c) {
        this.f34532f = c3932c;
        int i7 = c3932c.f34534b;
        int length = c3932c.f34533a.length();
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC4549a.e(length, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
        }
        if (i7 < 0) {
            i7 = 0;
        } else if (i7 > length) {
            i7 = length;
        }
        this.f34528b = i7;
        this.f34529c = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.f34529c
            r1 = 0
            if (r0 >= 0) goto Lb
            r7.f34527a = r1
            r0 = 0
            r7.f34530d = r0
            goto L7b
        Lb:
            mb.c r2 = r7.f34532f
            int r3 = r2.f34535c
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L1a
            int r6 = r7.f34531e
            int r6 = r6 + r5
            r7.f34531e = r6
            if (r6 >= r3) goto L22
        L1a:
            java.lang.CharSequence r3 = r2.f34533a
            int r3 = r3.length()
            if (r0 <= r3) goto L34
        L22:
            aa.f r0 = new aa.f
            int r1 = r7.f34528b
            java.lang.CharSequence r2 = r2.f34533a
            int r2 = mb.u.L(r2)
            r0.<init>(r1, r2, r5)
            r7.f34530d = r0
            r7.f34529c = r4
            goto L79
        L34:
            W9.p r0 = r2.f34536d
            java.lang.CharSequence r3 = r2.f34533a
            int r6 = r7.f34529c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r3, r6)
            J9.j r0 = (J9.j) r0
            if (r0 != 0) goto L58
            aa.f r0 = new aa.f
            int r1 = r7.f34528b
            java.lang.CharSequence r2 = r2.f34533a
            int r2 = mb.u.L(r2)
            r0.<init>(r1, r2, r5)
            r7.f34530d = r0
            r7.f34529c = r4
            goto L79
        L58:
            java.lang.Object r2 = r0.f4471a
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f4472b
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.f34528b
            aa.f r3 = S3.b.O(r3, r2)
            r7.f34530d = r3
            int r2 = r2 + r0
            r7.f34528b = r2
            if (r0 != 0) goto L76
            r1 = r5
        L76:
            int r2 = r2 + r1
            r7.f34529c = r2
        L79:
            r7.f34527a = r5
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.C3931b.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f34527a == -1) {
            a();
        }
        return this.f34527a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f34527a == -1) {
            a();
        }
        if (this.f34527a == 0) {
            throw new NoSuchElementException();
        }
        C0710f c0710f = this.f34530d;
        Intrinsics.checkNotNull(c0710f, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f34530d = null;
        this.f34527a = -1;
        return c0710f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
