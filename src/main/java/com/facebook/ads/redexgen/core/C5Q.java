package com.facebook.ads.redexgen.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5Q, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C5Q extends AbstractC1602Ir implements Wf {
    public static byte[] A0L;
    public static String[] A0M = {"XgHadHW09EVAxZ9Csjyh8Iwd", "cGY", "0gnHO0byxZtUV0t5q6", "nitlVKI6s75UlUdu4qHy2TBluRJ6Vnqb", "dqu", "CAnKNEP5j3LNWAO1IgUwk41cBq", "Gj8h5dX0pUMTu0Q6FRM85YsFx7LjGw4a", "ydUjPQqek3X4wwrCfoz9Rz5n"};
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public RelativeLayout A00;
    public YM A01;

    @Nullable
    public InterfaceC2138bX A02;
    public FH A03;
    public C2218cp A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Paint A08;
    public final Path A09;
    public final RectF A0A;
    public final C2249dL A0B;
    public final C1948Wh A0C;
    public final InterfaceC1980Xn A0D;
    public final C2087ai A0E;
    public final DX A0F;
    public final DR A0G;
    public final DP A0H;
    public final DN A0I;
    public final DE A0J;
    public final String A0K;

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i7, i7 + i9);
        int i11 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0M;
            if (strArr[0].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[1] = "5LW";
            strArr2[4] = "hlZ";
            if (i11 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 11);
            i11++;
        }
    }

    public static void A03() {
        A0L = new byte[]{68, 70, 85, 72, 82, 84, 66, 75, 120, 68, 70, 85, 67};
    }

    public abstract void A1V(C2249dL c2249dL);

    static {
        A03();
        A0O = (int) (AbstractC1952Wl.A02 * 1.0f);
        A0P = (int) (AbstractC1952Wl.A02 * 4.0f);
        A0N = (int) (AbstractC1952Wl.A02 * 6.0f);
    }

    public C5Q(C2087ai c2087ai, boolean z3, String str, FH fh) {
        super(c2087ai, z3);
        this.A09 = new Path();
        this.A0A = new RectF();
        this.A0J = new DE() { // from class: com.facebook.ads.redexgen.X.5Y
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC1872Tf
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(DF df) {
                this.A00.A03.A0P().setVolume(this.A00.getVideoView().getVolume());
            }
        };
        this.A0F = new DX() { // from class: com.facebook.ads.redexgen.X.5X
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC1872Tf
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C12153d c12153d) {
                this.A00.A03.A0N().AFc(((Integer) this.A00.getTag(-1593835536)).intValue());
            }
        };
        this.A0H = new DP() { // from class: com.facebook.ads.redexgen.X.5W
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC1872Tf
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(DQ dq) {
                this.A00.A03.A0O().AFo(this.A00);
            }
        };
        this.A0G = new DR() { // from class: com.facebook.ads.redexgen.X.5V
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC1872Tf
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C3Y c3y) {
                this.A00.A03.A0O().AFm(this.A00);
            }
        };
        this.A0I = new DN() { // from class: com.facebook.ads.redexgen.X.5U
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC1872Tf
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(DO r32) {
                this.A00.A07 = true;
                this.A00.A02();
            }
        };
        this.A0D = c2087ai.A0D();
        this.A0E = c2087ai;
        this.A03 = fh;
        this.A0K = str;
        this.A0B = c2087ai.A06();
        this.A0C = C1948Wh.A00(c2087ai.A06(), c2087ai.A05(), this);
        setGravity(17);
        setPadding(A0O, 0, A0O, A0O);
        XP.A0K(this, 0);
        setUpView(this.A0B);
        this.A08 = new Paint();
        this.A08.setColor(-16777216);
        this.A08.setStyle(Paint.Style.FILL);
        this.A08.setAlpha(16);
        this.A08.setAntiAlias(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        if (this.A02 == null) {
            return;
        }
        if ((A1T() && this.A07) || (!A1T() && this.A06)) {
            this.A02.ACO();
        }
    }

    private void A04(View view) {
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        XP.A0I(view);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2083ae
    public boolean A0C() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2083ae
    public final void A1B() {
        super.A1B();
        this.A0C.A03();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2083ae
    public final boolean A1M() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1602Ir
    public final void A1P() {
        if (A1T()) {
            this.A04.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1602Ir
    public final void A1Q() {
        if (A1T()) {
            A1R();
            C2218cp c2218cp = this.A04;
            EnumC2265db enumC2265db = EnumC2265db.A02;
            if (A0M[2].length() == 4) {
                throw new RuntimeException();
            }
            A0M[2] = "GrzUS";
            c2218cp.A05(enumC2265db);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1602Ir
    public final void A1R() {
        float volume = this.A03.A0P().getVolume();
        if (A1T()) {
            float newVolume = this.A04.getVolume();
            if (volume != newVolume) {
                C2218cp c2218cp = this.A04;
                if (A0M[5].length() == 9) {
                    throw new RuntimeException();
                }
                String[] strArr = A0M;
                strArr[1] = "cdp";
                strArr[4] = "iOc";
                c2218cp.setVolume(volume);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1602Ir
    public final boolean A1S() {
        if (A1T()) {
            boolean zA06 = this.A04.A06();
            if (A0M[2].length() == 4) {
                throw new RuntimeException();
            }
            A0M[2] = "SbvNib3Q04NWLkmSI4CaBbpy";
            if (zA06) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1602Ir
    public final boolean A1T() {
        return this.A05;
    }

    public final /* synthetic */ void A1U(View view) {
        getCtaButton().A0E(A01(0, 13, 44));
    }

    public final void A1W(Map<String, String> extraParams) {
        this.A04.A02();
        if (A1T()) {
            this.A04.A04(getAdEventManager(), this.A0K, extraParams);
        }
    }

    public final RelativeLayout getMediaContainer() {
        return this.A00;
    }

    public final C2218cp getVideoView() {
        return this.A04;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.A09.reset();
        this.A0A.set(0.0f, 0.0f, getWidth(), getHeight());
        this.A09.addRoundRect(this.A0A, A0N, A0N, Path.Direction.CW);
        canvas.drawPath(this.A09, this.A08);
        this.A0A.set(A0O, 0.0f, getWidth() - A0O, getHeight() - A0O);
        this.A09.addRoundRect(this.A0A, A0P, A0P, Path.Direction.CW);
        canvas.clipPath(this.A09);
        super.onDraw(canvas);
    }

    public void setAdTitleAndDescription(String str, String str2) {
        getTitleDescContainer().A04(str, str2, null, true, false);
    }

    public void setCTAInfo(C1713Mz c1713Mz, Map<String, String> extraData) {
        getCtaButton().setCta(c1713Mz, this.A0K, extraData);
    }

    public void setImageUrl(String str) {
        this.A01.setVisibility(0);
        this.A04.setVisibility(8);
        new KZ(this.A01, this.A0B).A04().A06(new C1596Il(this)).A07(str);
    }

    public void setIsVideo(boolean z3) {
        this.A05 = z3;
    }

    public void setOnAssetsLoadedListener(InterfaceC2138bX interfaceC2138bX) {
        this.A02 = interfaceC2138bX;
    }

    public void setUpImageView(C2249dL c2249dL) {
        this.A01 = new YM(c2249dL);
        if (U7.A1I(c2249dL)) {
            AbstractC2037Zs.A00(this.A01, U7.A1J(c2249dL), new ViewOnClickListenerC2144bd(this));
        }
        A04(this.A01);
    }

    public void setUpMediaContainer(C2249dL c2249dL) {
        this.A00 = new RelativeLayout(c2249dL);
        A04(this.A00);
        C1947Wg c1947WgA02 = this.A0C.A02(this.A0E.A05());
        this.A0E.A06().A0H().A00(c1947WgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A0C);
        if (this.A0E.A05().A1W() && U7.A2o(this.A0B)) {
            this.A00.setOnClickListener(new ViewOnClickListenerC2143bc(this));
        } else {
            if (!c1947WgA02.A00) {
                return;
            }
            this.A00.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.bb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A1U(view);
                }
            });
        }
    }

    public void setUpVideoView(C2249dL c2249dL) {
        this.A04 = new C2218cp(c2249dL, new C1892Ua(this.A0K, getAdEventManager()));
        if (U7.A1K(c2249dL)) {
            AbstractC2037Zs.A00(this.A04, U7.A1L(c2249dL), new ViewOnClickListenerC2145be(this));
        }
        A04(this.A04);
    }

    private void setUpView(C2249dL c2249dL) {
        setUpImageView(c2249dL);
        setUpVideoView(c2249dL);
        setUpMediaContainer(c2249dL);
        this.A00.addView(this.A01);
        this.A00.addView(this.A04);
        A1V(c2249dL);
    }

    public void setVideoPlaceholderUrl(String str) {
        this.A04.setPlaceholderUrl(str);
    }

    public void setVideoUrl(String str) {
        this.A01.setVisibility(8);
        this.A04.setVisibility(0);
        this.A04.setVideoURI(str);
        this.A04.A03(this.A0J);
        this.A04.A03(this.A0F);
        this.A04.A03(this.A0H);
        this.A04.A03(this.A0G);
        this.A04.A03(this.A0I);
    }
}
