package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FD extends AbstractC1796Qg implements InterfaceC1987Xu {
    public static String[] A08 = {"biNTtjxa0xULALtZEUOcP", "rMVpYr4hwZgX", "y0rebd1hOaNR", "snwXdVXwO66aPvNuuMD2", "jxkMgVVp1g5", "Dcah1JX", "lglxOXHbCZFpcLf1TWQPAMUDis4zLCZx", "n80A5ryznQOlcAJIvKv7FeLq2ck19EHB"};
    public N3 A00;
    public AbstractC2321eW A01;
    public C2322eX A02;
    public C2322eX A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C2249dL A06;
    public final C12715h A07;

    public FD(C12715h c12715h, SparseBooleanArray sparseBooleanArray, C2322eX c2322eX, int i7, C2249dL c2249dL, N3 n32) {
        super(c12715h);
        this.A06 = c2249dL;
        this.A07 = c12715h;
        this.A05 = sparseBooleanArray;
        this.A02 = c2322eX;
        this.A04 = i7;
        this.A00 = n32;
    }

    private void A05(US us, XH xh, String str, C2216cn c2216cn) {
        if (this.A05.get(c2216cn.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            String[] strArr = A08;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "sEemyGdXpNnP2WRBMWcD";
            strArr2[0] = "kawPFcVLuq3VyedHvbBIc";
            this.A03 = null;
        }
        this.A01 = new FF(this, str, c2216cn, us, c2216cn.A04(), xh);
        this.A03 = new C2322eX(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new FE(this, c2216cn));
    }

    public final void A0p(C2216cn c2216cn, US us, SF sf, XH xh, String str, int i7, int i9, int i10) {
        int iA02 = c2216cn.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(iA02));
        this.A07.setupNativeCtaExtension(c2216cn);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i7, -2);
        int rightMargin = iA02 == 0 ? i10 : i9;
        if (iA02 < this.A04 - 1) {
            i10 = i9;
        }
        String[] strArr = A08;
        if (strArr[1].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[1] = "ng4t5bAKqCWK";
        strArr2[2] = "n9xBZs9SEWUc";
        marginLayoutParams.setMargins(rightMargin, 0, i10, 0);
        String strA08 = c2216cn.A03().A0H().A08();
        String strA09 = c2216cn.A03().A0H().A09();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A07.A1T()) {
            this.A07.setVideoPlaceholderUrl(strA08);
            this.A07.setVideoUrl(sf.A0T(strA09));
        } else {
            this.A07.setImageUrl(strA08);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(c2216cn.A03().A0J(), c2216cn.A04());
        this.A07.A1U(c2216cn.A04());
        A05(us, xh, str, c2216cn);
    }

    public final void A0q(C2322eX c2322eX) {
        this.A02 = c2322eX;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1987Xu
    public final void AIV() {
        this.A07.A1O();
    }
}
