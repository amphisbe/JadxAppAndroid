package Q9;

import K9.AbstractC0520d;
import K9.AbstractC0528l;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC0520d implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum[] f6754a;

    public b(Enum[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f6754a = entries;
    }

    private final Object writeReplace() {
        return new c(this.f6754a);
    }

    @Override // K9.AbstractC0520d
    public final int b() {
        return this.f6754a.length;
    }

    @Override // K9.AbstractC0520d, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        return ((Enum) AbstractC0528l.w0(element.ordinal(), this.f6754a)) == element;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        Enum[] enumArr = this.f6754a;
        int length = enumArr.length;
        if (i7 < 0 || i7 >= length) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, length, "index: ", ", size: "));
        }
        return enumArr[i7];
    }

    @Override // K9.AbstractC0520d, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) AbstractC0528l.w0(iOrdinal, this.f6754a)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // K9.AbstractC0520d, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        return indexOf(element);
    }
}
