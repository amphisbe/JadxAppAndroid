package com.bytedance.sdk.openadsdk.uLe.JXf;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy {
    private final SharedPreferences ZAy;

    public ZAy(Context context) {
        this.ZAy = context.getSharedPreferences("pag_monitor_record", 0);
    }

    public long ZAy() {
        return this.ZAy.getLong("last_upload_time", 0L);
    }

    public void ZAy(long j) {
        SharedPreferences.Editor editorEdit = this.ZAy.edit();
        editorEdit.putLong("last_upload_time", j);
        editorEdit.apply();
    }
}
