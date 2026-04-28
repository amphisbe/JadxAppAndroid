package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2051a8 extends RelativeLayout {
    public static String[] A06 = {"5SHdRwFrRc5I045mD2ED8hkR", "u607MEARHNz8UhlPP1yTj4t381pEaF91", "vukf6ONNN7udfcALTJGLQQCjk2MRvNqz", "", "LcpvFkzcfh74Tt7JU5VGWxCVkX9ufVQR", "0vcUNZ0oTZNrvLONhpGozykOOsxw8rlk", "", "YDZhxKGTPmLilHONF7GF9MvjPIJLKPZP"};
    public final int A00;
    public final LinearLayout A01;
    public final C2522hw A02;
    public final C2249dL A03;
    public final US A04;
    public final InterfaceC1980Xn A05;

    public C2051a8(C2249dL c2249dL, C2522hw c2522hw, US us, InterfaceC1980Xn interfaceC1980Xn, int i7, int i9) {
        super(c2249dL);
        this.A03 = c2249dL;
        this.A02 = c2522hw;
        this.A04 = us;
        this.A05 = interfaceC1980Xn;
        this.A00 = i7;
        this.A01 = new LinearLayout(c2249dL);
        A00();
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(i9);
    }

    private void A00() {
        int i7 = 0;
        while (true) {
            int iA1u = this.A02.A1u();
            String[] strArr = A06;
            String str = strArr[2];
            String str2 = strArr[4];
            int iCharAt = str.charAt(18);
            int i9 = str2.charAt(18);
            if (iCharAt == i9) {
                throw new RuntimeException();
            }
            A06[7] = "iNncIzrUEB4NW29LDzlz6YUCQOx5Utak";
            if (i7 < iA1u) {
                KI ki = new KI(this.A03, this.A02.A1x(i7), this.A04, this.A05);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.weight = 1.0f;
                int i10 = KI.A0C;
                int i11 = KI.A0C;
                int i12 = KI.A0C;
                int i13 = KI.A0C;
                layoutParams.setMargins(i10, i11, i12, i13);
                ki.setLayoutParams(layoutParams);
                this.A01.addView(ki);
                i7++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutOrientation(configuration.orientation);
    }

    private void setLayoutOrientation(int i7) {
        if (i7 != 1) {
            this.A01.setOrientation(0);
            this.A01.setPadding(0, this.A00, 0, (int) (((double) this.A00) * 0.25d));
        } else {
            this.A01.setOrientation(1);
            this.A01.setPadding(0, (int) (((double) this.A00) * 1.5d), 0, this.A00);
        }
    }
}
