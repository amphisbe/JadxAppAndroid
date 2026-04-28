package com.bytedance.adsdk.ZAy;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class par {
    public static Object ZAy(com.bytedance.adsdk.ZAy.ed.ZAy.ZAy zAy) {
        CjQ cjQZAy;
        if (zAy == null || (cjQZAy = ZAy(zAy.ZAy())) == null) {
            return null;
        }
        return cjQZAy.ZAy(null, zAy.ed());
    }

    public static CjQ ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "modArray":
                return new JEb();
            case "find":
                return new HFI();
            case "chunk":
                return new ZAy();
            case "exist":
                return new ys();
            case "decodeUrl":
                return new ed();
            case "translate":
                return new cMH();
            case "encodeUrl":
                return new pc();
            case "isDigit":
                return new qQ();
            default:
                return null;
        }
    }
}
