package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class VN extends blP {
    private TextView ZAy;

    public VN(Context context, View view, int i7, int i9, int i10, JSONObject jSONObject) {
        super(context, view, i7, i9, i10, jSONObject);
    }

    @Override // com.bytedance.sdk.component.adexpress.HFI.blP
    public void ZAy(Context context, View view) {
        addView(view);
        this.ZAy = (TextView) findViewById(2097610747);
    }

    @Override // com.bytedance.sdk.component.adexpress.HFI.blP
    public void setShakeText(String str) {
        if (this.ZAy == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.ZAy.setText(str);
            return;
        }
        try {
            this.ZAy.setText(com.bytedance.sdk.component.utils.hjQ.ed(this.ZAy.getContext(), "tt_splash_default_click_shake"));
        } catch (Exception e2) {
            e2.getMessage();
        }
    }
}
