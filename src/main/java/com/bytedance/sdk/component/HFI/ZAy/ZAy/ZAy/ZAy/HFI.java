package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy;

import android.content.Context;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends qQ {
    public HFI(Context context, com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        super(context, zAy);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.qQ
    public byte JXf() {
        return (byte) 3;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.qQ
    public byte ZAy() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.qQ, com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.JXf
    public String ed() {
        return CjQ.qQ().pc().ys();
    }

    public static String ZAy(String str) {
        return AbstractC4549a.g("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }
}
