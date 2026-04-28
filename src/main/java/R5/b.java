package R5;

import M.AbstractC0561e0;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.animation.LinearInterpolator;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f6964A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f6965B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f6966C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Bitmap f6968E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f6969F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f6970G;
    public float H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f6971I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f6972J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f6973K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int[] f6974L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f6975M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final TextPaint f6976N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final TextPaint f6977O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public LinearInterpolator f6978P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public LinearInterpolator f6979Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f6980R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f6981S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f6982T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ColorStateList f6983U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f6984V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f6985W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f6986X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public StaticLayout f6987Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f6988Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f6989a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f6990a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6991b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f6992b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f6993c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CharSequence f6994c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f6995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f6997e;
    public ColorStateList j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f7006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f7007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f7008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Typeface f7010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Typeface f7011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Typeface f7012t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f7013u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Typeface f7014v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Typeface f7015w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f7016x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public W5.a f7017y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6999f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7001g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7002h = 15.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7003i = 15.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextUtils.TruncateAt f7018z = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f6967D = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f6996d0 = 1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f6998e0 = 1.0f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f7000f0 = 1;

    public b(TextInputLayout textInputLayout) {
        this.f6989a = textInputLayout;
        TextPaint textPaint = new TextPaint(129);
        this.f6976N = textPaint;
        this.f6977O = new TextPaint(textPaint);
        this.f6995d = new Rect();
        this.f6993c = new Rect();
        this.f6997e = new RectF();
        g(textInputLayout.getContext().getResources().getConfiguration());
    }

    public static int a(float f5, int i7, int i9) {
        float f10 = 1.0f - f5;
        return Color.argb(Math.round((Color.alpha(i9) * f5) + (Color.alpha(i7) * f10)), Math.round((Color.red(i9) * f5) + (Color.red(i7) * f10)), Math.round((Color.green(i9) * f5) + (Color.green(i7) * f10)), Math.round((Color.blue(i9) * f5) + (Color.blue(i7) * f10)));
    }

    public static float f(float f5, float f10, float f11, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f11 = timeInterpolator.getInterpolation(f11);
        }
        return D5.a.a(f5, f10, f11);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        boolean z3 = this.f6989a.getLayoutDirection() == 1;
        if (this.f6967D) {
            return (z3 ? K.h.f4604d : K.h.f4603c).h(charSequence, charSequence.length());
        }
        return z3;
    }

    public final void c(float f5, boolean z3) {
        float f10;
        float f11;
        Typeface typeface;
        boolean z7;
        Layout.Alignment alignment;
        if (this.f6964A == null) {
            return;
        }
        float fWidth = this.f6995d.width();
        float fWidth2 = this.f6993c.width();
        if (Math.abs(f5 - 1.0f) < 1.0E-5f) {
            f10 = this.f7003i;
            f11 = this.f6984V;
            this.f6969F = 1.0f;
            typeface = this.f7010r;
        } else {
            float f12 = this.f7002h;
            float f13 = this.f6985W;
            Typeface typeface2 = this.f7013u;
            if (Math.abs(f5 - 0.0f) < 1.0E-5f) {
                this.f6969F = 1.0f;
            } else {
                this.f6969F = f(this.f7002h, this.f7003i, f5, this.f6979Q) / this.f7002h;
            }
            float f14 = this.f7003i / this.f7002h;
            fWidth = (z3 || fWidth2 * f14 <= fWidth) ? fWidth2 : Math.min(fWidth / f14, fWidth2);
            f10 = f12;
            f11 = f13;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f6976N;
        if (fWidth > 0.0f) {
            boolean z10 = this.f6970G != f10;
            boolean z11 = this.f6986X != f11;
            boolean z12 = this.f7016x != typeface;
            StaticLayout staticLayout = this.f6987Y;
            boolean z13 = z10 || z11 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z12 || this.f6975M;
            this.f6970G = f10;
            this.f6986X = f11;
            this.f7016x = typeface;
            this.f6975M = false;
            textPaint.setLinearText(this.f6969F != 1.0f);
            z7 = z13;
        } else {
            z7 = false;
        }
        if (this.f6965B == null || z7) {
            textPaint.setTextSize(this.f6970G);
            textPaint.setTypeface(this.f7016x);
            textPaint.setLetterSpacing(this.f6986X);
            boolean zB = b(this.f6964A);
            this.f6966C = zB;
            int i7 = this.f6996d0;
            if (i7 <= 1 || zB) {
                i7 = 1;
            }
            if (i7 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f6999f, zB ? 1 : 0) & 7;
                alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.f6966C ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f6966C ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
            }
            g gVar = new g(this.f6964A, textPaint, (int) fWidth);
            gVar.k = this.f7018z;
            gVar.j = zB;
            gVar.f7031e = alignment;
            gVar.f7035i = false;
            gVar.f7032f = i7;
            gVar.f7033g = this.f6998e0;
            gVar.f7034h = this.f7000f0;
            StaticLayout staticLayoutA = gVar.a();
            staticLayoutA.getClass();
            this.f6987Y = staticLayoutA;
            this.f6965B = staticLayoutA.getText();
        }
    }

    public final float d() {
        TextPaint textPaint = this.f6977O;
        textPaint.setTextSize(this.f7003i);
        textPaint.setTypeface(this.f7010r);
        textPaint.setLetterSpacing(this.f6984V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f6974L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f7012t;
            if (typeface != null) {
                this.f7011s = C8.a.n(configuration, typeface);
            }
            Typeface typeface2 = this.f7015w;
            if (typeface2 != null) {
                this.f7014v = C8.a.n(configuration, typeface2);
            }
            Typeface typeface3 = this.f7011s;
            if (typeface3 == null) {
                typeface3 = this.f7012t;
            }
            this.f7010r = typeface3;
            Typeface typeface4 = this.f7014v;
            if (typeface4 == null) {
                typeface4 = this.f7015w;
            }
            this.f7013u = typeface4;
            h(true);
        }
    }

    public final void h(boolean z3) {
        float fMeasureText;
        StaticLayout staticLayout;
        TextInputLayout textInputLayout = this.f6989a;
        if ((textInputLayout.getHeight() <= 0 || textInputLayout.getWidth() <= 0) && !z3) {
            return;
        }
        c(1.0f, z3);
        CharSequence charSequence = this.f6965B;
        TextPaint textPaint = this.f6976N;
        if (charSequence != null && (staticLayout = this.f6987Y) != null) {
            this.f6994c0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f7018z);
        }
        CharSequence charSequence2 = this.f6994c0;
        if (charSequence2 != null) {
            this.f6988Z = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f6988Z = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f7001g, this.f6966C ? 1 : 0);
        int i7 = absoluteGravity & 112;
        Rect rect = this.f6995d;
        if (i7 == 48) {
            this.f7005m = rect.top;
        } else if (i7 != 80) {
            this.f7005m = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f7005m = textPaint.ascent() + rect.bottom;
        }
        int i9 = absoluteGravity & 8388615;
        if (i9 == 1) {
            this.f7007o = rect.centerX() - (this.f6988Z / 2.0f);
        } else if (i9 != 5) {
            this.f7007o = rect.left;
        } else {
            this.f7007o = rect.right - this.f6988Z;
        }
        c(0.0f, z3);
        float height = this.f6987Y != null ? r1.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f6987Y;
        if (staticLayout2 == null || this.f6996d0 <= 1) {
            CharSequence charSequence3 = this.f6965B;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f6987Y;
        if (staticLayout3 != null) {
            staticLayout3.getLineCount();
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f6999f, this.f6966C ? 1 : 0);
        int i10 = absoluteGravity2 & 112;
        Rect rect2 = this.f6993c;
        if (i10 == 48) {
            this.f7004l = rect2.top;
        } else if (i10 != 80) {
            this.f7004l = rect2.centerY() - (height / 2.0f);
        } else {
            this.f7004l = textPaint.descent() + (rect2.bottom - height);
        }
        int i11 = absoluteGravity2 & 8388615;
        if (i11 == 1) {
            this.f7006n = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i11 != 5) {
            this.f7006n = rect2.left;
        } else {
            this.f7006n = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.f6968E;
        if (bitmap != null) {
            bitmap.recycle();
            this.f6968E = null;
        }
        l(this.f6991b);
        float f5 = this.f6991b;
        float f10 = f(rect2.left, rect.left, f5, this.f6978P);
        RectF rectF = this.f6997e;
        rectF.left = f10;
        rectF.top = f(this.f7004l, this.f7005m, f5, this.f6978P);
        rectF.right = f(rect2.right, rect.right, f5, this.f6978P);
        rectF.bottom = f(rect2.bottom, rect.bottom, f5, this.f6978P);
        this.f7008p = f(this.f7006n, this.f7007o, f5, this.f6978P);
        this.f7009q = f(this.f7004l, this.f7005m, f5, this.f6978P);
        l(f5);
        C4480a c4480a = D5.a.f1466b;
        this.f6990a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f5, c4480a);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        textInputLayout.postInvalidateOnAnimation();
        this.f6992b0 = f(1.0f, 0.0f, f5, c4480a);
        textInputLayout.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.k;
        ColorStateList colorStateList2 = this.j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f5, e(colorStateList2), e(this.k)));
        } else {
            textPaint.setColor(e(colorStateList));
        }
        float f11 = this.f6984V;
        float f12 = this.f6985W;
        if (f11 != f12) {
            textPaint.setLetterSpacing(f(f12, f11, f5, c4480a));
        } else {
            textPaint.setLetterSpacing(f11);
        }
        this.H = D5.a.a(0.0f, this.f6980R, f5);
        this.f6971I = D5.a.a(0.0f, this.f6981S, f5);
        this.f6972J = D5.a.a(0.0f, this.f6982T, f5);
        int iA = a(f5, 0, e(this.f6983U));
        this.f6973K = iA;
        textPaint.setShadowLayer(this.H, this.f6971I, this.f6972J, iA);
        textInputLayout.postInvalidateOnAnimation();
    }

    public final void i(ColorStateList colorStateList) {
        if (this.k == colorStateList && this.j == colorStateList) {
            return;
        }
        this.k = colorStateList;
        this.j = colorStateList;
        h(false);
    }

    public final boolean j(Typeface typeface) {
        W5.a aVar = this.f7017y;
        if (aVar != null) {
            aVar.f8102f = true;
        }
        if (this.f7012t == typeface) {
            return false;
        }
        this.f7012t = typeface;
        Typeface typefaceN = C8.a.n(this.f6989a.getContext().getResources().getConfiguration(), typeface);
        this.f7011s = typefaceN;
        if (typefaceN == null) {
            typefaceN = this.f7012t;
        }
        this.f7010r = typefaceN;
        return true;
    }

    public final void k(float f5) {
        float fI = android.support.v4.media.session.a.i(f5, 0.0f, 1.0f);
        if (fI != this.f6991b) {
            this.f6991b = fI;
            float f10 = this.f6993c.left;
            Rect rect = this.f6995d;
            float f11 = f(f10, rect.left, fI, this.f6978P);
            RectF rectF = this.f6997e;
            rectF.left = f11;
            rectF.top = f(this.f7004l, this.f7005m, fI, this.f6978P);
            rectF.right = f(r2.right, rect.right, fI, this.f6978P);
            rectF.bottom = f(r2.bottom, rect.bottom, fI, this.f6978P);
            this.f7008p = f(this.f7006n, this.f7007o, fI, this.f6978P);
            this.f7009q = f(this.f7004l, this.f7005m, fI, this.f6978P);
            l(fI);
            C4480a c4480a = D5.a.f1466b;
            this.f6990a0 = 1.0f - f(0.0f, 1.0f, 1.0f - fI, c4480a);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            TextInputLayout textInputLayout = this.f6989a;
            textInputLayout.postInvalidateOnAnimation();
            this.f6992b0 = f(1.0f, 0.0f, fI, c4480a);
            textInputLayout.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.k;
            ColorStateList colorStateList2 = this.j;
            TextPaint textPaint = this.f6976N;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(fI, e(colorStateList2), e(this.k)));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f12 = this.f6984V;
            float f13 = this.f6985W;
            if (f12 != f13) {
                textPaint.setLetterSpacing(f(f13, f12, fI, c4480a));
            } else {
                textPaint.setLetterSpacing(f12);
            }
            this.H = D5.a.a(0.0f, this.f6980R, fI);
            this.f6971I = D5.a.a(0.0f, this.f6981S, fI);
            this.f6972J = D5.a.a(0.0f, this.f6982T, fI);
            int iA = a(fI, 0, e(this.f6983U));
            this.f6973K = iA;
            textPaint.setShadowLayer(this.H, this.f6971I, this.f6972J, iA);
            textInputLayout.postInvalidateOnAnimation();
        }
    }

    public final void l(float f5) {
        c(f5, false);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        this.f6989a.postInvalidateOnAnimation();
    }

    public final void m(Typeface typeface) {
        boolean z3;
        boolean zJ = j(typeface);
        if (this.f7015w != typeface) {
            this.f7015w = typeface;
            Typeface typefaceN = C8.a.n(this.f6989a.getContext().getResources().getConfiguration(), typeface);
            this.f7014v = typefaceN;
            if (typefaceN == null) {
                typefaceN = this.f7015w;
            }
            this.f7013u = typefaceN;
            z3 = true;
        } else {
            z3 = false;
        }
        if (zJ || z3) {
            h(false);
        }
    }
}
