package Cb;

import Eb.C0452y;
import J9.q;
import J9.s;
import J9.u;
import J9.x;
import K9.AbstractC0520d;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public class i implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1087a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1089c;

    public i(byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f1089c = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1087a) {
            case 0:
                if (this.f1088b > 0) {
                }
                break;
            case 1:
                if (this.f1088b < ((byte[]) this.f1089c).length) {
                }
                break;
            case 2:
                if (this.f1088b < ((int[]) this.f1089c).length) {
                }
                break;
            case 3:
                if (this.f1088b < ((long[]) this.f1089c).length) {
                }
                break;
            case 4:
                if (this.f1088b < ((short[]) this.f1089c).length) {
                }
                break;
            default:
                if (this.f1088b < ((AbstractC0520d) this.f1089c).b()) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1087a) {
            case 0:
                C0452y c0452y = (C0452y) this.f1089c;
                int i7 = this.f1088b;
                this.f1088b = i7 - 1;
                return c0452y.f2479e[c0452y.f2477c - i7];
            case 1:
                int i9 = this.f1088b;
                byte[] bArr = (byte[]) this.f1089c;
                if (i9 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f1088b));
                }
                this.f1088b = i9 + 1;
                return new q(bArr[i9]);
            case 2:
                int i10 = this.f1088b;
                int[] iArr = (int[]) this.f1089c;
                if (i10 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f1088b));
                }
                this.f1088b = i10 + 1;
                return new s(iArr[i10]);
            case 3:
                int i11 = this.f1088b;
                long[] jArr = (long[]) this.f1089c;
                if (i11 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f1088b));
                }
                this.f1088b = i11 + 1;
                return new u(jArr[i11]);
            case 4:
                int i12 = this.f1088b;
                short[] sArr = (short[]) this.f1089c;
                if (i12 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f1088b));
                }
                this.f1088b = i12 + 1;
                return new x(sArr[i12]);
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i13 = this.f1088b;
                this.f1088b = i13 + 1;
                return ((AbstractC0520d) this.f1089c).get(i13);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1087a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public i(int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f1089c = array;
    }

    public i(long[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f1089c = array;
    }

    public i(short[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f1089c = array;
    }

    public i(AbstractC0520d abstractC0520d) {
        this.f1089c = abstractC0520d;
    }

    public i(C0452y c0452y) {
        this.f1089c = c0452y;
        this.f1088b = c0452y.f2477c;
    }
}
