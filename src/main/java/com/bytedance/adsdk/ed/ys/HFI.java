package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class HFI {
    public static com.bytedance.adsdk.ed.JXf.ed.ed ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, int i7) throws IOException {
        boolean z3 = i7 == 3;
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> thEd = null;
        com.bytedance.adsdk.ed.JXf.ZAy.HFI hfiJXf = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z3 = false;
                        break;
                    } else {
                        z3 = true;
                        break;
                    }
                    break;
                case "p":
                    thEd = ZAy.ed(jsonReader, qQVar);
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
        return new com.bytedance.adsdk.ed.JXf.ed.ed(strNextString, thEd, hfiJXf, z3, zNextBoolean);
    }
}
