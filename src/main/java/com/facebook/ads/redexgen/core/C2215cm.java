package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2215cm extends LinearLayout {
    public static final int A04 = (int) (AbstractC1952Wl.A02 * 32.0f);
    public static final int A05 = (int) (AbstractC1952Wl.A02 * 8.0f);
    public TextView A00;
    public TextView A01;
    public C2063aK A02;
    public final C2249dL A03;

    public C2215cm(C2249dL c2249dL) {
        super(c2249dL);
        this.A03 = c2249dL;
        A00(c2249dL);
    }

    private final void A00(C2249dL c2249dL) {
        setGravity(16);
        this.A02 = new C2063aK(c2249dL);
        this.A02.setFullCircleCorners(true);
        LinearLayout.LayoutParams pageImageViewParams = new LinearLayout.LayoutParams(A04, A04);
        pageImageViewParams.setMargins(0, 0, A05, 0);
        addView(this.A02, pageImageViewParams);
        LinearLayout pageInfoView = new LinearLayout(c2249dL);
        pageInfoView.setOrientation(1);
        this.A00 = new TextView(c2249dL);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        XP.A0W(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        this.A01 = new TextView(c2249dL);
        XP.A0W(this.A01, false, 14);
        pageInfoView.addView(this.A00);
        pageInfoView.addView(this.A01);
        addView(pageInfoView, layoutParams);
    }

    public final void A01() {
        this.A02.setImageBitmap(null);
        this.A00.setText("");
        this.A01.setText("");
    }

    public final void A02(int i7, int i9) {
        this.A00.setTextColor(i7);
        this.A01.setTextColor(i9);
    }

    public void setPageDetails(N9 n92) {
        KZ kz = new KZ(this.A02, this.A03);
        kz.A05(A04, A04);
        kz.A07(n92.A01());
        this.A00.setText(n92.A02());
        this.A01.setText(n92.A03());
    }
}
