package com.bytedance.sdk.openadsdk.core.cMH.ed;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.adsdk.ugeno.JEb.HFI.ed {
    public ZAy(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.HFI.ed
    public void par(String str) {
        super.par(str);
        if (TextUtils.isEmpty(str) || TextUtils.equals("null", str)) {
            return;
        }
        try {
            String str2 = String.format(hjQ.ZAy(this.ed, "tt_comment_num"), Integer.valueOf(Integer.parseInt(str)));
            ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).setText("(" + str2 + ")");
        } catch (Exception unused) {
        }
    }
}
