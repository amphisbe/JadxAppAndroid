package com.bytedance.sdk.component.ys.ys;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.ys.uLe;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends ZAy {
    private Bitmap JXf(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        return jXf.YF().ZAy(jXf.blP()).ZAy(jXf.cMH());
    }

    private Bitmap ed(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        Collection<uLe> collectionZAy = jXf.YF().ZAy();
        Bitmap bitmapZAy = null;
        if (collectionZAy == null) {
            return null;
        }
        Iterator<uLe> it = collectionZAy.iterator();
        while (it.hasNext() && (bitmapZAy = it.next().ZAy(jXf.cMH())) == null) {
        }
        return bitmapZAy;
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        int iQgL = jXf.QgL();
        Bitmap bitmapEd = (iQgL == 2 || iQgL == 1) ? (jXf.VN() || jXf.blP().JEb()) ? ed(jXf) : JXf(jXf) : null;
        if (bitmapEd == null) {
            jXf.ZAy(new QgL());
        } else {
            jXf.ZAy(new TH(bitmapEd, null, false));
        }
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "memory_cache";
    }
}
