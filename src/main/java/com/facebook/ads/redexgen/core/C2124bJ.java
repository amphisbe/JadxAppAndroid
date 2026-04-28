package com.facebook.ads.redexgen.core;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2124bJ extends FrameLayout {
    public final int A00;
    public final RelativeLayout A01;
    public final KE A02;
    public static final int A05 = (int) (AbstractC1952Wl.A02 * 36.0f);
    public static final int A06 = (int) (AbstractC1952Wl.A02 * 36.0f);
    public static final int A03 = (int) (AbstractC1952Wl.A02 * 23.0f);
    public static final int A04 = (int) (AbstractC1952Wl.A02 * 3.0f);
    public static final int A07 = (int) (AbstractC1952Wl.A02 * 4.0f);

    public C2124bJ(C2249dL c2249dL, KE ke, AbstractC2524hy abstractC2524hy, US us, InterfaceC1980Xn interfaceC1980Xn, C2322eX c2322eX, XH xh, C1712My c1712My, InterfaceC2049a4 interfaceC2049a4) {
        super(c2249dL);
        this.A00 = c1712My.A09(true);
        this.A01 = new RelativeLayout(c2249dL);
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        this.A01.setClickable(false);
        A01(c2249dL, abstractC2524hy.A20().A0J().A04());
        if (ke == null) {
            this.A02 = new KE(c2249dL, abstractC2524hy.A0r(), (C1712My) null, us, interfaceC1980Xn, c2322eX, xh, abstractC2524hy.A21());
        } else {
            this.A02 = ke;
        }
        A03();
        this.A02.setCta(abstractC2524hy.A20().A0J(), abstractC2524hy.A25(), new HashMap(), interfaceC2049a4);
        this.A02.setIsInAppBrowser(true);
        FrameLayout.LayoutParams ctaButtonParams = new FrameLayout.LayoutParams(-1, -1);
        addView(this.A02, ctaButtonParams);
    }

    private void A00(C2249dL c2249dL, View view) {
        ImageView imageView = new ImageView(c2249dL);
        imageView.setImageBitmap(XY.A01(XX.MINIMIZE_ARROW));
        imageView.setRotation(180.0f);
        imageView.setClickable(false);
        imageView.setColorFilter(this.A00);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A03, A03);
        imageView.setPadding(A04, A04, A04, A04);
        layoutParams.addRule(2, view.getId());
        layoutParams.addRule(14);
        this.A01.addView(imageView, layoutParams);
    }

    private void A01(C2249dL c2249dL, String str) {
        Button button = new Button(c2249dL);
        XP.A0I(button);
        button.setPadding(A06, 0, A06, 0);
        button.setText(str.toUpperCase(Locale.getDefault()));
        button.setTextSize(14.0f);
        button.setTypeface(Typeface.defaultFromStyle(1));
        XP.A0M(button, this.A00, A07);
        button.setTextColor(-16777216);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A05);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(button, ctaParams);
        A00(c2249dL, button);
    }

    public final ME A02(String str) {
        return this.A02.A0E(str);
    }

    public final void A03() {
        this.A02.setBackgroundColor(0);
        this.A02.setTextColor(0);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(AbstractC2524hy abstractC2524hy, AbstractC1979Xm abstractC1979Xm) {
        this.A02.A0F(abstractC2524hy, abstractC1979Xm);
    }

    public void setCta(C1713Mz c1713Mz, String str, HashMap<String, String> extras, InterfaceC2049a4 interfaceC2049a4) {
        this.A02.setCta(c1713Mz, str, extras, interfaceC2049a4);
    }
}
