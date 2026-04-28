package com.kwai.network.a;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class jl extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f22452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f22453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public mj f22456e;

    public jl(Context context) {
        super(context);
        this.f22452a = new Path();
        this.f22453b = new Paint();
        this.f22454c = false;
        this.f22455d = true;
        this.f22456e = new mj();
        a();
    }

    public static int a(@NonNull mj mjVar) {
        return Math.abs(mjVar.f22741b) + mjVar.f22740a;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return 0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return 0;
    }

    @Override // android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        if (this.f22454c) {
            this.f22454c = false;
            a(i10 - i7, i11 - i9);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        if (i7 <= 0 || i9 <= 0) {
            return;
        }
        if (getBackground() == null || this.f22455d || this.f22454c) {
            this.f22454c = false;
            a(i7, i9);
        }
    }

    public void setInvalidateShadowOnSizeChanged(boolean z3) {
        this.f22455d = z3;
    }

    public void setShadow(@Nullable mj mjVar) {
        if (mjVar != null) {
            this.f22456e = mjVar;
            int iAbs = Math.abs(mjVar.f22741b) + mjVar.f22740a;
            int iAbs2 = Math.abs(mjVar.f22742c) + mjVar.f22740a;
            setPaddingRelative(iAbs, iAbs2, iAbs, iAbs2);
            this.f22454c = true;
            requestLayout();
            invalidate();
        }
    }

    public final void a() {
        this.f22453b.setAntiAlias(true);
        this.f22453b.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r11, int r12) {
        /*
            r10 = this;
            r0 = 0
            com.kwai.network.a.mj r1 = r10.f22456e
            com.kwai.network.a.bj r2 = r1.f22744e
            int r3 = r1.f22740a
            float r3 = (float) r3
            int r4 = r1.f22741b
            float r4 = (float) r4
            int r5 = r1.f22742c
            float r5 = (float) r5
            int r1 = r1.f22743d
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ALPHA_8
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r11, r12, r6)
            android.graphics.Canvas r7 = new android.graphics.Canvas
            r7.<init>(r6)
            android.graphics.RectF r8 = new android.graphics.RectF
            float r11 = (float) r11
            float r11 = r11 - r3
            float r12 = (float) r12
            float r12 = r12 - r3
            r8.<init>(r3, r3, r11, r12)
            r11 = 0
            int r12 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r12 <= 0) goto L34
            float r12 = r8.top
            float r12 = r12 + r5
            r8.top = r12
            float r12 = r8.bottom
            float r12 = r12 - r5
        L31:
            r8.bottom = r12
            goto L49
        L34:
            int r12 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r12 >= 0) goto L49
            float r12 = r8.top
            float r9 = java.lang.Math.abs(r5)
            float r9 = r9 + r12
            r8.top = r9
            float r12 = r8.bottom
            float r9 = java.lang.Math.abs(r5)
            float r12 = r12 - r9
            goto L31
        L49:
            int r12 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r12 <= 0) goto L58
            float r11 = r8.left
            float r11 = r11 + r4
            r8.left = r11
            float r11 = r8.right
            float r11 = r11 - r4
        L55:
            r8.right = r11
            goto L6d
        L58:
            int r11 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r11 >= 0) goto L6d
            float r11 = r8.left
            float r12 = java.lang.Math.abs(r4)
            float r12 = r12 + r11
            r8.left = r12
            float r11 = r8.right
            float r12 = java.lang.Math.abs(r4)
            float r11 = r11 - r12
            goto L55
        L6d:
            android.graphics.Paint r11 = r10.f22453b
            r11.setColor(r0)
            boolean r11 = r10.isInEditMode()
            if (r11 != 0) goto L7d
            android.graphics.Paint r11 = r10.f22453b
            r11.setShadowLayer(r3, r4, r5, r1)
        L7d:
            android.graphics.Path r11 = r10.f22452a
            int r12 = r2.f21836b
            float r12 = (float) r12
            int r1 = r2.f21835a
            float r1 = (float) r1
            int r3 = r2.f21838d
            float r3 = (float) r3
            int r2 = r2.f21837c
            float r2 = (float) r2
            r4 = 8
            float[] r4 = new float[r4]
            r4[r0] = r12
            r0 = 1
            r4[r0] = r12
            r12 = 2
            r4[r12] = r1
            r12 = 3
            r4[r12] = r1
            r12 = 4
            r4[r12] = r3
            r12 = 5
            r4[r12] = r3
            r12 = 6
            r4[r12] = r2
            r12 = 7
            r4[r12] = r2
            android.graphics.Path$Direction r12 = android.graphics.Path.Direction.CW
            r11.addRoundRect(r8, r4, r12)
            android.graphics.Path r11 = r10.f22452a
            android.graphics.Paint r12 = r10.f22453b
            r7.drawPath(r11, r12)
            android.graphics.drawable.BitmapDrawable r11 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r12 = r10.getResources()
            r11.<init>(r12, r6)
            r10.setBackground(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.jl.a(int, int):void");
    }
}
