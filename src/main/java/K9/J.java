package K9;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractC0520d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4864a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4865b;

    public J(List delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f4865b = delegate;
    }

    @Override // K9.AbstractC0520d
    public final int b() {
        switch (this.f4864a) {
            case 0:
                return ((List) this.f4865b).size();
            default:
                return ((mb.f) this.f4865b).f34542a.groupCount() + 1;
        }
    }

    @Override // K9.AbstractC0520d, java.util.List, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f4864a) {
            case 1:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i7) {
        switch (this.f4864a) {
            case 0:
                return ((List) this.f4865b).get(s.r0(i7, this));
            default:
                String strGroup = ((mb.f) this.f4865b).f34542a.group(i7);
                return strGroup == null ? "" : strGroup;
        }
    }

    @Override // K9.AbstractC0520d, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f4864a) {
            case 1:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // K9.AbstractC0520d, java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        switch (this.f4864a) {
            case 0:
                return new I(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // K9.AbstractC0520d, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f4864a) {
            case 1:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // K9.AbstractC0520d, java.util.List
    public ListIterator listIterator() {
        switch (this.f4864a) {
            case 0:
                return new I(this, 0);
            default:
                return super.listIterator();
        }
    }

    public J(mb.f fVar) {
        this.f4865b = fVar;
    }

    @Override // K9.AbstractC0520d, java.util.List
    public ListIterator listIterator(int i7) {
        switch (this.f4864a) {
            case 0:
                return new I(this, i7);
            default:
                return super.listIterator(i7);
        }
    }
}
