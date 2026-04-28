package com.bytedance.adsdk.ugeno.ZAy.ZAy;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys extends ZAy {
    private boolean CjQ;
    private float HFI;
    private boolean JEb;
    private float JXf;
    private Path QgL;
    private PorterDuffXfermode TH;
    private Path cMH;
    private Path par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f17218pc;
    private String qQ;
    private Paint ys;

    public ys(com.bytedance.adsdk.ugeno.ed.JXf jXf, JSONObject jSONObject) {
        super(jXf, jSONObject);
        this.CjQ = true;
        this.JEb = true;
        Paint paint = new Paint();
        this.ys = paint;
        paint.setAntiAlias(true);
        this.ed.par().setLayerType(2, null);
        this.TH = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.cMH = new Path();
        this.par = new Path();
        this.QgL = new Path();
        this.ys.setXfermode(this.TH);
    }

    private void JXf(Canvas canvas) {
        int iRW;
        int iRW2;
        if (this.ed.RW() <= 0.0f) {
            this.ys.setXfermode(this.TH);
            canvas.drawRect(0.0f, 0.0f, this.JXf, this.f17218pc, this.ys);
            return;
        }
        iRW = (int) (this.ed.RW() * this.JXf);
        iRW2 = (int) (this.ed.RW() * this.f17218pc);
        this.ys.setXfermode(this.TH);
        String str = this.qQ;
        str.getClass();
        switch (str) {
            case "bottom":
                canvas.drawRect(0.0f, iRW2, this.JXf, this.f17218pc, this.ys);
                break;
            case "center":
                this.cMH.reset();
                this.par.reset();
                this.QgL.reset();
                Path.Direction direction = Path.Direction.CW;
                this.cMH.addCircle(this.JXf / 2.0f, this.f17218pc / 2.0f, iRW, direction);
                Path path = this.par;
                float f5 = this.JXf;
                path.addRect(f5 / 2.0f, 0.0f, f5, this.f17218pc, direction);
                Path path2 = this.par;
                Path path3 = this.cMH;
                Path.Op op = Path.Op.DIFFERENCE;
                path2.op(path3, op);
                this.QgL.addRect(0.0f, 0.0f, this.JXf / 2.0f, this.f17218pc, direction);
                this.QgL.op(this.cMH, op);
                canvas.drawPath(this.par, this.ys);
                canvas.drawPath(this.QgL, this.ys);
                break;
            case "top":
                canvas.drawRect(0.0f, 0.0f, this.JXf, this.f17218pc - iRW2, this.ys);
                break;
            case "left":
                canvas.drawRect(0.0f, 0.0f, this.JXf - iRW, this.f17218pc, this.ys);
                break;
            case "right":
                canvas.drawRect(iRW, 0.0f, this.JXf, this.f17218pc, this.ys);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ZAy(Canvas canvas) {
        JXf(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ed() {
        this.HFI = (float) this.ZAy.optDouble("start", 0.0d);
        this.qQ = this.ZAy.optString("direction", TtmlNode.CENTER);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ZAy(int i7, int i9) {
        if (i7 > 0 && this.CjQ) {
            this.JXf = i7;
            this.CjQ = false;
        }
        if (i9 <= 0 || !this.JEb) {
            return;
        }
        this.f17218pc = i9;
        this.JEb = false;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ed(Canvas canvas) {
        JXf(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public List<PropertyValuesHolder> JXf() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(pc(), this.HFI, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
