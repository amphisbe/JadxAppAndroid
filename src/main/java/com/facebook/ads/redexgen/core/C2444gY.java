package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2444gY extends C1744Og {
    @Override // com.facebook.ads.redexgen.core.C1744Og
    public final View.AccessibilityDelegate A00(AbstractC1745Oh abstractC1745Oh) {
        return new C1742Oe(this, abstractC1745Oh);
    }

    @Override // com.facebook.ads.redexgen.core.C1744Og
    public final PU A01(View.AccessibilityDelegate accessibilityDelegate, View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = accessibilityDelegate.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new PU(accessibilityNodeProvider);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.C1744Og
    public final boolean A02(View.AccessibilityDelegate accessibilityDelegate, View view, int i7, Bundle bundle) {
        return accessibilityDelegate.performAccessibilityAction(view, i7, bundle);
    }
}
