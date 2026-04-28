package db;

import Za.U;
import java.util.ArrayList;

/* JADX INFO: renamed from: db.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3326a extends ArrayList implements f {
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof U) {
            return super.contains((U) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof U) {
            return super.indexOf((U) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof U) {
            return super.lastIndexOf((U) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof U) {
            return super.remove((U) obj);
        }
        return false;
    }
}
