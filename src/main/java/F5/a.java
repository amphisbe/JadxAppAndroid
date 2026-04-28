package F5;

import R5.h;
import R5.i;
import R5.k;
import W5.d;
import Z5.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.formal.shortsky.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends Drawable implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f2960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f2962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2968i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference f2969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference f2970m;

    public a(Context context) {
        d dVar;
        WeakReference weakReference = new WeakReference(context);
        this.f2960a = weakReference;
        k.c(context, k.f7044b, "Theme.MaterialComponents");
        this.f2963d = new Rect();
        i iVar = new i(this);
        this.f2962c = iVar;
        TextPaint textPaint = iVar.f7036a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        c cVar = new c(context);
        this.f2964e = cVar;
        boolean zE = e();
        b bVar = cVar.f3000b;
        g gVar = new g(Z5.k.a(context, zE ? bVar.f2981g.intValue() : bVar.f2979e.intValue(), e() ? bVar.f2982h.intValue() : bVar.f2980f.intValue(), new Z5.a(0)).a());
        this.f2961b = gVar;
        g();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && iVar.f7042g != (dVar = new d(context2, bVar.f2978d.intValue()))) {
            iVar.b(dVar, context2);
            textPaint.setColor(bVar.f2977c.intValue());
            invalidateSelf();
            i();
            invalidateSelf();
        }
        int i7 = bVar.f2984l;
        if (i7 != -2) {
            this.f2967h = ((int) Math.pow(10.0d, ((double) i7) - 1.0d)) - 1;
        } else {
            this.f2967h = bVar.f2985m;
        }
        iVar.f7040e = true;
        i();
        invalidateSelf();
        iVar.f7040e = true;
        g();
        i();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(bVar.f2976b.intValue());
        if (gVar.f8783a.f8770c != colorStateListValueOf) {
            gVar.k(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(bVar.f2977c.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f2969l;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f2969l.get();
            WeakReference weakReference3 = this.f2970m;
            h(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        i();
        setVisible(bVar.f2992t.booleanValue(), false);
    }

    @Override // R5.h
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        c cVar = this.f2964e;
        b bVar = cVar.f3000b;
        String str = bVar.j;
        boolean z3 = str != null;
        WeakReference weakReference = this.f2960a;
        if (z3) {
            int i7 = bVar.f2984l;
            if (i7 == -2 || str == null || str.length() <= i7) {
                return str;
            }
            Context context = (Context) weakReference.get();
            if (context == null) {
                return "";
            }
            return String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i7 - 1), "…");
        }
        if (!f()) {
            return null;
        }
        int i9 = this.f2967h;
        b bVar2 = cVar.f3000b;
        if (i9 == -2 || d() <= this.f2967h) {
            return NumberFormat.getInstance(bVar2.f2986n).format(d());
        }
        Context context2 = (Context) weakReference.get();
        return context2 == null ? "" : String.format(bVar2.f2986n, context2.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f2967h), "+");
    }

    public final FrameLayout c() {
        WeakReference weakReference = this.f2970m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public final int d() {
        int i7 = this.f2964e.f3000b.k;
        if (i7 != -1) {
            return i7;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f2961b.draw(canvas);
        if (!e() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        i iVar = this.f2962c;
        iVar.f7036a.getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.f2966g - rect.exactCenterY();
        canvas.drawText(strB, this.f2965f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), iVar.f7036a);
    }

    public final boolean e() {
        return this.f2964e.f3000b.j != null || f();
    }

    public final boolean f() {
        b bVar = this.f2964e.f3000b;
        return bVar.j == null && bVar.k != -1;
    }

    public final void g() {
        Context context = (Context) this.f2960a.get();
        if (context == null) {
            return;
        }
        boolean zE = e();
        c cVar = this.f2964e;
        this.f2961b.setShapeAppearanceModel(Z5.k.a(context, zE ? cVar.f3000b.f2981g.intValue() : cVar.f3000b.f2979e.intValue(), e() ? cVar.f3000b.f2982h.intValue() : cVar.f3000b.f2980f.intValue(), new Z5.a(0)).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f2964e.f3000b.f2983i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f2963d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f2963d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(View view, FrameLayout frameLayout) {
        this.f2969l = new WeakReference(view);
        this.f2970m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        i();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0285  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            Method dump skipped, instruction units count: 736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F5.a.i():void");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, R5.h
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        c cVar = this.f2964e;
        cVar.f2999a.f2983i = i7;
        cVar.f3000b.f2983i = i7;
        this.f2962c.f7036a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
