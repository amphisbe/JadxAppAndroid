package c7;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f12193b;

    public /* synthetic */ j(l lVar, int i7) {
        this.f12192a = i7;
        this.f12193b = lVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f12192a) {
            case 0:
                this.f12193b.clear();
                break;
            default:
                this.f12193b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        k kVarA;
        switch (this.f12192a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                l lVar = this.f12193b;
                lVar.getClass();
                Object key = entry.getKey();
                k kVar = null;
                if (key != null) {
                    try {
                        kVarA = lVar.a(key, false);
                    } catch (ClassCastException unused) {
                        kVarA = null;
                    }
                    break;
                } else {
                    kVarA = null;
                }
                if (kVarA != null && Objects.equals(kVarA.f12201h, entry.getValue())) {
                    kVar = kVarA;
                }
                return kVar != null;
            default:
                return this.f12193b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f12192a) {
            case 0:
                return new i(this.f12193b, 0);
            default:
                return new i(this.f12193b, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        k kVarA;
        switch (this.f12192a) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    l lVar = this.f12193b;
                    lVar.getClass();
                    Object key = entry.getKey();
                    k kVar = null;
                    if (key != null) {
                        try {
                            kVarA = lVar.a(key, false);
                        } catch (ClassCastException unused) {
                            kVarA = null;
                        }
                    } else {
                        kVarA = null;
                    }
                    if (kVarA != null && Objects.equals(kVarA.f12201h, entry.getValue())) {
                        kVar = kVarA;
                    }
                    if (kVar != null) {
                        lVar.d(kVar, true);
                        break;
                    }
                    break;
                }
                break;
            default:
                l lVar2 = this.f12193b;
                lVar2.getClass();
                k kVarA2 = null;
                if (obj != null) {
                    try {
                        kVarA2 = lVar2.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (kVarA2 != null) {
                    lVar2.d(kVarA2, true);
                }
                if (kVarA2 != null) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f12192a) {
        }
        return this.f12193b.f12207d;
    }
}
