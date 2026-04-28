package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends View {
    private int CjQ;
    private final List<ZAy> GEA;
    private int HFI;
    private int[] JEb;
    private int JXf;
    private Xfermode QgL;
    private PorterDuff.Mode TH;
    Rect ZAy;
    private LinearGradient bzE;
    private Bitmap cMH;
    Rect ed;
    private Paint par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18164pc;
    private int qQ;
    private int ys;

    public static class ZAy {
        private final int ZAy;
        private int ed = 0;

        public ZAy(int i7) {
            this.ZAy = i7;
        }

        public void ZAy() {
            this.ed += this.ZAy;
        }
    }

    public QgL(Context context) {
        super(context);
        this.TH = PorterDuff.Mode.DST_IN;
        this.GEA = new ArrayList();
        ZAy();
    }

    private void ZAy() {
        this.JXf = com.bytedance.sdk.component.utils.hjQ.pc(getContext(), "tt_splash_unlock_image_arrow");
        this.f18164pc = Color.parseColor("#00ffffff");
        this.ys = Color.parseColor("#ffffffff");
        int color = Color.parseColor("#00ffffff");
        this.HFI = color;
        this.qQ = 10;
        this.CjQ = 40;
        this.JEb = new int[]{this.f18164pc, this.ys, color};
        setLayerType(1, null);
        this.par = new Paint(1);
        this.cMH = BitmapFactory.decodeResource(getResources(), this.JXf);
        this.QgL = new PorterDuffXfermode(this.TH);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.cMH, this.ZAy, this.ed, this.par);
        canvas.save();
        Iterator<ZAy> it = this.GEA.iterator();
        while (it.hasNext()) {
            ZAy next = it.next();
            this.bzE = new LinearGradient(next.ed, 0.0f, next.ed + this.CjQ, this.qQ, this.JEb, (float[]) null, Shader.TileMode.CLAMP);
            this.par.setColor(-1);
            this.par.setShader(this.bzE);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.par);
            this.par.setShader(null);
            next.ZAy();
            if (next.ed > getWidth()) {
                it.remove();
            }
        }
        this.par.setXfermode(this.QgL);
        canvas.drawBitmap(this.cMH, this.ZAy, this.ed, this.par);
        this.par.setXfermode(null);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        if (this.cMH == null) {
            return;
        }
        this.ZAy = new Rect(0, 0, this.cMH.getWidth(), this.cMH.getHeight());
        this.ed = new Rect(0, 0, getWidth(), getHeight());
    }

    public void ZAy(int i7) {
        this.GEA.add(new ZAy(i7));
        postInvalidate();
    }
}
