package W5;

import D.o;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import w2.AbstractC4550a;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f8109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f8117i;
    public final ColorStateList j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8119m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f8120n;

    public d(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, C5.a.f923F);
        this.k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.j = AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 3);
        AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 4);
        AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 5);
        this.f8111c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f8112d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i9 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f8118l = typedArrayObtainStyledAttributes.getResourceId(i9, 0);
        this.f8110b = typedArrayObtainStyledAttributes.getString(i9);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f8109a = AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 6);
        this.f8113e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f8114f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f8115g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i7, C5.a.f946w);
        this.f8116h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f8117i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f8120n;
        int i7 = this.f8111c;
        if (typeface == null && (str = this.f8110b) != null) {
            this.f8120n = Typeface.create(str, i7);
        }
        if (this.f8120n == null) {
            int i9 = this.f8112d;
            if (i9 == 1) {
                this.f8120n = Typeface.SANS_SERIF;
            } else if (i9 == 2) {
                this.f8120n = Typeface.SERIF;
            } else if (i9 != 3) {
                this.f8120n = Typeface.DEFAULT;
            } else {
                this.f8120n = Typeface.MONOSPACE;
            }
            this.f8120n = Typeface.create(this.f8120n, i7);
        }
    }

    public final Typeface b(Context context) {
        if (this.f8119m) {
            return this.f8120n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = o.a(context, this.f8118l);
                this.f8120n = typefaceA;
                if (typefaceA != null) {
                    this.f8120n = Typeface.create(typefaceA, this.f8111c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e2) {
                Log.d("TextAppearance", "Error loading font " + this.f8110b, e2);
            }
        }
        a();
        this.f8119m = true;
        return this.f8120n;
    }

    public final void c(Context context, u0 u0Var) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i7 = this.f8118l;
        if (i7 == 0) {
            this.f8119m = true;
        }
        if (this.f8119m) {
            u0Var.A(this.f8120n, true);
            return;
        }
        try {
            b bVar = new b(this, u0Var);
            ThreadLocal threadLocal = o.f1132a;
            if (context.isRestricted()) {
                bVar.a(-4);
            } else {
                o.b(context, i7, new TypedValue(), 0, bVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f8119m = true;
            u0Var.z(1);
        } catch (Exception e2) {
            Log.d("TextAppearance", "Error loading font " + this.f8110b, e2);
            this.f8119m = true;
            u0Var.z(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceB = null;
        int i7 = this.f8118l;
        if (i7 != 0) {
            ThreadLocal threadLocal = o.f1132a;
            if (!context.isRestricted()) {
                typefaceB = o.b(context, i7, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, u0 u0Var) {
        f(context, textPaint, u0Var);
        ColorStateList colorStateList = this.j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f8109a;
        textPaint.setShadowLayer(this.f8115g, this.f8113e, this.f8114f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, u0 u0Var) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f8120n);
        c(context, new c(this, context, textPaint, u0Var));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceN = C8.a.n(context.getResources().getConfiguration(), typeface);
        if (typefaceN != null) {
            typeface = typefaceN;
        }
        textPaint.setTypeface(typeface);
        int i7 = (~typeface.getStyle()) & this.f8111c;
        textPaint.setFakeBoldText((i7 & 1) != 0);
        textPaint.setTextSkewX((i7 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.k);
        if (this.f8116h) {
            textPaint.setLetterSpacing(this.f8117i);
        }
    }
}
