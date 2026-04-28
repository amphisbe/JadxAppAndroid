package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static com.bytedance.adsdk.ed.JXf.ZAy.cMH HFI(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        return new com.bytedance.adsdk.ed.JXf.ZAy.cMH(ZAy(jsonReader, com.bytedance.adsdk.ed.HFI.HFI.ZAy(), qQVar, JEb.ZAy));
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.HFI JXf(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        return new com.bytedance.adsdk.ed.JXf.ZAy.HFI(nZD.ZAy(jsonReader, qQVar, com.bytedance.adsdk.ed.HFI.HFI.ZAy(), Ztl.ZAy, true));
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.ed ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        return ZAy(jsonReader, qQVar, true);
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.pc ed(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        return new com.bytedance.adsdk.ed.JXf.ZAy.pc(ZAy(jsonReader, qQVar, YF.ZAy));
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.qQ pc(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        return new com.bytedance.adsdk.ed.JXf.ZAy.qQ(ZAy(jsonReader, qQVar, uBq.ZAy));
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.ZAy qQ(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        return new com.bytedance.adsdk.ed.JXf.ZAy.ZAy(ZAy(jsonReader, qQVar, qQ.ZAy));
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.CjQ ys(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        return new com.bytedance.adsdk.ed.JXf.ZAy.CjQ(ZAy(jsonReader, com.bytedance.adsdk.ed.HFI.HFI.ZAy(), qQVar, SEt.ZAy));
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.ed ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, boolean z3) throws IOException {
        return new com.bytedance.adsdk.ed.JXf.ZAy.ed(ZAy(jsonReader, z3 ? com.bytedance.adsdk.ed.HFI.HFI.ZAy() : 1.0f, qQVar, QgL.ZAy));
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.JXf ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, int i7) throws IOException {
        return new com.bytedance.adsdk.ed.JXf.ZAy.JXf(ZAy(jsonReader, qQVar, new GEA(i7)));
    }

    private static <T> List<com.bytedance.adsdk.ed.qQ.ZAy<T>> ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, bE<T> bEVar) throws IOException {
        return nZD.ZAy(jsonReader, qQVar, 1.0f, bEVar, false);
    }

    private static <T> List<com.bytedance.adsdk.ed.qQ.ZAy<T>> ZAy(JsonReader jsonReader, float f5, com.bytedance.adsdk.ed.qQ qQVar, bE<T> bEVar) throws IOException {
        return nZD.ZAy(jsonReader, qQVar, f5, bEVar, false);
    }
}
