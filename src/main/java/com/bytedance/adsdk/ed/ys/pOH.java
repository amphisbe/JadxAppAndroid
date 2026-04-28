package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class pOH {
    public static com.bytedance.adsdk.ed.JXf.ed.uLe ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.ed.JXf.ZAy.CjQ cjQYs = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ks":
                    cjQYs = pc.ys(jsonReader, qQVar);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "ind":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.ed.JXf.ed.uLe(strNextString, iNextInt, cjQYs, zNextBoolean);
    }
}
