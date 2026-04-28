package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends lw {
    private VN ZAy;

    public HFI(Context context, int i7, int i9, int i10, JSONObject jSONObject) {
        super(context);
        ZAy(context, i7, i9, i10, jSONObject);
    }

    private void ZAy(Context context, int i7, int i9, int i10, JSONObject jSONObject) {
        VN vn = new VN(context, com.bytedance.sdk.component.adexpress.JXf.ZAy.JXf(context), i7, i9, i10, jSONObject);
        this.ZAy = vn;
        addView(vn);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.ZAy.setLayoutParams(layoutParams);
    }

    public VN getShakeView() {
        return this.ZAy;
    }

    public void setShakeText(String str) {
        if (this.ZAy == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.ZAy.setShakeText("");
        } else {
            this.ZAy.setShakeText(str);
        }
    }
}
