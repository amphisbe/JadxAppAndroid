package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class gp {
    public static com.bytedance.adsdk.ed.JXf.ed.QgL ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy2 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.QgL qgLZAy = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "c":
                    edVarZAy = pc.ZAy(jsonReader, qQVar, false);
                    break;
                case "o":
                    edVarZAy2 = pc.ZAy(jsonReader, qQVar, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "tr":
                    qgLZAy = JXf.ZAy(jsonReader, qQVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.ed.JXf.ed.QgL(strNextString, edVarZAy, edVarZAy2, qgLZAy, zNextBoolean);
    }
}
