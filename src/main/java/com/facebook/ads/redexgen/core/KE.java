package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KE extends AbstractC2054aB implements View.OnClickListener {
    public static byte[] A0D;
    public static String[] A0E = {"zJy5N3L509NIqOAGCBmq2SY7W4xK8HwT", "H2", ExifInterface.LONGITUDE_EAST, "vMyDxD7xbIgTd", "0bWjMiKAxESivC84rSJqWsF4vTTr4zpm", "NIsgbM1VoVKu1UXdUm6ipB03AExBFzGo", "hF", "2iAtRdiONhZPMieR3MSLVzPYox5YjbDW"};
    public static final int A0F;
    public int A00;
    public int A01;
    public Bitmap A02;
    public Paint A03;
    public Rect A04;
    public C2249dL A05;
    public C1946Wd A06;
    public KG A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public final a5 A0B;
    public final Map<String, String> A0C;

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0D = new byte[]{-30, -21, -24, -30, -22, -34, -14, -18, -12, -15, -30, -28, -23, -27, -80, -16, -24, -10, -10, -24, -15, -22, -24, -11, 40, 38, 24, 37, 22, 31, 28, 22, 30};
    }

    static {
        A04();
        A0F = (int) (AbstractC1952Wl.A02 * 24.0f);
    }

    public KE(C2249dL c2249dL, AbstractC2524hy abstractC2524hy, C1712My c1712My, US us, InterfaceC1980Xn interfaceC1980Xn, C2322eX c2322eX, XH xh, InterfaceC1962Wv interfaceC1962Wv) {
        this(c2249dL, abstractC2524hy.A0r(), c1712My, abstractC2524hy.A20().A0J().A06(), us, interfaceC1980Xn, c2322eX, xh, abstractC2524hy.A21(), interfaceC1962Wv);
        this.A0B.A08(abstractC2524hy);
    }

    public KE(C2249dL c2249dL, String str, C1712My c1712My, US us, InterfaceC1980Xn interfaceC1980Xn, C2322eX c2322eX, XH xh, N3 n32) {
        this(c2249dL, str, c1712My, false, us, interfaceC1980Xn, c2322eX, xh, n32);
    }

    public KE(C2249dL c2249dL, String str, C1712My c1712My, boolean z3, US us, InterfaceC1980Xn interfaceC1980Xn, C2322eX c2322eX, XH xh, N3 n32) {
        super(c2249dL, c1712My);
        this.A0C = new HashMap();
        this.A05 = c2249dL;
        this.A0A = z3;
        this.A0B = new a5(c2249dL, str, c2322eX, xh, us, n32, interfaceC1980Xn);
        setOnClickListener(this);
        XP.A0E(1001, this);
    }

    public KE(C2249dL c2249dL, String str, C1712My c1712My, boolean z3, US us, InterfaceC1980Xn interfaceC1980Xn, C2322eX c2322eX, XH xh, N3 n32, InterfaceC1962Wv interfaceC1962Wv) {
        super(c2249dL, c1712My);
        this.A0C = new HashMap();
        this.A05 = c2249dL;
        this.A0A = z3;
        this.A0B = new a5(c2249dL, str, c2322eX, xh, us, n32, interfaceC1980Xn, interfaceC1962Wv);
        setOnClickListener(this);
        XP.A0E(1001, this);
    }

    public static Bitmap A00(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private void A02() {
        if (this.A0A && this.A09 != null) {
            this.A02 = A00(XY.A03(this.A05, this.A09.contains(A01(12, 12, 10)) ? XX.MESSENGER : XX.WHATSAPP));
            this.A03 = new Paint();
            setPadding(A0F, 0, A0F, 0);
        }
    }

    private void A03() {
        if (this.A06 != null) {
            C1946Wd c1946Wd = this.A06;
            if (A0E[0].charAt(27) != 'K') {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[6] = "Jn";
            strArr[1] = "nM";
            c1946Wd.A06();
        }
        if (this.A07 != null) {
            this.A07.A04();
        }
    }

    public static boolean A05(AbstractC2524hy abstractC2524hy) {
        return ((long) abstractC2524hy.A1w()) > 0 && abstractC2524hy.A1u() >= 0;
    }

    public final ME A0E(String str) {
        if (TextUtils.isEmpty(this.A08) || TextUtils.isEmpty(this.A09)) {
            return ME.A09;
        }
        A03();
        this.A0C.put(A01(0, 12, 6), str);
        return this.A0B.A05(this.A08, this.A09, this.A0C);
    }

    public final boolean A0F(AbstractC2524hy abstractC2524hy, AbstractC1979Xm abstractC1979Xm) {
        if (this.A06 != null || !A05(abstractC2524hy) || abstractC2524hy.A24().A01() == null || abstractC2524hy.A24().A00() == null) {
            return false;
        }
        this.A07 = new KG(abstractC2524hy.A1u(), abstractC2524hy.A1w(), abstractC2524hy.A1v(), abstractC2524hy.A24().A01(), abstractC2524hy.A24().A00(), abstractC1979Xm, this);
        this.A06 = new C1946Wd(abstractC2524hy.A1w(), this.A07);
        this.A06.A07();
        return true;
    }

    public a5 getCtaActionHelper() {
        return this.A0B;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            A0E(A01(24, 9, 58));
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A03();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.A02 != null) {
            this.A04 = new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight());
            this.A01 = this.A02.getWidth();
            this.A00 = 12;
            int shift = (this.A01 + this.A00) / 2;
            canvas.save();
            canvas.translate(shift, 0.0f);
        }
        super.onDraw(canvas);
        if (this.A02 != null) {
            float width = (getWidth() / 2.0f) - ((getPaint().measureText((String) getText()) + 10.0f) / 2.0f);
            float textWidth = this.A01;
            float f5 = width - textWidth;
            float textWidth2 = this.A00;
            int i7 = (int) (f5 - textWidth2);
            int top = (getHeight() / 2) - (this.A01 / 2);
            int left = this.A01;
            Rect destRect = new Rect(i7, top, left + i7, this.A01 + top);
            canvas.drawBitmap(this.A02, this.A04, destRect, this.A03);
            canvas.restore();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 != 0) {
            A03();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (!z3) {
            A03();
        }
    }

    public void setCreativeAsCtaLoggingHelper(C1948Wh c1948Wh) {
        this.A0B.A09(c1948Wh);
    }

    public void setCta(C1713Mz c1713Mz, String str, Map<String, String> extraData) {
        setCta(c1713Mz, str, extraData, null);
    }

    public void setCta(C1713Mz c1713Mz, String str, Map<String, String> extraData, InterfaceC1962Wv interfaceC1962Wv, InterfaceC2049a4 interfaceC2049a4) {
        setCta(c1713Mz, str, extraData, interfaceC2049a4);
        this.A0B.A0A(interfaceC1962Wv);
    }

    public void setCta(C1713Mz c1713Mz, String str, Map<String, String> extraData, InterfaceC2049a4 interfaceC2049a4) {
        this.A08 = str;
        this.A09 = c1713Mz.A05();
        this.A0C.putAll(extraData);
        this.A0B.A0B(interfaceC2049a4);
        String strA04 = c1713Mz.A04();
        if (!TextUtils.isEmpty(strA04)) {
            String buttonText = this.A09;
            if (!TextUtils.isEmpty(buttonText)) {
                setText(strA04);
                A02();
                return;
            }
        }
        setVisibility(8);
    }

    public void setIsInAppBrowser(boolean z3) {
        this.A0B.A0C(z3);
    }
}
