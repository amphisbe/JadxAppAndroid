package com.bytedance.adsdk.ed.ys;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
class Dvk {
    public static com.bytedance.adsdk.ed.JXf.ed.GEA ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        com.bytedance.adsdk.ed.JXf.ZAy.pc pcVar = null;
        String strNextString = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ZAy zAyQQ = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        int iNextInt = 1;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "fillEnabled":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "c":
                    zAyQQ = pc.qQ(jsonReader, qQVar);
                    break;
                case "o":
                    pcVar = pc.ed(jsonReader, qQVar);
                    break;
                case "r":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "hd":
                    zNextBoolean2 = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (pcVar == null) {
            pcVar = new com.bytedance.adsdk.ed.JXf.ZAy.pc(Collections.singletonList(new com.bytedance.adsdk.ed.qQ.ZAy(100)));
        }
        return new com.bytedance.adsdk.ed.JXf.ed.GEA(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, zAyQQ, pcVar, zNextBoolean2);
    }
}
