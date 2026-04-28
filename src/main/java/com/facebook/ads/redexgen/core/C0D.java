package com.facebook.ads.redexgen.core;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0D extends C0M {
    @Override // com.facebook.ads.redexgen.core.PO
    public final Object A00(int i7, int i9, int i10, int i11, boolean z3, boolean z7) {
        return AccessibilityNodeInfo.CollectionItemInfo.obtain(i7, i9, i10, i11, z3, z7);
    }

    @Override // com.facebook.ads.redexgen.core.PO
    public final Object A01(int i7, int i9, boolean z3, int i10) {
        return AccessibilityNodeInfo.CollectionInfo.obtain(i7, i9, z3, i10);
    }
}
