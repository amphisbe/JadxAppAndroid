package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import com.bytedance.adsdk.ed.JXf.ed.blP;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class NK {
    public static com.bytedance.adsdk.ed.JXf.ed.blP ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        String strNextString = null;
        blP.ZAy ZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy2 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    edVarZAy2 = pc.ZAy(jsonReader, qQVar, false);
                    break;
                case "m":
                    ZAy = blP.ZAy.ZAy(jsonReader.nextInt());
                    break;
                case "o":
                    edVarZAy3 = pc.ZAy(jsonReader, qQVar, false);
                    break;
                case "s":
                    edVarZAy = pc.ZAy(jsonReader, qQVar, false);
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
        return new com.bytedance.adsdk.ed.JXf.ed.blP(strNextString, ZAy, edVarZAy, edVarZAy2, edVarZAy3, zNextBoolean);
    }
}
