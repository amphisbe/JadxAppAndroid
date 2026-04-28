package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ms {
    public static com.bytedance.adsdk.ed.JXf.ed.TH ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "r":
                    edVarZAy = pc.ZAy(jsonReader, qQVar, true);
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
        if (zNextBoolean) {
            return null;
        }
        return new com.bytedance.adsdk.ed.JXf.ed.TH(strNextString, edVarZAy);
    }
}
