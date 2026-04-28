package com.bytedance.adsdk.ugeno.ZAy.ZAy;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import com.bytedance.adsdk.ugeno.qQ.ZAy;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc extends ZAy {
    private static final float GEA;
    private static final float NJ;
    private static final float bzE;
    private static final float uLe;
    private int CjQ;
    private ZAy.C0063ZAy HFI;
    private float JEb;
    private int JXf;
    private boolean QgL;
    private Path TH;
    private float YF;
    private int cMH;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Paint f17217pc;
    private int qQ;
    private Path ys;

    static {
        float radians = (float) Math.toRadians(30.0d);
        bzE = radians;
        GEA = (float) Math.tan(radians);
        NJ = (float) Math.cos(radians);
        uLe = (float) Math.sin(radians);
    }

    public pc(com.bytedance.adsdk.ugeno.ed.JXf jXf, JSONObject jSONObject) {
        super(jXf, jSONObject);
        this.QgL = true;
        Paint paint = new Paint();
        this.f17217pc = paint;
        paint.setAntiAlias(true);
        this.ys = new Path();
        this.JEb = this.ed.hjQ();
        this.TH = new Path();
    }

    private void JXf(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.ed.yZ() > 0.0f) {
                int i7 = this.cMH;
                float f5 = GEA;
                float fYZ = ((i7 * f5) + i7) * this.ed.yZ();
                this.TH.reset();
                this.TH.moveTo(fYZ, 0.0f);
                int i9 = this.par;
                float f10 = fYZ - (i9 * f5);
                this.TH.lineTo(f10, i9);
                this.TH.lineTo(f10 + this.JXf, this.par);
                this.TH.lineTo(this.JXf + fYZ, 0.0f);
                this.TH.close();
                float f11 = this.YF;
                float f12 = NJ * f11;
                float f13 = f11 * uLe;
                if (!this.QgL || this.HFI == null) {
                    float f14 = fYZ + f12;
                    int i10 = this.CjQ;
                    linearGradient = new LinearGradient(fYZ, 0.0f, f14, f13, new int[]{i10, this.qQ, i10}, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    linearGradient = new LinearGradient(fYZ, 0.0f, fYZ + f12, f13, this.HFI.ed, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.f17217pc.setShader(linearGradient);
                Path path = this.ys;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.TH, this.f17217pc);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ZAy(Canvas canvas) {
        JXf(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ed() {
        this.JXf = (int) CjQ.ZAy(this.ed.par().getContext(), this.ZAy.optInt("shineWidth", 30));
        String strOptString = this.ZAy.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        String str = TextUtils.isEmpty(strOptString) ? "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))" : strOptString;
        if (str.startsWith("linear")) {
            this.HFI = com.bytedance.adsdk.ugeno.qQ.ZAy.ed(str);
        } else {
            int iZAy = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str);
            this.qQ = iZAy;
            this.CjQ = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(iZAy, 32);
            this.QgL = false;
        }
        this.YF = NJ * this.JXf;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ZAy(int i7, int i9) {
        this.cMH = i7;
        this.par = i9;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i7, i9);
            Path path = this.ys;
            float f5 = this.JEb;
            path.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ed(Canvas canvas) {
        JXf(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public List<PropertyValuesHolder> JXf() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(pc(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
