package h6;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: h6.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3616m extends C3608e implements ListIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3617n f32729e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3616m(C3617n c3617n) {
        super(c3617n);
        this.f32729e = c3617n;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C3617n c3617n = this.f32729e;
        boolean zIsEmpty = c3617n.isEmpty();
        b().add(obj);
        c3617n.f32736f.f32741e++;
        if (zIsEmpty) {
            c3617n.b();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f32708b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3616m(C3617n c3617n, int i7) {
        super(c3617n, ((List) c3617n.f32732b).listIterator(i7));
        this.f32729e = c3617n;
    }
}
