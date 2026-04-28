package com.bytedance.sdk.openadsdk.pc.ZAy;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public class CjQ implements com.bytedance.sdk.component.HFI.ZAy.ZAy.ys {
    public static final CjQ ZAy = new CjQ();
    private volatile SQLiteDatabase ed;

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ys
    public String HFI() {
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ys
    public String JXf() {
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ys
    public SQLiteDatabase ZAy(Context context) {
        if (this.ed == null) {
            synchronized (this) {
                try {
                    if (this.ed == null) {
                        this.ed = com.bytedance.sdk.openadsdk.core.ys.ZAy(context).ZAy().ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ys
    public String ed() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ys
    public String pc() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ys
    public String ys() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ys
    public String ZAy() {
        return "loghighpriority";
    }
}
