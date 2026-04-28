package com.bytedance.adsdk.ed.JXf;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private final String JXf;
    public final float ZAy;
    public final float ed;

    public HFI(String str, float f5, float f10) {
        this.JXf = str;
        this.ed = f10;
        this.ZAy = f5;
    }

    public boolean ZAy(String str) {
        if (this.JXf.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.JXf.endsWith("\r")) {
            String str2 = this.JXf;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
