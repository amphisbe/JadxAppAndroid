package com.bytedance.adsdk.ed.ed;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.ed.JXf;
import com.bytedance.adsdk.ed.JXf.qQ;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AssetManager f17190pc;
    private JXf ys;
    private final qQ<String> ZAy = new qQ<>();
    private final Map<qQ<String>, Typeface> ed = new HashMap();
    private final Map<String, Typeface> JXf = new HashMap();
    private String HFI = ".ttf";

    public ZAy(Drawable.Callback callback, JXf jXf) {
        this.ys = jXf;
        if (callback instanceof View) {
            this.f17190pc = ((View) callback).getContext().getAssets();
        } else {
            this.f17190pc = null;
        }
    }

    private Typeface ed(com.bytedance.adsdk.ed.JXf.JXf jXf) {
        Typeface typefaceCreateFromAsset;
        String strZAy = jXf.ZAy();
        Typeface typeface = this.JXf.get(strZAy);
        if (typeface != null) {
            return typeface;
        }
        String strJXf = jXf.JXf();
        String strEd = jXf.ed();
        JXf jXf2 = this.ys;
        if (jXf2 != null) {
            typefaceCreateFromAsset = jXf2.ZAy(strZAy, strJXf, strEd);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.ys.ZAy(strZAy);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        JXf jXf3 = this.ys;
        if (jXf3 != null && typefaceCreateFromAsset == null) {
            String strEd2 = jXf3.ed(strZAy, strJXf, strEd);
            if (strEd2 == null) {
                strEd2 = this.ys.ed(strZAy);
            }
            if (strEd2 != null) {
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset(this.f17190pc, strEd2);
                } catch (Throwable unused) {
                    typefaceCreateFromAsset = Typeface.DEFAULT;
                }
            }
        }
        if (jXf.pc() != null) {
            return jXf.pc();
        }
        if (typefaceCreateFromAsset == null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.f17190pc, "fonts/" + strZAy + this.HFI);
            } catch (Throwable unused2) {
                typefaceCreateFromAsset = Typeface.DEFAULT;
            }
        }
        this.JXf.put(strZAy, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public void ZAy(JXf jXf) {
        this.ys = jXf;
    }

    public void ZAy(String str) {
        this.HFI = str;
    }

    public Typeface ZAy(com.bytedance.adsdk.ed.JXf.JXf jXf) {
        this.ZAy.ZAy(jXf.ZAy(), jXf.JXf());
        Typeface typeface = this.ed.get(this.ZAy);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceZAy = ZAy(ed(jXf), jXf.JXf());
        this.ed.put(this.ZAy, typefaceZAy);
        return typefaceZAy;
    }

    private Typeface ZAy(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i7 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i7 ? typeface : Typeface.create(typeface, i7);
    }
}
