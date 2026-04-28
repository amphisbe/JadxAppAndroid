package com.bytedance.sdk.openadsdk.YF.ZAy;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.ys.CjQ;
import com.bytedance.sdk.component.ys.NJ;
import com.bytedance.sdk.component.ys.cMH;
import com.bytedance.sdk.component.ys.par;
import com.bytedance.sdk.openadsdk.JEb.pc;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.YF.ZAy.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0100ZAy {
        void ZAy(int i7, String str, Throwable th);

        void ZAy(String str, ed edVar);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy zAy, final InterfaceC0100ZAy interfaceC0100ZAy, int i7, int i9, ImageView.ScaleType scaleType, String str, final int i10, hjQ hjq) {
        cMH cmhZAy = pc.ZAy(zAy.ZAy).ZAy(zAy.ed).ZAy(i7).ed(i9).ys(DZJ.ys(uLe.ZAy())).pc(DZJ.JXf(uLe.ZAy())).ed(str).ZAy(scaleType).ZAy(!TextUtils.isEmpty(str));
        if (i10 > 0) {
            cmhZAy.JXf(2).ZAy(new CjQ() { // from class: com.bytedance.sdk.openadsdk.YF.ZAy.ZAy.1
                @Override // com.bytedance.sdk.component.ys.CjQ
                public Bitmap ZAy(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.pc.ZAy.ZAy(uLe.ZAy(), bitmap, i10);
                }
            });
        } else {
            cmhZAy.JXf(1);
        }
        cmhZAy.ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, zAy.ZAy, new NJ() { // from class: com.bytedance.sdk.openadsdk.YF.ZAy.ZAy.2
            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(par parVar) {
                ZAy.this.ZAy(parVar, interfaceC0100ZAy);
            }

            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(int i11, String str2, Throwable th) {
                ZAy.this.ZAy(i11, str2, th, interfaceC0100ZAy);
            }
        }));
    }

    public void ZAy(par parVar, InterfaceC0100ZAy interfaceC0100ZAy) {
        if (interfaceC0100ZAy != null) {
            Object objEd = parVar.ed();
            int iZAy = ZAy(parVar);
            if (objEd instanceof Drawable) {
                interfaceC0100ZAy.ZAy(parVar.ZAy(), new ed((Drawable) objEd, iZAy));
                return;
            }
            if (objEd instanceof byte[]) {
                interfaceC0100ZAy.ZAy(parVar.ZAy(), new ed((byte[]) objEd, iZAy));
                return;
            }
            if (objEd instanceof Bitmap) {
                interfaceC0100ZAy.ZAy(parVar.ZAy(), new ed((Bitmap) objEd, parVar.JXf() instanceof Bitmap ? (Bitmap) parVar.JXf() : null, iZAy));
            } else {
                interfaceC0100ZAy.ZAy(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int ZAy(par parVar) {
        Object obj;
        Map<String, String> mapPc = parVar.pc();
        if (mapPc == null || (obj = mapPc.get(CampaignEx.JSON_KEY_IMAGE_SIZE)) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public void ZAy(int i7, String str, Throwable th, InterfaceC0100ZAy interfaceC0100ZAy) {
        if (interfaceC0100ZAy != null) {
            interfaceC0100ZAy.ZAy(i7, str, th);
        }
    }
}
