package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Mn extends AbstractC2040Zv {
    public final TextView A00;
    public final TextView A01;
    public static final int A02 = (int) (AbstractC1952Wl.A02 * 36.0f);
    public static final int A05 = (int) (AbstractC1952Wl.A02 * 4.0f);
    public static final int A03 = (int) (AbstractC1952Wl.A02 * 8.0f);
    public static final int A04 = (int) (AbstractC1952Wl.A02 * 4.0f);

    public Mn(C2249dL c2249dL, int i7, C1712My c1712My, boolean z3, String str, US us, InterfaceC1980Xn interfaceC1980Xn, C2322eX c2322eX, XH xh, N3 n32) {
        super(c2249dL, null, i7, c1712My, z3, str, us, interfaceC1980Xn, c2322eX, xh, n32, false, "");
        setOrientation(0);
        setPadding(A05, A05, A05, A05);
        this.A01 = A01(-16448251, 13, true);
        this.A00 = A01(-10131605, 12, false);
        this.A06.addView(A00(i7), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        addView(this.A06, layoutParams);
        this.A08.setPadding(A03, 0, A03, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, A02);
        layoutParams2.gravity = 17;
        addView(this.A08, layoutParams2);
    }

    private LinearLayout A00(int i7) {
        LinearLayout linearLayout = new LinearLayout(this.A07);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04, 0, A04, 0);
        linearLayout.addView(this.A01, AbstractC2040Zv.A0B);
        linearLayout.addView(this.A00, AbstractC2040Zv.A0B);
        LinearLayout linearLayout2 = new LinearLayout(this.A07);
        linearLayout2.setOrientation(0);
        linearLayout2.addView(this.A09, new LinearLayout.LayoutParams(i7, i7));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        linearLayout2.addView(linearLayout, layoutParams);
        return linearLayout2;
    }

    private TextView A01(int i7, int i9, boolean z3) {
        TextView textView = new TextView(this.A07);
        textView.setTextColor(i7);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        XP.A0W(textView, z3, i9);
        return textView;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2040Zv
    public final void A0g() {
        super.A0g();
        setOnClickListener(this.A05);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2040Zv
    public final void A0h(int i7) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2040Zv
    public void setInfo(C1710Mw c1710Mw, C1713Mz c1713Mz, String str, String str2, InterfaceC1962Wv interfaceC1962Wv, InterfaceC2049a4 interfaceC2049a4) {
        super.setInfo(c1710Mw, c1713Mz, str, str2, interfaceC1962Wv, interfaceC2049a4);
        this.A01.setText(c1710Mw.A0F());
        this.A00.setText(c1710Mw.A0E());
        if (TextUtils.isEmpty(c1713Mz.A04())) {
            XP.A0F(this.A08);
        }
    }
}
