package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.ed.JXf.ed.cMH;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class lU {
    public static com.bytedance.adsdk.ed.JXf.ed.cMH ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, int i7) throws IOException {
        boolean zNextBoolean = false;
        boolean z3 = i7 == 3;
        String strNextString = null;
        cMH.ZAy ZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> thEd = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy2 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy3 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy4 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy5 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy6 = null;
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
                case "r":
                    edVarZAy2 = pc.ZAy(jsonReader, qQVar, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ir":
                    edVarZAy3 = pc.ZAy(jsonReader, qQVar);
                    break;
                case "is":
                    edVarZAy5 = pc.ZAy(jsonReader, qQVar, false);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "or":
                    edVarZAy4 = pc.ZAy(jsonReader, qQVar);
                    break;
                case "os":
                    edVarZAy6 = pc.ZAy(jsonReader, qQVar, false);
                    break;
                case "pt":
                    edVarZAy = pc.ZAy(jsonReader, qQVar, false);
                    break;
                case "sy":
                    ZAy = cMH.ZAy.ZAy(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.ed.JXf.ed.cMH(strNextString, ZAy, edVarZAy, thEd, edVarZAy2, edVarZAy3, edVarZAy4, edVarZAy5, edVarZAy6, zNextBoolean, z3);
    }
}
