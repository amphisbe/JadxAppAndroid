package com.bytedance.sdk.component.ys.JXf;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.NJ;
import com.bytedance.sdk.component.ys.GEA;
import com.bytedance.sdk.component.ys.JXf.JXf;
import com.bytedance.sdk.component.ys.TH;
import com.bytedance.sdk.component.ys.YF;
import com.bytedance.sdk.component.ys.cMH;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ed implements GEA {
    private volatile HFI ZAy;

    private ed() {
    }

    public static GEA ZAy(Context context, TH th) {
        ed edVar = new ed();
        edVar.ed(context, th);
        return edVar;
    }

    private void ed(Context context, TH th) {
        if (this.ZAy != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (th == null) {
            th = ys.ZAy(context);
        }
        this.ZAy = new HFI(context, th);
    }

    @Override // com.bytedance.sdk.component.ys.GEA
    public cMH ZAy(String str) {
        return new JXf.ed(this.ZAy).JXf(str);
    }

    @Override // com.bytedance.sdk.component.ys.GEA
    public InputStream ZAy(String str, String str2) {
        if (this.ZAy != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = NJ.ZAy(str);
            }
            Collection<YF> collectionEd = this.ZAy.ed();
            if (collectionEd != null) {
                Iterator<YF> it = collectionEd.iterator();
                while (it.hasNext()) {
                    byte[] bArrZAy = it.next().ZAy(str2);
                    if (bArrZAy != null) {
                        return new ByteArrayInputStream(bArrZAy);
                    }
                }
            }
            Collection<com.bytedance.sdk.component.ys.JXf> collectionJXf = this.ZAy.JXf();
            if (collectionJXf != null) {
                Iterator<com.bytedance.sdk.component.ys.JXf> it2 = collectionJXf.iterator();
                while (it2.hasNext()) {
                    InputStream inputStreamZAy = it2.next().ZAy(str2);
                    if (inputStreamZAy != null) {
                        return inputStreamZAy;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.ys.GEA
    public boolean ZAy(String str, String str2, String str3) {
        if (this.ZAy == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = NJ.ZAy(str);
        }
        com.bytedance.sdk.component.ys.JXf jXfZAy = this.ZAy.ZAy(str3);
        if (jXfZAy != null) {
            return jXfZAy.ed(str2);
        }
        return false;
    }
}
