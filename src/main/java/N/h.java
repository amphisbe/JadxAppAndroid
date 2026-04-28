package N;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeInfo.CollectionItemInfo f5842a;

    public h(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
        this.f5842a = collectionItemInfo;
    }

    public static h a(int i7, int i9, int i10, int i11, boolean z3) {
        return new h(AccessibilityNodeInfo.CollectionItemInfo.obtain(i7, i9, i10, i11, false, z3));
    }
}
