package com.bytedance.adsdk.ed.ZAy.ed;

import android.graphics.Color;
import android.graphics.Paint;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements ZAy.InterfaceC0052ZAy {
    private final ZAy<Float, Float> HFI;
    private final ZAy<Float, Float> JXf;
    private final ZAy.InterfaceC0052ZAy ZAy;
    private final ZAy<Integer, Integer> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final ZAy<Float, Float> f17176pc;
    private boolean qQ = true;
    private final ZAy<Float, Float> ys;

    public JXf(ZAy.InterfaceC0052ZAy interfaceC0052ZAy, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.ys.cMH cmh) {
        this.ZAy = interfaceC0052ZAy;
        ZAy<Integer, Integer> ZAy = cmh.ZAy().ZAy();
        this.ed = ZAy;
        ZAy.ZAy(this);
        zAy.ZAy(ZAy);
        ZAy<Float, Float> ZAy2 = cmh.ed().ZAy();
        this.JXf = ZAy2;
        ZAy2.ZAy(this);
        zAy.ZAy(ZAy2);
        ZAy<Float, Float> ZAy3 = cmh.JXf().ZAy();
        this.f17176pc = ZAy3;
        ZAy3.ZAy(this);
        zAy.ZAy(ZAy3);
        ZAy<Float, Float> ZAy4 = cmh.pc().ZAy();
        this.ys = ZAy4;
        ZAy4.ZAy(this);
        zAy.ZAy(ZAy4);
        ZAy<Float, Float> ZAy5 = cmh.ys().ZAy();
        this.HFI = ZAy5;
        ZAy5.ZAy(this);
        zAy.ZAy(ZAy5);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        this.qQ = true;
        this.ZAy.ZAy();
    }

    public void ZAy(Paint paint) {
        if (this.qQ) {
            this.qQ = false;
            double dFloatValue = ((double) this.f17176pc.qQ().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.ys.qQ().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.ed.qQ().intValue();
            paint.setShadowLayer(this.HFI.qQ().floatValue(), fSin, fCos, Color.argb(Math.round(this.JXf.qQ().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }
}
