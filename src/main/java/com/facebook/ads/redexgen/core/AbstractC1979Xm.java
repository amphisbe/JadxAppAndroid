package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1979Xm extends LinearLayout {
    public static int A00 = (int) (AbstractC1952Wl.A02 * 56.0f);
    public static int A01 = (int) (AbstractC1952Wl.A02 * 56.0f);

    public abstract void A06();

    public abstract void A07();

    public abstract void A08();

    public abstract void A09(float f5, int i7);

    public abstract void A0A(C1712My c1712My, boolean z3);

    public abstract boolean A0B();

    public abstract int getToolbarActionMode();

    public abstract int getToolbarHeight();

    public abstract InterfaceC1978Xl getToolbarListener();

    public abstract void setAdReportingVisible(boolean z3);

    public abstract void setCTAClickListener(View.OnClickListener onClickListener);

    public abstract void setCTAClickListener(KE ke);

    public abstract void setFullscreen(boolean z3);

    public abstract void setPageDetails(N9 n92, String str, int i7, NF nf);

    public abstract void setPageDetailsVisible(boolean z3);

    public abstract void setProgress(float f5);

    public abstract void setProgressClickListener(View.OnClickListener onClickListener);

    public abstract void setProgressImage(XX xx);

    public abstract void setProgressImmediate(float f5);

    public abstract void setProgressSpinnerInvisible(boolean z3);

    public abstract void setToolbarActionMessage(String str);

    public abstract void setToolbarActionMode(int i7);

    public abstract void setToolbarListener(InterfaceC1978Xl interfaceC1978Xl);

    public AbstractC1979Xm(Context context) {
        super(context);
    }
}
