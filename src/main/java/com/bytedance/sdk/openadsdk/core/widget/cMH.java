package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends qQ {
    private long ZAy;
    private long ed;

    public cMH(Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    public void JXf() {
        setVisibility(8);
        if (this.ZAy != 0) {
            this.ed = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.qQ
    public boolean ZAy() {
        return false;
    }

    public void ed(hjQ hjq, int i7) {
        if (isShown()) {
            return;
        }
        ed();
        setVisibility(0);
        this.ZAy = SystemClock.elapsedRealtime();
        ZAy(hjq, i7);
    }

    public long getDisplayDuration() {
        if (this.ZAy == 0) {
            return 0L;
        }
        if (this.ed == 0) {
            this.ed = SystemClock.elapsedRealtime();
        }
        return this.ed - this.ZAy;
    }

    public boolean pc() {
        return this.ZAy > 0 && this.ed > 0;
    }
}
