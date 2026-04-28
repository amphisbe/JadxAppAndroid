package M5;

import R5.h;
import R5.i;
import R5.k;
import Z5.f;
import Z5.g;
import Z5.j;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends g implements Drawable.Callback, h {

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final int[] f5699G0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final ShapeDrawable f5700H0 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f5701A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public ColorStateList f5702A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f5703B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public WeakReference f5704B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f5705C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public TextUtils.TruncateAt f5706C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float f5707D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f5708D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ColorStateList f5709E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f5710E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public CharSequence f5711F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f5712F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f5713G;
    public Drawable H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public ColorStateList f5714I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f5715J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f5716K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f5717L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Drawable f5718M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public RippleDrawable f5719N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public ColorStateList f5720O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f5721P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public SpannableStringBuilder f5722Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f5723R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f5724S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Drawable f5725T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ColorStateList f5726U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public D5.c f5727V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public D5.c f5728W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f5729X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f5730Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f5731Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f5732a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f5733b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f5734c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f5735d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f5736e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Context f5737f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Paint f5738g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Paint.FontMetrics f5739h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final RectF f5740i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final PointF f5741j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Path f5742k0;
    public final i l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f5743m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f5744n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f5745o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f5746p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f5747q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f5748r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f5749s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f5750t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f5751u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorFilter f5752v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public PorterDuffColorFilter f5753w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f5754x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f5755y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public PorterDuff.Mode f5756y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f5757z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int[] f5758z0;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action);
        this.f5703B = -1.0f;
        this.f5738g0 = new Paint(1);
        this.f5739h0 = new Paint.FontMetrics();
        this.f5740i0 = new RectF();
        this.f5741j0 = new PointF();
        this.f5742k0 = new Path();
        this.f5751u0 = 255;
        this.f5756y0 = PorterDuff.Mode.SRC_IN;
        this.f5704B0 = new WeakReference(null);
        i(context);
        this.f5737f0 = context;
        i iVar = new i(this);
        this.l0 = iVar;
        this.f5711F = "";
        iVar.f7036a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f5699G0;
        setState(iArr);
        if (!Arrays.equals(this.f5758z0, iArr)) {
            this.f5758z0 = iArr;
            if (T()) {
                w(getState(), iArr);
            }
        }
        this.f5708D0 = true;
        int[] iArr2 = X5.a.f8314a;
        f5700H0.setTint(-1);
    }

    public static void U(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean t(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean u(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(boolean z3) {
        if (this.f5724S != z3) {
            boolean zR = R();
            this.f5724S = z3;
            boolean zR2 = R();
            if (zR != zR2) {
                if (zR2) {
                    o(this.f5725T);
                } else {
                    U(this.f5725T);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void B(float f5) {
        if (this.f5703B != f5) {
            this.f5703B = f5;
            j jVarE = this.f8783a.f8768a.e();
            jVarE.f8809e = new Z5.a(f5);
            jVarE.f8810f = new Z5.a(f5);
            jVarE.f8811g = new Z5.a(f5);
            jVarE.f8812h = new Z5.a(f5);
            setShapeAppearanceModel(jVarE.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void C(Drawable drawable) {
        ?? r02;
        Object obj = this.H;
        if (obj != null) {
            boolean z3 = obj instanceof F.g;
            r02 = obj;
            if (z3) {
                r02 = 0;
            }
        } else {
            r02 = 0;
        }
        if (r02 != drawable) {
            float fQ = q();
            this.H = drawable != null ? drawable.mutate() : null;
            float fQ2 = q();
            U(r02);
            if (S()) {
                o(this.H);
            }
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void D(float f5) {
        if (this.f5715J != f5) {
            float fQ = q();
            this.f5715J = f5;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void E(ColorStateList colorStateList) {
        this.f5716K = true;
        if (this.f5714I != colorStateList) {
            this.f5714I = colorStateList;
            if (S()) {
                F.a.h(this.H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void F(boolean z3) {
        if (this.f5713G != z3) {
            boolean zS = S();
            this.f5713G = z3;
            boolean zS2 = S();
            if (zS != zS2) {
                if (zS2) {
                    o(this.H);
                } else {
                    U(this.H);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        if (this.f5705C != colorStateList) {
            this.f5705C = colorStateList;
            if (this.f5712F0) {
                f fVar = this.f8783a;
                if (fVar.f8771d != colorStateList) {
                    fVar.f8771d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void H(float f5) {
        if (this.f5707D != f5) {
            this.f5707D = f5;
            this.f5738g0.setStrokeWidth(f5);
            if (this.f5712F0) {
                this.f8783a.j = f5;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final void I(Drawable drawable) {
        ?? r12;
        Object obj = this.f5718M;
        if (obj != null) {
            boolean z3 = obj instanceof F.g;
            r12 = obj;
            if (z3) {
                r12 = 0;
            }
        } else {
            r12 = 0;
        }
        if (r12 != drawable) {
            float fR = r();
            this.f5718M = drawable != null ? drawable.mutate() : null;
            int[] iArr = X5.a.f8314a;
            this.f5719N = new RippleDrawable(X5.a.b(this.f5709E), this.f5718M, f5700H0);
            float fR2 = r();
            U(r12);
            if (T()) {
                o(this.f5718M);
            }
            invalidateSelf();
            if (fR != fR2) {
                v();
            }
        }
    }

    public final void J(float f5) {
        if (this.f5735d0 != f5) {
            this.f5735d0 = f5;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void K(float f5) {
        if (this.f5721P != f5) {
            this.f5721P = f5;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void L(float f5) {
        if (this.f5734c0 != f5) {
            this.f5734c0 = f5;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.f5720O != colorStateList) {
            this.f5720O = colorStateList;
            if (T()) {
                F.a.h(this.f5718M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(boolean z3) {
        if (this.f5717L != z3) {
            boolean zT = T();
            this.f5717L = z3;
            boolean zT2 = T();
            if (zT != zT2) {
                if (zT2) {
                    o(this.f5718M);
                } else {
                    U(this.f5718M);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void O(float f5) {
        if (this.f5731Z != f5) {
            float fQ = q();
            this.f5731Z = f5;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void P(float f5) {
        if (this.f5730Y != f5) {
            float fQ = q();
            this.f5730Y = f5;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        if (this.f5709E != colorStateList) {
            this.f5709E = colorStateList;
            this.f5702A0 = null;
            onStateChange(getState());
        }
    }

    public final boolean R() {
        return this.f5724S && this.f5725T != null && this.f5749s0;
    }

    public final boolean S() {
        return this.f5713G && this.H != null;
    }

    public final boolean T() {
        return this.f5717L && this.f5718M != null;
    }

    @Override // R5.h
    public final void a() {
        v();
        invalidateSelf();
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i7;
        RectF rectF;
        int i9;
        int i10;
        int i11;
        RectF rectF2;
        float f5;
        int iSave;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i7 = this.f5751u0) == 0) {
            return;
        }
        int iSaveLayerAlpha = i7 < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i7) : 0;
        boolean z3 = this.f5712F0;
        Paint paint = this.f5738g0;
        RectF rectF3 = this.f5740i0;
        if (!z3) {
            paint.setColor(this.f5743m0);
            paint.setStyle(Paint.Style.FILL);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, s(), s(), paint);
        }
        if (!this.f5712F0) {
            paint.setColor(this.f5744n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f5752v0;
            if (colorFilter == null) {
                colorFilter = this.f5753w0;
            }
            paint.setColorFilter(colorFilter);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, s(), s(), paint);
        }
        if (this.f5712F0) {
            super.draw(canvas);
        }
        if (this.f5707D > 0.0f && !this.f5712F0) {
            paint.setColor(this.f5746p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f5712F0) {
                ColorFilter colorFilter2 = this.f5752v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f5753w0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f10 = bounds.left;
            float f11 = this.f5707D / 2.0f;
            rectF3.set(f10 + f11, bounds.top + f11, bounds.right - f11, bounds.bottom - f11);
            float f12 = this.f5703B - (this.f5707D / 2.0f);
            canvas.drawRoundRect(rectF3, f12, f12, paint);
        }
        paint.setColor(this.f5747q0);
        paint.setStyle(Paint.Style.FILL);
        rectF3.set(bounds);
        if (this.f5712F0) {
            RectF rectF4 = new RectF(bounds);
            Path path = this.f5742k0;
            f fVar = this.f8783a;
            this.f8798r.a(fVar.f8768a, fVar.f8776i, rectF4, this.f8797q, path);
            e(canvas, paint, path, this.f8783a.f8768a, g());
        } else {
            canvas.drawRoundRect(rectF3, s(), s(), paint);
        }
        if (S()) {
            p(bounds, rectF3);
            float f13 = rectF3.left;
            float f14 = rectF3.top;
            canvas.translate(f13, f14);
            this.H.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.H.draw(canvas);
            canvas.translate(-f13, -f14);
        }
        if (R()) {
            p(bounds, rectF3);
            float f15 = rectF3.left;
            float f16 = rectF3.top;
            canvas.translate(f15, f16);
            this.f5725T.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.f5725T.draw(canvas);
            canvas.translate(-f15, -f16);
        }
        if (!this.f5708D0 || this.f5711F == null) {
            rectF = rectF3;
            i9 = iSaveLayerAlpha;
            i10 = 0;
            i11 = 255;
        } else {
            PointF pointF = this.f5741j0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f5711F;
            i iVar = this.l0;
            if (charSequence != null) {
                float fQ = q() + this.f5729X + this.f5732a0;
                if (F.b.a(this) == 0) {
                    pointF.x = bounds.left + fQ;
                } else {
                    pointF.x = bounds.right - fQ;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = iVar.f7036a;
                Paint.FontMetrics fontMetrics = this.f5739h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF3.setEmpty();
            if (this.f5711F != null) {
                float fQ2 = q() + this.f5729X + this.f5732a0;
                float fR = r() + this.f5736e0 + this.f5733b0;
                if (F.b.a(this) == 0) {
                    rectF3.left = bounds.left + fQ2;
                    rectF3.right = bounds.right - fR;
                } else {
                    rectF3.left = bounds.left + fR;
                    rectF3.right = bounds.right - fQ2;
                }
                rectF3.top = bounds.top;
                rectF3.bottom = bounds.bottom;
            }
            W5.d dVar = iVar.f7042g;
            TextPaint textPaint2 = iVar.f7036a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                iVar.f7042g.e(this.f5737f0, textPaint2, iVar.f7037b);
            }
            textPaint2.setTextAlign(align);
            String string = this.f5711F.toString();
            if (iVar.f7040e) {
                iVar.a(string);
                f5 = iVar.f7038c;
            } else {
                f5 = iVar.f7038c;
            }
            boolean z7 = Math.round(f5) > Math.round(rectF3.width());
            if (z7) {
                iSave = canvas.save();
                canvas.clipRect(rectF3);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.f5711F;
            if (z7 && this.f5706C0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF3.width(), this.f5706C0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f17 = pointF.x;
            float f18 = pointF.y;
            rectF = rectF3;
            i9 = iSaveLayerAlpha;
            i10 = 0;
            i11 = 255;
            canvas.drawText(charSequence2, 0, length, f17, f18, textPaint2);
            if (z7) {
                canvas.restoreToCount(iSave);
            }
        }
        if (T()) {
            rectF.setEmpty();
            if (T()) {
                float f19 = this.f5736e0 + this.f5735d0;
                if (F.b.a(this) == 0) {
                    float f20 = bounds.right - f19;
                    rectF2 = rectF;
                    rectF2.right = f20;
                    rectF2.left = f20 - this.f5721P;
                } else {
                    rectF2 = rectF;
                    float f21 = bounds.left + f19;
                    rectF2.left = f21;
                    rectF2.right = f21 + this.f5721P;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f22 = this.f5721P;
                float f23 = fExactCenterY - (f22 / 2.0f);
                rectF2.top = f23;
                rectF2.bottom = f23 + f22;
            } else {
                rectF2 = rectF;
            }
            float f24 = rectF2.left;
            float f25 = rectF2.top;
            canvas.translate(f24, f25);
            this.f5718M.setBounds(i10, i10, (int) rectF2.width(), (int) rectF2.height());
            int[] iArr = X5.a.f8314a;
            this.f5719N.setBounds(this.f5718M.getBounds());
            this.f5719N.jumpToCurrentState();
            this.f5719N.draw(canvas);
            canvas.translate(-f24, -f25);
        }
        if (this.f5751u0 < i11) {
            canvas.restoreToCount(i9);
        }
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f5751u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f5752v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f5701A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f5;
        float fQ = q() + this.f5729X + this.f5732a0;
        String string = this.f5711F.toString();
        i iVar = this.l0;
        if (iVar.f7040e) {
            iVar.a(string);
            f5 = iVar.f7038c;
        } else {
            f5 = iVar.f7038c;
        }
        return Math.min(Math.round(r() + f5 + fQ + this.f5733b0 + this.f5736e0), this.f5710E0);
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (this.f5712F0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f5701A, this.f5703B);
        } else {
            outline.setRoundRect(bounds, this.f5703B);
        }
        outline.setAlpha(this.f5751u0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        W5.d dVar;
        ColorStateList colorStateList;
        return t(this.f5755y) || t(this.f5757z) || t(this.f5705C) || !((dVar = this.l0.f7042g) == null || (colorStateList = dVar.j) == null || !colorStateList.isStateful()) || ((this.f5724S && this.f5725T != null && this.f5723R) || u(this.H) || u(this.f5725T) || t(this.f5754x0));
    }

    public final void o(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        F.b.b(drawable, F.b.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f5718M) {
            if (drawable.isStateful()) {
                drawable.setState(this.f5758z0);
            }
            F.a.h(drawable, this.f5720O);
            return;
        }
        Drawable drawable2 = this.H;
        if (drawable == drawable2 && this.f5716K) {
            F.a.h(drawable2, this.f5714I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i7) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i7);
        if (S()) {
            zOnLayoutDirectionChanged |= F.b.b(this.H, i7);
        }
        if (R()) {
            zOnLayoutDirectionChanged |= F.b.b(this.f5725T, i7);
        }
        if (T()) {
            zOnLayoutDirectionChanged |= F.b.b(this.f5718M, i7);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i7) {
        boolean zOnLevelChange = super.onLevelChange(i7);
        if (S()) {
            zOnLevelChange |= this.H.setLevel(i7);
        }
        if (R()) {
            zOnLevelChange |= this.f5725T.setLevel(i7);
        }
        if (T()) {
            zOnLevelChange |= this.f5718M.setLevel(i7);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // Z5.g, android.graphics.drawable.Drawable, R5.h
    public final boolean onStateChange(int[] iArr) {
        if (this.f5712F0) {
            super.onStateChange(iArr);
        }
        return w(iArr, this.f5758z0);
    }

    public final void p(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (S() || R()) {
            float f5 = this.f5729X + this.f5730Y;
            Drawable drawable = this.f5749s0 ? this.f5725T : this.H;
            float intrinsicWidth = this.f5715J;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (F.b.a(this) == 0) {
                float f10 = rect.left + f5;
                rectF.left = f10;
                rectF.right = f10 + intrinsicWidth;
            } else {
                float f11 = rect.right - f5;
                rectF.right = f11;
                rectF.left = f11 - intrinsicWidth;
            }
            Drawable drawable2 = this.f5749s0 ? this.f5725T : this.H;
            float fCeil = this.f5715J;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(k.d(this.f5737f0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float q() {
        if (!S() && !R()) {
            return 0.0f;
        }
        float f5 = this.f5730Y;
        Drawable drawable = this.f5749s0 ? this.f5725T : this.H;
        float intrinsicWidth = this.f5715J;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f5 + this.f5731Z;
    }

    public final float r() {
        if (T()) {
            return this.f5734c0 + this.f5721P + this.f5735d0;
        }
        return 0.0f;
    }

    public final float s() {
        return this.f5712F0 ? this.f8783a.f8768a.f8819e.a(g()) : this.f5703B;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        if (this.f5751u0 != i7) {
            this.f5751u0 = i7;
            invalidateSelf();
        }
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f5752v0 != colorFilter) {
            this.f5752v0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f5754x0 != colorStateList) {
            this.f5754x0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f5756y0 != mode) {
            this.f5756y0 = mode;
            ColorStateList colorStateList = this.f5754x0;
            this.f5753w0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z7) {
        boolean visible = super.setVisible(z3, z7);
        if (S()) {
            visible |= this.H.setVisible(z3, z7);
        }
        if (R()) {
            visible |= this.f5725T.setVisible(z3, z7);
        }
        if (T()) {
            visible |= this.f5718M.setVisible(z3, z7);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v() {
        d dVar = (d) this.f5704B0.get();
        if (dVar != null) {
            Chip chip = (Chip) dVar;
            chip.b(chip.f20187l);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    public final boolean w(int[] iArr, int[] iArr2) {
        boolean z3;
        boolean z7;
        ColorStateList colorStateList;
        boolean state = true;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f5755y;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f5743m0) : 0);
        if (this.f5743m0 != iC) {
            this.f5743m0 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f5757z;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f5744n0) : 0);
        if (this.f5744n0 != iC2) {
            this.f5744n0 = iC2;
            zOnStateChange = true;
        }
        int iG = E.a.g(iC2, iC);
        if ((this.f5745o0 != iG) | (this.f8783a.f8770c == null)) {
            this.f5745o0 = iG;
            k(ColorStateList.valueOf(iG));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.f5705C;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f5746p0) : 0;
        if (this.f5746p0 != colorForState) {
            this.f5746p0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f5702A0 == null || !X5.a.c(iArr)) ? 0 : this.f5702A0.getColorForState(iArr, this.f5747q0);
        if (this.f5747q0 != colorForState2) {
            this.f5747q0 = colorForState2;
        }
        W5.d dVar = this.l0.f7042g;
        int colorForState3 = (dVar == null || (colorStateList = dVar.j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f5748r0);
        if (this.f5748r0 != colorForState3) {
            this.f5748r0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z3 = false;
        } else {
            int length = state2.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                if (state2[i7] != 16842912) {
                    i7++;
                } else if (this.f5723R) {
                    z3 = true;
                }
            }
            z3 = false;
        }
        if (this.f5749s0 == z3 || this.f5725T == null) {
            z7 = false;
        } else {
            float fQ = q();
            this.f5749s0 = z3;
            if (fQ != q()) {
                zOnStateChange = true;
                z7 = true;
            } else {
                zOnStateChange = true;
                z7 = false;
            }
        }
        ColorStateList colorStateList5 = this.f5754x0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f5750t0) : 0;
        if (this.f5750t0 != colorForState4) {
            this.f5750t0 = colorForState4;
            ColorStateList colorStateList6 = this.f5754x0;
            PorterDuff.Mode mode = this.f5756y0;
            this.f5753w0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (u(this.H)) {
            state |= this.H.setState(iArr);
        }
        if (u(this.f5725T)) {
            state |= this.f5725T.setState(iArr);
        }
        if (u(this.f5718M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f5718M.setState(iArr3);
        }
        int[] iArr4 = X5.a.f8314a;
        if (u(this.f5719N)) {
            state |= this.f5719N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z7) {
            v();
        }
        return state;
    }

    public final void x(boolean z3) {
        if (this.f5723R != z3) {
            this.f5723R = z3;
            float fQ = q();
            if (!z3 && this.f5749s0) {
                this.f5749s0 = false;
            }
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void y(Drawable drawable) {
        if (this.f5725T != drawable) {
            float fQ = q();
            this.f5725T = drawable;
            float fQ2 = q();
            U(this.f5725T);
            o(this.f5725T);
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void z(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f5726U != colorStateList) {
            this.f5726U = colorStateList;
            if (this.f5724S && (drawable = this.f5725T) != null && this.f5723R) {
                F.a.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }
}
