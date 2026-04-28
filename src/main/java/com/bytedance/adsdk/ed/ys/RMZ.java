package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class RMZ {
    public static com.bytedance.adsdk.ed.JXf.ed.par ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> thEd = null;
        com.bytedance.adsdk.ed.JXf.ZAy.HFI hfiJXf = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "p":
                    thEd = ZAy.ed(jsonReader, qQVar);
                    break;
                case "r":
                    edVarZAy = pc.ZAy(jsonReader, qQVar);
                    break;
                case "s":
                    hfiJXf = pc.JXf(jsonReader, qQVar);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.ed.JXf.ed.par(strNextString, thEd, hfiJXf, edVarZAy, zNextBoolean);
    }
}
