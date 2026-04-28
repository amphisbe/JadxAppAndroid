package com.bytedance.adsdk.ed.qQ;

import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private float ZAy;
    private float ed;

    public JXf(float f5, float f10) {
        this.ZAy = f5;
        this.ed = f10;
    }

    public float ZAy() {
        return this.ZAy;
    }

    public float ed() {
        return this.ed;
    }

    public String toString() {
        return ZAy() + TextureRenderKeys.KEY_IS_X + ed();
    }

    public void ZAy(float f5, float f10) {
        this.ZAy = f5;
        this.ed = f10;
    }

    public boolean ed(float f5, float f10) {
        return this.ZAy == f5 && this.ed == f10;
    }

    public JXf() {
        this(1.0f, 1.0f);
    }
}
