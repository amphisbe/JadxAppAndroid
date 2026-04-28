package com.bytedance.sdk.openadsdk.activity;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long ZAy;
    private long ed;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        long j = this.ZAy;
        if (j > 0) {
            com.bytedance.sdk.openadsdk.utils.ys.ZAy(j);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.ed > 0) {
            this.ZAy = (SystemClock.elapsedRealtime() - this.ed) + this.ZAy;
            this.ed = 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.bytedance.sdk.openadsdk.utils.ys.JXf()) {
            this.ed = SystemClock.elapsedRealtime();
        }
    }
}
