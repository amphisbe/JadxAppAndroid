package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.view.View;
import android.view.ViewGroup;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static volatile JXf ZAy;

    private JXf() {
    }

    public static JXf ZAy() {
        if (ZAy == null) {
            synchronized (JXf.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new JXf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public pc ZAy(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        if (zAy == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if (TextureRenderKeys.KEY_IS_SCALE.equals(zAy.JEb())) {
            return new par(view, zAy);
        }
        if ("translate".equals(zAy.JEb())) {
            return new GEA(view, zAy);
        }
        if ("ripple".equals(zAy.JEb())) {
            return new CjQ(view, zAy);
        }
        if ("marquee".equals(zAy.JEb())) {
            return new qQ(view, zAy);
        }
        if ("waggle".equals(zAy.JEb())) {
            return new NJ(view, zAy);
        }
        if ("shine".equals(zAy.JEb())) {
            return new QgL(view, zAy);
        }
        if ("swing".equals(zAy.JEb())) {
            return new bzE(view, zAy);
        }
        if ("fade".equals(zAy.JEb())) {
            return new ZAy(view, zAy);
        }
        if ("rubIn".equals(zAy.JEb())) {
            return new cMH(view, zAy);
        }
        if ("rotate".equals(zAy.JEb())) {
            return new JEb(view, zAy);
        }
        if ("cutIn".equals(zAy.JEb())) {
            return new HFI(view, zAy);
        }
        if ("stretch".equals(zAy.JEb())) {
            return new TH(view, zAy);
        }
        if ("bounce".equals(zAy.JEb())) {
            return new ys(view, zAy);
        }
        return null;
    }
}
