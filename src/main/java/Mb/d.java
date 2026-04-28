package mb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f34537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34541e;

    public d(CharSequence string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f34537a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i7;
        int i9;
        int i10 = this.f34538b;
        if (i10 != 0) {
            return i10 == 1;
        }
        if (this.f34541e < 0) {
            this.f34538b = 2;
            return false;
        }
        CharSequence charSequence = this.f34537a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i11 = this.f34539c; i11 < length2; i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i7 = (cCharAt == '\r' && (i9 = i11 + 1) < charSequence.length() && charSequence.charAt(i9) == '\n') ? 2 : 1;
                length = i11;
                this.f34538b = 1;
                this.f34541e = i7;
                this.f34540d = length;
                return true;
            }
        }
        i7 = -1;
        this.f34538b = 1;
        this.f34541e = i7;
        this.f34540d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f34538b = 0;
        int i7 = this.f34540d;
        int i9 = this.f34539c;
        this.f34539c = this.f34541e + i7;
        return this.f34537a.subSequence(i9, i7).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
