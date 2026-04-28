package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1633Jw extends AbstractC2083ae implements Wf {
    public static byte[] A0B;
    public static String[] A0C = {"OqBcBxPX2ZziMc2IT6MCTLtQAfN", "zbHyi1ztTRv4YAmmT0P0cBLwkAbgbibY", "SGCBgG4YDDdHsd7wreTLkUhlfmq", "6SoBxKZAX5xZewPuDXqUB5F5Zi6ZkxRk", "Ec2XCBDA1LqSXAKcLbhR3N0Z6X2H9u1y", "7uWZE4LuLIesc8VJARyN", "MrB", "uRKWJ0Ox"};
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public static final int A0M;
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public C1635Jy A00;
    public D9 A01;
    public C1444Co A02;
    public CU A03;
    public final Handler A04;
    public final AbstractC2524hy A05;
    public final C1703Mp A06;
    public final InterfaceC1980Xn A07;
    public final AbstractC2040Zv A08;
    public final C1948Wh A09;
    public final AtomicBoolean A0A;

    public static String A0L(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0M() {
        A0B = new byte[]{-117, -96, -104, -104, -104, -104, -104, -104, -104, 60, 72, 70, 7, 63, 58, 60, 62, 59, 72, 72, 68, 7, 58, 61, 76, 7, 66, 71, 77, 62, 75, 76, 77, 66, 77, 66, 58, 69, 7, 60, 69, 66, 60, 68, 62, 61, 64, 76, 74, 11, 67, 62, 64, 66, 63, 76, 76, 72, 11, 62, 65, 80, 11, 70, 75, 81, 66, 79, 80, 81, 70, 81, 70, 62, 73, 11, 67, 70, 75, 70, 80, 69, 60, 62, 64, 81, 70, 83, 70, 81, 86, 23, 10, 28, 6, 23, 9, 10, 9, 4, 27, 14, 9, 10, 20};
    }

    public abstract AbstractC2040Zv A1P(C2087ai c2087ai, C1703Mp c1703Mp, String str);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A1T() {
        LinearLayout linearLayout = new LinearLayout(super.A06.A06());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(super.A06.A06());
        textView.setText(super.A06.A05().A18());
        textView.setTextColor(-1);
        XP.A0W(textView, true, 24);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(AbstractC2083ae.A0F, 0, AbstractC2083ae.A0F, AbstractC2083ae.A0A);
        textView.setGravity(1);
        textView.setLayoutParams(layoutParams2);
        C2063aK c2063aK = new C2063aK(super.A06.A06());
        c2063aK.setRadius(15);
        XP.A0K(c2063aK, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(A0G, A0G);
        layoutParams3.gravity = 17;
        c2063aK.setLayoutParams(layoutParams3);
        new KZ(c2063aK, super.A06.A06()).A05(A0G, A0G).A07(super.A06.A05().A23().A01());
        TextView textView2 = new TextView(super.A06.A06());
        textView2.setText(String.format(Locale.US, super.A06.A05().A19(), super.A06.A05().A20().A0I().A0F()));
        textView2.setTextColor(-1);
        XP.A0W(textView2, false, 17);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(AbstractC2083ae.A0D, AbstractC2083ae.A0A, AbstractC2083ae.A0D, 0);
        textView2.setGravity(1);
        textView2.setLayoutParams(layoutParams4);
        linearLayout.addView(textView);
        linearLayout.addView(c2063aK);
        linearLayout.addView(textView2);
        addView(linearLayout);
        addView(A0I());
        if (this.A05.A2H() && this.A05.A2I()) {
            addView(A00(super.A06.A06(), super.A06.A05(), super.A06.A08(), Z5.A05, super.A06.A0D(), this.A04));
        }
    }

    static {
        A0M();
        A0J = (int) (AbstractC1952Wl.A02 * 48.0f);
        A0I = (int) (AbstractC1952Wl.A02 * 80.0f);
        A0G = (int) (AbstractC1952Wl.A02 * 120.0f);
        A0H = (int) (AbstractC1952Wl.A02 * 128.0f);
        A0O = (int) (AbstractC1952Wl.A02 * 16.0f);
        A0D = (int) (AbstractC1952Wl.A02 * 4.0f);
        A0N = (int) (AbstractC1952Wl.A02 * 44.0f);
        A0L = (int) (AbstractC1952Wl.A02 * 8.0f);
        A0M = (int) (AbstractC1952Wl.A02 * 12.0f);
        A0Q = (int) (AbstractC1952Wl.A02 * 12.0f);
        A0P = (int) (AbstractC1952Wl.A02 * 26.0f);
        A0K = (int) (AbstractC1952Wl.A02 * 10.0f);
        A0E = OP.A02(-1, 77);
        A0F = OP.A02(A0E, 90);
    }

    public AbstractC1633Jw(C2087ai c2087ai, boolean z3) {
        super(c2087ai, z3);
        this.A04 = new Handler(Looper.getMainLooper());
        this.A0A = new AtomicBoolean(false);
        this.A05 = c2087ai.A05();
        this.A09 = C1948Wh.A00(c2087ai.A06(), this.A05, this);
        this.A06 = this.A05.A20();
        this.A08 = A0J(c2087ai);
        if (this.A05.A1m()) {
            this.A08.setVisibility(8);
        }
        if (this.A05.A1m() && !getAdDataBundle().A20().A0K().A03()) {
            this.A00 = A0K(c2087ai);
        }
        AbstractC1979Xm abstractC1979XmA0C = c2087ai.A0C();
        this.A07 = c2087ai.A0D();
        if (abstractC1979XmA0C != null) {
            abstractC1979XmA0C.setLayoutParams(new RelativeLayout.LayoutParams(-1, abstractC1979XmA0C.getToolbarHeight()));
            abstractC1979XmA0C.setPageDetailsVisible(false);
        }
    }

    private ImageView A0I() {
        ImageView imageView = new ImageView(super.A06.A06());
        imageView.setImageBitmap(Bitmap.createScaledBitmap(XY.A01(XX.NAV_CROSS), AbstractC2083ae.A0C, AbstractC2083ae.A0C, true));
        imageView.setColorFilter(-1);
        GradientDrawable circleBackground = new GradientDrawable();
        circleBackground.setShape(1);
        circleBackground.setColor(Color.parseColor(A0L(0, 9, 6)));
        imageView.setBackground(circleBackground);
        imageView.setPadding(A0K, A0K, A0K, A0K);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.aZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.A00.A1V(view);
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, AbstractC2083ae.A0G, AbstractC2083ae.A0A, 0);
        layoutParams.addRule(11);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    private AbstractC2040Zv A0J(C2087ai c2087ai) {
        String clickEvent;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (this.A05.A1m()) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        layoutParams.addRule(12);
        if (c2087ai.A05().A0v().equals(A0L(91, 14, 67))) {
            clickEvent = EnumC2271dh.A04.A03();
        } else {
            clickEvent = A0L(9, 37, 119);
        }
        AbstractC2040Zv abstractC2040ZvA1P = A1P(c2087ai, this.A06, clickEvent);
        abstractC2040ZvA1P.getCTAButton().getCtaActionHelper().A08(this.A05);
        abstractC2040ZvA1P.getCTAButton().setCreativeAsCtaLoggingHelper(this.A09);
        this.A03 = new CU(abstractC2040ZvA1P, 400, 100, 0);
        XP.A0I(abstractC2040ZvA1P);
        abstractC2040ZvA1P.A0h(c2087ai.A00());
        if (U7.A17(c2087ai.A06())) {
            abstractC2040ZvA1P.A0g();
            if (c2087ai.A0C() != null) {
                c2087ai.A0C().setCTAClickListener(getCtaButton());
            }
        }
        addView(abstractC2040ZvA1P, layoutParams);
        abstractC2040ZvA1P.getCTAButton().A0F(this.A05, c2087ai.A0C());
        return abstractC2040ZvA1P;
    }

    private C1635Jy A0K(C2087ai c2087ai) {
        String strA0L;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (c2087ai.A05().A0v().equals(A0L(91, 14, 67))) {
            EnumC2271dh enumC2271dh = EnumC2271dh.A04;
            String[] strArr = A0C;
            if (strArr[0].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0C[6] = "";
            strA0L = enumC2271dh.A03();
        } else {
            strA0L = A0L(9, 37, 119);
        }
        C1635Jy c1635JyA1Q = A1Q(c2087ai, this.A06, strA0L);
        if (c1635JyA1Q == null) {
            return null;
        }
        c1635JyA1Q.getCTAButton().getCtaActionHelper().A08(this.A05);
        c1635JyA1Q.getCTAButton().setCreativeAsCtaLoggingHelper(this.A09);
        XP.A0I(c1635JyA1Q);
        c1635JyA1Q.A0h(c2087ai.A00());
        if (U7.A17(c2087ai.A06())) {
            c1635JyA1Q.A0g();
            if (c2087ai.A0C() != null) {
                c2087ai.A0C().setCTAClickListener(getCtaButton());
            }
            if (c2087ai.A0B() != null) {
                c2087ai.A0B().setCTAClickListener(getCtaButton());
            }
        }
        c1635JyA1Q.setLayoutParams(layoutParams);
        c1635JyA1Q.getCTAButton().A0F(this.A05, c2087ai.A0C());
        return c1635JyA1Q;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2083ae
    public void A1B() {
        super.A1B();
        this.A04.removeCallbacksAndMessages(null);
        if (this.A05 != null && this.A05.A20().A0L() != null) {
            WX.A06(super.A06.A06().A02(), this.A05.A20().A0L());
        }
        this.A09.A03();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2083ae
    public void A1G(C1703Mp c1703Mp, String str, double d9, Bundle bundle) {
        super.A1G(c1703Mp, str, d9, bundle);
        this.A08.setInfo(c1703Mp.A0I(), c1703Mp.A0J(), str, this.A05.A23().A01(), super.A06.A09(), null);
        if (this.A00 != null) {
            this.A00.setInfo(c1703Mp.A0I(), c1703Mp.A0J(), str, this.A05.A23().A01(), super.A06.A09(), null);
        }
    }

    public final int A1O(AbstractC1979Xm abstractC1979Xm) {
        return abstractC1979Xm == null ? AbstractC1979Xm.A00 : abstractC1979Xm.getToolbarHeight();
    }

    public C1635Jy A1Q(C2087ai c2087ai, C1703Mp c1703Mp, String str) {
        return null;
    }

    public void A1R() {
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout != null) {
            this.A01 = new D9(true, false);
            if (this.A02 != null) {
                this.A01.A0L(this.A02);
            }
            C1712My c1712MyA01 = this.A05.A1z().A01();
            this.A01.A0L(new CY(getAdDetailsView().getCTAButton(), 300, -1, c1712MyA01.A0A(true)));
            Drawable startDrawable = XP.A08(A0E, A0F, A0D);
            this.A01.A0L(new C1445Cp(getAdDetailsView().getCTAButton(), 300, startDrawable, XP.A05(c1712MyA01.A09(true), A0D)));
            this.A01.A0L(new CZ(expandableLayout, 150, false));
            this.A01.A0K(2300);
        }
    }

    public final void A1S() {
        LinearLayout linearLayout = new LinearLayout(super.A06.A06());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(super.A06.A06());
        textView.setText(super.A06.A05().A0z());
        textView.setTextColor(-1);
        XP.A0W(textView, false, 15);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(A0O, A0O, A0O, A0O);
        textView.setGravity(1);
        textView.setLayoutParams(layoutParams2);
        C2057aE c2057aE = new C2057aE(super.A06.A06(), 0, -13524404, XX.REWARD_GRANTED_ICON);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(A0J, A0J);
        layoutParams3.gravity = 17;
        c2057aE.setLayoutParams(layoutParams3);
        linearLayout.addView(c2057aE);
        linearLayout.addView(textView);
        addView(linearLayout);
    }

    public final void A1U(int i7, ViewGroup viewGroup, RelativeLayout relativeLayout) {
        if (getAdDetailsView() instanceof KL) {
            if ((getAdDetailsView() instanceof C12815r) || (getAdDetailsView() instanceof C12805q)) {
                XP.A0H(getAdDetailsView());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                if (getResources().getConfiguration().orientation == 2) {
                    layoutParams.addRule(1, relativeLayout.getId());
                    getAdDetailsView().setLayoutParams(layoutParams);
                    viewGroup.addView(getAdDetailsView());
                } else {
                    addView(getAdDetailsView(), layoutParams);
                }
            }
            getAdDetailsView().A0h(i7);
            ((KL) getAdDetailsView()).A0s(viewGroup, relativeLayout, i7);
        }
    }

    public final /* synthetic */ void A1V(View view) {
        this.A07.A4b(A0L(46, 45, 123));
    }

    public AbstractC2524hy getAdDataBundle() {
        return this.A05;
    }

    public CU getAdDetailsAnimation() {
        return this.A03;
    }

    public AbstractC2040Zv getAdDetailsView() {
        return this.A08;
    }

    public C1703Mp getAdInfo() {
        return this.A06;
    }

    public D9 getAnimationPlugin() {
        return this.A01;
    }

    public AbstractC2040Zv getOldEndCardAdDetailsView() {
        if (this.A00 != null && this.A05.A1m() && !this.A05.A20().A0K().A03()) {
            this.A00.A0i();
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2083ae, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A0A.get() && (this.A05.A20().A0K().A02().isEmpty() || this.A05.A20().A0K().A03() || this.A05.A1b())) {
            return;
        }
        getAdDetailsView().A0h(configuration.orientation);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        View expandableLayout;
        super.onLayout(z3, i7, i9, i10, i11);
        if (!this.A05.A20().A0K().A03() && !this.A05.A1b() && !this.A05.A1m() && (expandableLayout = getAdDetailsView().getExpandableLayout()) != null && z3 && this.A02 == null) {
            this.A02 = new C1444Co(expandableLayout, 300, expandableLayout.getHeight(), 0);
            this.A01.A0L(this.A02);
            this.A01.A0J();
        }
    }
}
