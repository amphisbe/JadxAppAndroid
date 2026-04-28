package com.bytedance.adsdk.ugeno.ZAy.ZAy;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ZAy {
    private Paint CjQ;
    private View HFI;
    private PorterDuffXfermode JEb;
    private String JXf;
    private LinearGradient cMH;
    private Matrix par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f17215pc;
    private Paint qQ;
    private float ys;

    public JXf(com.bytedance.adsdk.ugeno.ed.JXf jXf, JSONObject jSONObject) {
        super(jXf, jSONObject);
        this.HFI = this.ed.par();
        Paint paint = new Paint();
        this.qQ = paint;
        paint.setAntiAlias(true);
        this.HFI.setLayerType(2, null);
        this.JEb = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.CjQ = new Paint();
        this.par = new Matrix();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void JXf(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.ZAy.ZAy.JXf.JXf(android.graphics.Canvas):void");
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ZAy(Canvas canvas) {
        JXf(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ed() {
        this.JXf = this.ZAy.optString("direction", TtmlNode.LEFT);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ZAy(int i7, int i9) {
        this.f17215pc = i7;
        this.ys = i9;
        String str = this.JXf;
        str.getClass();
        switch (str) {
            case "bottom":
                this.cMH = new LinearGradient(0.0f, -this.ys, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "top":
                this.cMH = new LinearGradient(0.0f, this.ys, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "left":
                this.cMH = new LinearGradient(this.f17215pc, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "right":
                this.cMH = new LinearGradient(-this.f17215pc, 0.0f, 0.0f, this.ys, 0, -1, Shader.TileMode.CLAMP);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ed(Canvas canvas) {
        JXf(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public List<PropertyValuesHolder> JXf() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.bytedance.adsdk.ugeno.ZAy.ys.ALPHA.ed(), 0.0f, 1.0f));
        return arrayList;
    }
}
