package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static com.bytedance.adsdk.ed.JXf.ZAy.par ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.ed.JXf.ZAy.par parVarEd = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("a")) {
                parVarEd = ed(jsonReader, qQVar);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return parVarEd == null ? new com.bytedance.adsdk.ed.JXf.ZAy.par(null, null, null, null) : parVarEd;
    }

    private static com.bytedance.adsdk.ed.JXf.ZAy.par ed(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.ed.JXf.ZAy.ZAy zAyQQ = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ZAy zAyQQ2 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "t":
                    edVarZAy2 = pc.ZAy(jsonReader, qQVar);
                    break;
                case "fc":
                    zAyQQ = pc.qQ(jsonReader, qQVar);
                    break;
                case "sc":
                    zAyQQ2 = pc.qQ(jsonReader, qQVar);
                    break;
                case "sw":
                    edVarZAy = pc.ZAy(jsonReader, qQVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.ed.JXf.ZAy.par(zAyQQ, zAyQQ2, edVarZAy, edVarZAy2);
    }
}
