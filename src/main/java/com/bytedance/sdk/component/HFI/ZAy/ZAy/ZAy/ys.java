package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public class ys implements com.bytedance.sdk.component.HFI.ZAy.ZAy.ys {
    public static final ys ZAy = new ys();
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
                        this.ed = new pc(context).getWritableDatabase();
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
