package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import com.bytedance.adsdk.ed.JXf.ed.JEb;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class zJF {
    public static com.bytedance.adsdk.ed.JXf.ed.JEb ZAy(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        JEb.ZAy ZAy = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mm":
                    ZAy = JEb.ZAy.ZAy(jsonReader.nextInt());
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.ed.JXf.ed.JEb(strNextString, ZAy, zNextBoolean);
    }
}
