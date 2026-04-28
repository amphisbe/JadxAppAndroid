package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NH {
    public static byte[] A05;
    public static String[] A06 = {"SwW", "nKJOmWTx3LjNZvOp7YbBROgXIyGkfXUh", "cNvS8LZQYgXEdOP85dYAvAy4C3J", "ICxq6EmLG0dgZi7UJ5PBV2wBsvrmCfpb", "tKedy3gZYTLe", "bmz0vq", "hvIAQTYE0cdtFIL2", "tj9oqRvQS19ndgZTuA"};
    public SF A00;
    public EnumC2038Zt A01 = EnumC2038Zt.A05;
    public ArrayList<C2160bt> A02 = new ArrayList<>();
    public final AbstractC1702Mo A03;
    public final NG A04;

    public static String A04(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A05 = new byte[]{-35, 23, 35, 28, 27, -66, -29, -23, -38, -25, -29, -42, -31, -107, -70, -25, -25, -28, -25, -107, -89, -91, -91, -85, -107, -20, -34, -23, -35, -28, -22, -23, -107, -42, -107, -21, -42, -31, -34, -39, -107, -74, -39, -66, -29, -37, -28, -93, 21, 24, 19, 24, 21, 40, 21, 19, 22, 41, 34, 24, 32, 25, -29, -14, -21, -36, -31, -38, -30, -25, -40, -23, -38, -21, -38, -26, -20, 18, 23, 16, 24, 29, 20, 19, -16, 19, -13, 16, 35, 16, -15, 36, 29, 19, 27, 20, 63, 68, 74, 59, 72, 73, 74, 63, 74, 63, 55, 66};
    }

    static {
        A06();
    }

    public NH(C2249dL c2249dL, NU nu, NG ng, String str) {
        JSONObject dataObject = nu.A03();
        this.A03 = A01(c2249dL, nu, str, dataObject);
        this.A04 = ng;
    }

    private AdError A00(C2249dL c2249dL, AbstractC2524hy abstractC2524hy) {
        if (abstractC2524hy == null || abstractC2524hy.A27().isEmpty()) {
            c2249dL.A08().AAy(A04(62, 3, 33), AbstractC1862Sv.A0Z, new C1863Sw(A04(5, 43, 20)));
            return AdError.internalError(2006);
        }
        return null;
    }

    public static AbstractC1702Mo A01(C2249dL c2249dL, NU nu, String str, JSONObject jSONObject) {
        AbstractC1702Mo abstractC1702MoA00 = null;
        if (jSONObject.has(A04(65, 12, 24))) {
            try {
                abstractC1702MoA00 = C2522hw.A01(jSONObject, c2249dL, true);
                abstractC1702MoA00.A1L(true);
                abstractC1702MoA00.A1I(A04(96, 12, 117));
            } catch (JSONException unused) {
            }
        }
        if (abstractC1702MoA00 == null) {
            abstractC1702MoA00 = AnonymousClass77.A00(jSONObject, c2249dL);
        }
        abstractC1702MoA00.A1H(str);
        TF tfA01 = nu.A01();
        if (tfA01 != null) {
            abstractC1702MoA00.A1D(tfA01.A06());
        }
        return abstractC1702MoA00;
    }

    private SF A03(C2249dL c2249dL) {
        return this.A00 != null ? this.A00 : new SF(c2249dL);
    }

    private void A08(C2249dL c2249dL, AnonymousClass77 anonymousClass77) {
        NB playableData = anonymousClass77.A20().A0H().A07();
        A0B(playableData != null ? playableData.A0B() : EnumC2038Zt.A05);
        C2506hb c2506hb = new C2506hb(this);
        SF sf = new SF(c2249dL);
        boolean z3 = U7.A2A(c2249dL) && C1821Rf.A0A(anonymousClass77.A1C());
        if (z3) {
            C1821Rf unifiedAssetsLoader = new C1821Rf(sf, anonymousClass77.A1C(), anonymousClass77.A0v(), anonymousClass77.A17(), z3, new C2505ha(this));
            sf.A0e(new C1892Ua(anonymousClass77.A25(), c2249dL.A0A()));
            unifiedAssetsLoader.A0B();
            return;
        }
        NR.A02(c2249dL, anonymousClass77, true, c2506hb);
    }

    private void A09(C2249dL c2249dL, EnumSet<CacheFlag> enumSet, AbstractC2524hy abstractC2524hy, int i7, NG ng) {
        boolean zA1Y = abstractC2524hy.A1Y();
        SF sfA03 = A03(c2249dL);
        sfA03.A0e(new C1892Ua(abstractC2524hy.A25(), c2249dL.A0A()));
        boolean z3 = U7.A2A(c2249dL) && C1821Rf.A0A(abstractC2524hy.A1C());
        if (z3) {
            new C1821Rf(sfA03, abstractC2524hy.A1C(), abstractC2524hy.A0v(), abstractC2524hy.A17(), z3, new C2511hi(this, c2249dL, zA1Y, abstractC2524hy, ng)).A0B();
            return;
        }
        String strA04 = A04(96, 12, 117);
        if (zA1Y) {
            SB sb2 = new SB(abstractC2524hy.A0s(), abstractC2524hy.A17(), strA04);
            sb2.A04 = true;
            sb2.A03 = A04(0, 5, 78);
            sfA03.A0Y(sb2);
        }
        sfA03.A0d(new SD(abstractC2524hy.A23().A01(), C2215cm.A04, C2215cm.A04, abstractC2524hy.A17(), A04(96, 12, 117)));
        boolean zContains = enumSet.contains(CacheFlag.VIDEO);
        int i9 = 0;
        boolean zA2s = U7.A2s(c2249dL, C2304eF.A03());
        for (C1703Mp adInfo : abstractC2524hy.A27()) {
            SD sd = new SD(adInfo.A0H().A08(), NN.A00(adInfo.A0H()), NN.A01(adInfo.A0H()), abstractC2524hy.A17(), A04(96, 12, 117));
            if (i9 == 0) {
                sfA03.A0c(sd);
            } else {
                sfA03.A0d(sd);
            }
            Iterator<String> it = adInfo.A0K().A02().iterator();
            while (it.hasNext()) {
                sfA03.A0d(new SD(it.next(), -1, -1, abstractC2524hy.A17(), A04(96, 12, 117)));
            }
            if (zContains && !TextUtils.isEmpty(adInfo.A0H().A09())) {
                SB sb3 = new SB(adInfo.A0H().A09(), abstractC2524hy.A17(), A04(96, 12, 117), adInfo.A0H().A06());
                sb3.A04 = false;
                if (i9 == 0) {
                    if (zA1Y && !zA2s) {
                        sfA03.A0Y(sb3);
                    } else {
                        sfA03.A0b(sb3);
                    }
                } else if (zA1Y && !zA2s) {
                    sfA03.A0Z(sb3);
                } else {
                    sfA03.A0a(sb3);
                }
            }
            i9++;
        }
        sfA03.A0X(new C2509hg(this, c2249dL, zA1Y, abstractC2524hy, ng), new S8(abstractC2524hy.A17(), strA04, i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A(C2249dL c2249dL, EnumSet<CacheFlag> enumSet, C2522hw c2522hw, AbstractC2524hy abstractC2524hy, int i7, NG ng) {
        A09(c2249dL, enumSet, abstractC2524hy, i7, new C2513hk(this, c2249dL, abstractC2524hy, c2522hw, i7, ng, enumSet));
    }

    private void A0B(EnumC2038Zt enumC2038Zt) {
        this.A01 = enumC2038Zt;
    }

    private boolean A0C(C2249dL c2249dL, AbstractC2524hy abstractC2524hy) {
        AdError adErrorA00 = A00(c2249dL, abstractC2524hy);
        if (adErrorA00 != null) {
            this.A04.ACF(adErrorA00);
            return true;
        }
        return false;
    }

    public final AbstractC1702Mo A0D() {
        return this.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        return com.facebook.ads.redexgen.core.EnumC1919Vb.A0D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        return com.facebook.ads.redexgen.core.EnumC1919Vb.A0B;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.facebook.ads.redexgen.core.EnumC1919Vb A0E() {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.Mo r0 = r5.A03
            boolean r0 = r0.A1T()
            if (r0 == 0) goto Lb
            com.facebook.ads.redexgen.X.Vb r0 = com.facebook.ads.redexgen.core.EnumC1919Vb.A04
            return r0
        Lb:
            com.facebook.ads.redexgen.X.Mo r4 = r5.A03
            com.facebook.ads.redexgen.X.hy r4 = (com.facebook.ads.redexgen.core.AbstractC2524hy) r4
            boolean r0 = r4.A1Y()
            if (r0 == 0) goto L18
            com.facebook.ads.redexgen.X.Vb r0 = com.facebook.ads.redexgen.core.EnumC1919Vb.A06
            return r0
        L18:
            java.util.List r0 = r4.A27()
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L26
            com.facebook.ads.redexgen.X.Vb r0 = com.facebook.ads.redexgen.core.EnumC1919Vb.A0A
            return r0
        L26:
            com.facebook.ads.redexgen.X.Mp r0 = r4.A20()
            com.facebook.ads.redexgen.X.Ms r0 = r0.A0H()
            com.facebook.ads.redexgen.X.NB r3 = r0.A07()
            java.lang.String[] r1 = com.facebook.ads.redexgen.core.NH.A06
            r0 = 4
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 14
            if (r1 == r0) goto L77
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.NH.A06
            java.lang.String r1 = "HO5lN2vl3hawZ3xdOTbB4PXxItmZOFKM"
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "QabHGQsenJFHZf5mHftqzVXi6FXcwsQx"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto L50
            com.facebook.ads.redexgen.X.Vb r0 = com.facebook.ads.redexgen.core.EnumC1919Vb.A0C
            return r0
        L50:
            boolean r3 = r5.A0L(r4)
            java.lang.String[] r1 = com.facebook.ads.redexgen.core.NH.A06
            r0 = 0
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 2
            if (r1 == r0) goto L71
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.NH.A06
            java.lang.String r1 = "iV2CDA2M2IfUZLXvhnmiNr1pV0Sur2CQ"
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "GDT4frbvCKvkZrCQcOaJTMqN9T6RIdn0"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto L74
        L6e:
            com.facebook.ads.redexgen.X.Vb r0 = com.facebook.ads.redexgen.core.EnumC1919Vb.A0D
            return r0
        L71:
            if (r3 == 0) goto L74
            goto L6e
        L74:
            com.facebook.ads.redexgen.X.Vb r0 = com.facebook.ads.redexgen.core.EnumC1919Vb.A0B
            return r0
        L77:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.NH.A0E():com.facebook.ads.redexgen.X.Vb");
    }

    public final EnumC2038Zt A0F() {
        return this.A01;
    }

    public final String A0G() {
        if (this.A03.A1T()) {
            return ((C2522hw) this.A03).A20();
        }
        return ((AbstractC2524hy) this.A03).A25();
    }

    public final void A0H() {
        this.A04.AJm();
    }

    public final void A0I(Intent intent, RewardData rewardData, String str) {
        this.A03.A1F(rewardData);
        this.A03.A1J(str);
        if (A0D().A1T()) {
            intent.putExtra(A04(77, 19, 78), this.A03);
        }
        intent.putExtra(A04(48, 14, 83), this.A03);
    }

    public final void A0J(C2249dL c2249dL, EnumSet<CacheFlag> enumSet) {
        if (A0E() == EnumC1919Vb.A04) {
            C2522hw c2522hw = (C2522hw) this.A03;
            AbstractC2524hy abstractC2524hyA1w = c2522hw.A1w();
            if (A0C(c2249dL, abstractC2524hyA1w) || abstractC2524hyA1w == null) {
                return;
            }
            this.A04.AGo();
            A0A(c2249dL, enumSet, c2522hw, abstractC2524hyA1w, 0, this.A04);
            return;
        }
        AbstractC2524hy abstractC2524hy = (AbstractC2524hy) this.A03;
        if (A06[5].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[1] = "h3j4XQE4N9RDZ4AU6tvjsFYKX3e30HKG";
        strArr[3] = "lDhcJ7lgFtqhZjTb781X3zaoWDc2BWUc";
        if (A0C(c2249dL, abstractC2524hy)) {
            return;
        }
        this.A04.AGo();
        if (A0E() == EnumC1919Vb.A0C) {
            AnonymousClass77 anonymousClass77 = (AnonymousClass77) this.A03;
            String[] strArr2 = A06;
            if (strArr2[2].length() != strArr2[6].length()) {
                A06[7] = "0uVLF1bkkTEn2WeYm46QMmOd1A6";
                A08(c2249dL, anonymousClass77);
                return;
            } else {
                A08(c2249dL, anonymousClass77);
                return;
            }
        }
        A09(c2249dL, enumSet, (AnonymousClass77) this.A03, -1, this.A04);
    }

    public final boolean A0K() {
        return this.A03.A1P();
    }

    public final boolean A0L(AbstractC2524hy abstractC2524hy) {
        return !TextUtils.isEmpty(abstractC2524hy.A20().A0H().A09());
    }
}
