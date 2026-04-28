package com.bytedance.adsdk.ed.ed;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.ed.HFI.HFI;
import com.bytedance.adsdk.ed.cMH;
import com.bytedance.adsdk.ed.pc;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static final Object ZAy = new Object();
    private final String JXf;
    private final Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private pc f17191pc;
    private final Map<String, cMH> ys;

    public ed(Drawable.Callback callback, String str, pc pcVar, Map<String, cMH> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.JXf = str;
        } else {
            this.JXf = str.concat("/");
        }
        this.ys = map;
        ZAy(pcVar);
        if (callback instanceof View) {
            this.ed = ((View) callback).getContext().getApplicationContext();
        } else {
            this.ed = null;
        }
    }

    private Bitmap ed(String str, Bitmap bitmap) {
        synchronized (ZAy) {
            this.ys.get(str).ZAy(bitmap);
        }
        return bitmap;
    }

    public void ZAy(pc pcVar) {
        this.f17191pc = pcVar;
    }

    public Bitmap ZAy(String str, Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmapPar = this.ys.get(str).par();
            ed(str, bitmap);
            return bitmapPar;
        }
        cMH cmh = this.ys.get(str);
        Bitmap bitmapPar2 = cmh.par();
        cmh.ZAy(null);
        return bitmapPar2;
    }

    public Bitmap ZAy(String str) {
        cMH cmh = this.ys.get(str);
        if (cmh == null) {
            return null;
        }
        Bitmap bitmapPar = cmh.par();
        if (bitmapPar != null) {
            return bitmapPar;
        }
        pc pcVar = this.f17191pc;
        if (pcVar != null) {
            return pcVar.ZAy(cmh);
        }
        Context context = this.ed;
        if (context == null) {
            return null;
        }
        String strJEb = cmh.JEb();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strJEb.startsWith("data:") && strJEb.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strJEb.substring(strJEb.indexOf(44) + 1), 0);
                return ed(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(this.JXf)) {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.JXf + strJEb), null, options);
                    if (bitmapDecodeStream == null) {
                        return null;
                    }
                    return ed(str, HFI.ZAy(bitmapDecodeStream, cmh.ZAy(), cmh.ed()));
                } catch (IllegalArgumentException unused2) {
                    return null;
                }
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException unused3) {
            return null;
        }
    }

    public boolean ZAy(Context context) {
        return (context == null && this.ed == null) || this.ed.equals(context);
    }
}
