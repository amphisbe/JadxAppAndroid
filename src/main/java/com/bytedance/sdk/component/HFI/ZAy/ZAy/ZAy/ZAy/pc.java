package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy;

import android.content.Context;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class pc extends ZAy {
    public pc(Context context, com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        super(context, zAy);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.JXf
    public long HFI() {
        return com.bytedance.sdk.component.HFI.ZAy.qQ.ZAy.ed();
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy
    public byte JXf() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy, com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.JXf
    public String ed() {
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ys ysVarPc = CjQ.qQ().pc();
        if (ysVarPc != null) {
            return ysVarPc.ZAy();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy
    public byte pc() {
        return (byte) 0;
    }

    public static String JXf(String str) {
        return AbstractC4549a.g("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }
}
