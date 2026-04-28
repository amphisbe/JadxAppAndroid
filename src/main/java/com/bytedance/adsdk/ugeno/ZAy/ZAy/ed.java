package com.bytedance.adsdk.ugeno.ZAy.ZAy;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.view.ViewGroup;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ZAy {
    private Paint HFI;
    private int JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f17216pc;
    private int ys;

    public ed(com.bytedance.adsdk.ugeno.ed.JXf jXf, JSONObject jSONObject) {
        super(jXf, jSONObject);
        Paint paint = new Paint();
        this.HFI = paint;
        paint.setAntiAlias(true);
    }

    private void JXf(Canvas canvas) {
        try {
            if (this.ed.Zv() > 0.0f) {
                this.HFI.setColor(this.JXf);
                this.HFI.setAlpha((int) ((1.0f - this.ed.Zv()) * 255.0f));
                ((ViewGroup) this.ed.par().getParent()).setClipChildren(true);
                canvas.drawCircle(this.f17216pc, this.ys, Math.min(r0, r2) * 2 * this.ed.Zv(), this.HFI);
            }
        } catch (Throwable th) {
            Log.d("BaseEffectWrapper", "ripple animation error " + th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ZAy(Canvas canvas) {
        JXf(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ed() {
        this.JXf = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(this.ZAy.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR), -1);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy
    public void ZAy(int i7, int i9) {
        this.f17216pc = i7 / 2;
        this.ys = i9 / 2;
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
