package aa;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: aa.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C0708d implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9128c;

    public C0708d(int i7, int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f9126a = i7;
        this.f9127b = I4.d.l(i7, i9, i10);
        this.f9128c = i10;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0708d) {
            if (!isEmpty() || !((C0708d) obj).isEmpty()) {
                C0708d c0708d = (C0708d) obj;
                if (this.f9126a != c0708d.f9126a || this.f9127b != c0708d.f9127b || this.f9128c != c0708d.f9128c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f9126a * 31) + this.f9127b) * 31) + this.f9128c;
    }

    public boolean isEmpty() {
        int i7 = this.f9128c;
        int i9 = this.f9127b;
        int i10 = this.f9126a;
        if (i7 > 0) {
            if (i10 <= i9) {
                return false;
            }
        } else if (i10 >= i9) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0709e(this.f9126a, this.f9127b, this.f9128c);
    }

    public String toString() {
        StringBuilder sb2;
        int i7 = this.f9127b;
        int i9 = this.f9126a;
        int i10 = this.f9128c;
        if (i10 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i9);
            sb2.append("..");
            sb2.append(i7);
            sb2.append(" step ");
            sb2.append(i10);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i9);
            sb2.append(" downTo ");
            sb2.append(i7);
            sb2.append(" step ");
            sb2.append(-i10);
        }
        return sb2.toString();
    }
}
