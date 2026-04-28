package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class B extends AbstractC0725b implements C, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9738b;

    static {
        new B(10).f9784a = false;
    }

    public B(int i7) {
        this(new ArrayList(i7));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        b();
        this.f9738b.add(i7, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0725b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f9738b.size(), collection);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0725b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.f9738b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final void e(C0729f c0729f) {
        b();
        this.f9738b.add(c0729f);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        String str;
        ArrayList arrayList = this.f9738b;
        Object obj = arrayList.get(i7);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof C0729f) {
            C0729f c0729f = (C0729f) obj;
            c0729f.getClass();
            Charset charset = AbstractC0746x.f9860a;
            if (c0729f.size() == 0) {
                str = "";
            } else {
                str = new String(c0729f.f9802b, c0729f.c(), c0729f.size(), charset);
            }
            int iC = c0729f.c();
            if (t0.f9859a.j(c0729f.f9802b, iC, c0729f.size() + iC) == 0) {
                arrayList.set(i7, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC0746x.f9860a);
            P p7 = t0.f9859a;
            if (t0.f9859a.j(bArr, 0, bArr.length) == 0) {
                arrayList.set(i7, str);
            }
        }
        return str;
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final Object getRaw(int i7) {
        return this.f9738b.get(i7);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f9738b);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final C getUnmodifiableView() {
        return this.f9784a ? new l0(this) : this;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0745w
    public final InterfaceC0745w mutableCopyWithCapacity(int i7) {
        ArrayList arrayList = this.f9738b;
        if (i7 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i7);
        arrayList2.addAll(arrayList);
        return new B(arrayList2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i7) {
        b();
        Object objRemove = this.f9738b.remove(i7);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof C0729f)) {
            return new String((byte[]) objRemove, AbstractC0746x.f9860a);
        }
        C0729f c0729f = (C0729f) objRemove;
        c0729f.getClass();
        Charset charset = AbstractC0746x.f9860a;
        if (c0729f.size() == 0) {
            return "";
        }
        return new String(c0729f.f9802b, c0729f.c(), c0729f.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        b();
        Object obj2 = this.f9738b.set(i7, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof C0729f)) {
            return new String((byte[]) obj2, AbstractC0746x.f9860a);
        }
        C0729f c0729f = (C0729f) obj2;
        c0729f.getClass();
        Charset charset = AbstractC0746x.f9860a;
        if (c0729f.size() == 0) {
            return "";
        }
        return new String(c0729f.f9802b, c0729f.c(), c0729f.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9738b.size();
    }

    public B(ArrayList arrayList) {
        this.f9738b = arrayList;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0725b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        b();
        if (collection instanceof C) {
            collection = ((C) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f9738b.addAll(i7, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
