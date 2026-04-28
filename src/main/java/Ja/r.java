package Ja;

import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends AbstractList implements RandomAccess, s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J f4566b = new J(new r());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4567a;

    public r() {
        this.f4567a = new ArrayList();
    }

    @Override // Ja.s
    public final void a(u uVar) {
        this.f4567a.add(uVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        this.f4567a.add(i7, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f4567a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f4567a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        String str;
        ArrayList arrayList = this.f4567a;
        Object obj = arrayList.get(i7);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0498e) {
            AbstractC0498e abstractC0498e = (AbstractC0498e) obj;
            str = abstractC0498e.q();
            if (abstractC0498e.k()) {
                arrayList.set(i7, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = AbstractC0509p.f4564a;
            try {
                str = new String(bArr, "UTF-8");
                if (D.c(bArr, 0, bArr.length) == 0) {
                    arrayList.set(i7, str);
                }
            } catch (UnsupportedEncodingException e2) {
                throw new RuntimeException("UTF-8 not supported?", e2);
            }
        }
        return str;
    }

    @Override // Ja.s
    public final AbstractC0498e getByteString(int i7) {
        AbstractC0498e uVar;
        ArrayList arrayList = this.f4567a;
        Object obj = arrayList.get(i7);
        if (obj instanceof AbstractC0498e) {
            uVar = (AbstractC0498e) obj;
        } else if (obj instanceof String) {
            try {
                uVar = new u(((String) obj).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                throw new RuntimeException("UTF-8 not supported?", e2);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            uVar = new u(bArr2);
        }
        if (uVar != obj) {
            arrayList.set(i7, uVar);
        }
        return uVar;
    }

    @Override // Ja.s
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f4567a);
    }

    @Override // Ja.s
    public final J getUnmodifiableView() {
        return new J(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i7) {
        Object objRemove = this.f4567a.remove(i7);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof AbstractC0498e) {
            return ((AbstractC0498e) objRemove).q();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = AbstractC0509p.f4564a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("UTF-8 not supported?", e2);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        Object obj2 = this.f4567a.set(i7, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC0498e) {
            return ((AbstractC0498e) obj2).q();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = AbstractC0509p.f4564a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("UTF-8 not supported?", e2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4567a.size();
    }

    public r(s sVar) {
        this.f4567a = new ArrayList(sVar.size());
        addAll(sVar);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        if (collection instanceof s) {
            collection = ((s) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f4567a.addAll(i7, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
