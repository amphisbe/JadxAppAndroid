package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends QgL {
    public JXf(Context context) {
        super(context);
        this.ed = false;
    }

    @Override // com.bytedance.sdk.openadsdk.common.QgL
    public void ZAy() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.JXf.1
            @Override // java.lang.Runnable
            public void run() {
                JXf jXf = JXf.this;
                if (jXf.ZAy != null) {
                    jXf.setVisibility(0);
                }
            }
        });
    }

    public void ZAy(hjQ hjq, String str, int i7, String str2, long j, boolean z3, int i9, long j9) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, i7, str2, SystemClock.elapsedRealtime() - j, z3, i9, j9);
            super.ed();
        }
    }
}
