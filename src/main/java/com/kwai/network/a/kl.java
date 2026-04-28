package com.kwai.network.a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class kl extends ll {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final RectF f22541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint f22542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f22543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Path f22544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f22545u;

    public kl(Context context) {
        super(context);
        this.f22541q = new RectF();
        this.f22542r = new Paint();
        this.f22543s = new Paint();
        this.f22544t = new Path();
        this.f22545u = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        f();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.f22544t.reset();
        this.f22544t.addRoundRect(this.f22541q, this.f22545u, Path.Direction.CW);
        canvas.saveLayer(this.f22541q, this.f22543s, 31);
        canvas.drawPath(this.f22544t, this.f22543s);
        canvas.saveLayer(this.f22541q, this.f22542r, 31);
        super.draw(canvas);
        canvas.restore();
    }

    public final void f() {
        this.f22543s.setAntiAlias(true);
        this.f22542r.setAntiAlias(true);
        this.f22542r.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        this.f22541q.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    public void setRoundRadius(int i7) {
        Arrays.fill(this.f22545u, i7);
        invalidate();
    }

    public void setRoundRadius(@NonNull bj bjVar) {
        float[] fArr = this.f22545u;
        float f5 = bjVar.f21836b;
        fArr[0] = f5;
        fArr[1] = f5;
        float f10 = bjVar.f21835a;
        fArr[2] = f10;
        fArr[3] = f10;
        float f11 = bjVar.f21838d;
        fArr[4] = f11;
        fArr[5] = f11;
        float f12 = bjVar.f21837c;
        fArr[6] = f12;
        fArr[7] = f12;
        invalidate();
    }
}
