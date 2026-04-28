package com.facebook.ads.redexgen.core;

import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2069aQ extends LinearLayout {
    public static byte[] A04;
    public static String[] A05 = {"5HLU", "cJmhtdIbv5Y5xdwCDl3dT8HPvklAUmwI", "4stzzs6gVfUC8wPYX", "7o6tBFGKBnQKcZsvXBJ4ayd9LnRtCNJ", "BSijPHOaulEPVGa4U1fKlqwI", "TamflSlcNH2rcKEIo3f72qWopMk8DENN", "Hhh3HDuTgivrAf4KqreTZK2", "SugScFu"};
    public static final float A06;
    public static final int A07;
    public static final int A08;
    public final TextView A00;
    public final TextView A01;
    public final TextView A02;
    public final boolean A03;

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{31, 26, 26, 27, 10, 31, 23, 18, 13};
    }

    static {
        A01();
        A06 = Resources.getSystem().getDisplayMetrics().density;
        A08 = (int) (A06 * 6.0f);
        A07 = (int) (A06 * 8.0f);
    }

    public C2069aQ(C2249dL c2249dL, C1712My c1712My, boolean z3, int i7, int i9, int i10) {
        super(c2249dL);
        setOrientation(1);
        this.A02 = new TextView(c2249dL);
        XP.A0W(this.A02, true, i7);
        this.A02.setEllipsize(TextUtils.TruncateAt.END);
        this.A02.setLineSpacing(A08, 1.0f);
        this.A01 = new TextView(c2249dL);
        this.A00 = new TextView(c2249dL);
        XP.A0W(this.A00, false, i9);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setLineSpacing(A08, 1.0f);
        this.A03 = U7.A17(c2249dL);
        int i11 = this.A03 ? -2 : -1;
        addView(this.A02, new LinearLayout.LayoutParams(i11, -2));
        addView(this.A01, new LinearLayout.LayoutParams(i11, -2));
        this.A01.setVisibility(8);
        A03(c1712My, z3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i11, -2);
        layoutParams.setMargins(0, i10, 0, 0);
        addView(this.A00, layoutParams);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2069aQ(C2249dL c2249dL, C1712My c1712My, boolean z3, boolean z7, boolean z10) {
        int i7 = z7 ? 18 : 22;
        int i9 = z7 ? 14 : 16;
        int i10 = A07;
        this(c2249dL, c1712My, z3, i7, i9, z10 ? i10 / 2 : i10);
    }

    public final void A02() {
        this.A02.setTypeface(this.A02.getTypeface(), 1);
    }

    public final void A03(C1712My c1712My, boolean z3) {
        this.A02.setTextColor(c1712My.A07(z3));
        this.A01.setTextColor(c1712My.A05(z3));
        this.A00.setTextColor(c1712My.A06(z3));
    }

    public final void A04(String str, String str2, String str3, boolean z3, boolean z7) {
        boolean z10 = !TextUtils.isEmpty(str);
        boolean z11 = !TextUtils.isEmpty(str2);
        TextView textView = this.A02;
        if (!z10) {
            str = str2;
        }
        textView.setText(str);
        if (str3 != null) {
            this.A01.setText(str3);
        }
        TextView textView2 = this.A00;
        if (!z10) {
            str2 = A00(0, 0, 51);
        }
        textView2.setText(str2);
        int i7 = 3;
        String[] strArr = A05;
        if (strArr[6].length() != strArr[4].length()) {
            String[] strArr2 = A05;
            strArr2[3] = "nuTyQWYrKUsKt4wC014k9cpf4UiNlrc";
            strArr2[0] = "l7Wy";
            if (!z10 || !z11) {
                TextView textView3 = this.A02;
                if (A05[1].charAt(4) != 'F') {
                    String[] strArr3 = A05;
                    strArr3[3] = "qWmgL2iM9nfMb7yMq7CVR7HS6Guvx6S";
                    strArr3[0] = "mFhP";
                    if (z3) {
                        i7 = 2;
                    } else if (z7) {
                        i7 = 4;
                    }
                    textView3.setMaxLines(i7);
                    return;
                }
            } else {
                this.A02.setMaxLines(z3 ? 1 : 2);
                this.A00.setMaxLines(z3 ? 1 : z7 ? 3 : 2);
                return;
            }
        }
        throw new RuntimeException();
    }

    public TextView getDescriptionTextView() {
        return this.A00;
    }

    public TextView getTitleTextView() {
        return this.A02;
    }

    public void setAlignment(int i7) {
        if (this.A03) {
            setGravity(i7);
        }
        this.A02.setGravity(i7);
        this.A00.setGravity(i7);
    }

    public void setCTAClickListener(KE ke) {
        ViewOnClickListenerC2073aU viewOnClickListenerC2073aUA03 = AbstractC2074aV.A03(ke, A00(0, 9, 20));
        this.A02.setOnClickListener(viewOnClickListenerC2073aUA03);
        this.A00.setOnClickListener(viewOnClickListenerC2073aUA03);
        this.A01.setOnClickListener(viewOnClickListenerC2073aUA03);
    }

    public void setDescriptionTextSize(int i7) {
        this.A00.setTextSize(i7);
    }

    public void setDescriptionVisibility(int i7) {
        this.A00.setVisibility(i7);
    }

    public void setTitleTextSize(int i7) {
        this.A02.setTextSize(i7);
    }
}
