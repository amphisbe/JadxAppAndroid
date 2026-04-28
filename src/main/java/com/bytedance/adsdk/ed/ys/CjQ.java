package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class CjQ {
    public static com.bytedance.adsdk.ed.JXf.ed.JXf ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        com.bytedance.adsdk.ed.JXf.ed.JXf jXfZAy;
        String strNextString;
        jsonReader.beginObject();
        int iNextInt = 2;
        while (true) {
            jXfZAy = null;
            if (!jsonReader.hasNext()) {
                strNextString = null;
                break;
            }
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("d")) {
                if (strNextName.equals("ty")) {
                    strNextString = jsonReader.nextString();
                    break;
                }
                jsonReader.skipValue();
            } else {
                iNextInt = jsonReader.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString) {
            case "el":
                jXfZAy = HFI.ZAy(jsonReader, qQVar, iNextInt);
                break;
            case "fl":
                jXfZAy = Dvk.ZAy(jsonReader, qQVar);
                break;
            case "gf":
                jXfZAy = NJ.ZAy(jsonReader, qQVar);
                break;
            case "gr":
                jXfZAy = OB.ZAy(jsonReader, qQVar);
                break;
            case "gs":
                jXfZAy = uLe.ZAy(jsonReader, qQVar);
                break;
            case "mm":
                jXfZAy = zJF.ZAy(jsonReader);
                qQVar.ZAy("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case "rc":
                jXfZAy = RMZ.ZAy(jsonReader, qQVar);
                break;
            case "rd":
                jXfZAy = ms.ZAy(jsonReader, qQVar);
                break;
            case "rp":
                jXfZAy = gp.ZAy(jsonReader, qQVar);
                break;
            case "sh":
                jXfZAy = pOH.ZAy(jsonReader, qQVar);
                break;
            case "sr":
                jXfZAy = lU.ZAy(jsonReader, qQVar, iNextInt);
                break;
            case "st":
                jXfZAy = DZJ.ZAy(jsonReader, qQVar);
                break;
            case "tm":
                jXfZAy = NK.ZAy(jsonReader, qQVar);
                break;
            case "tr":
                jXfZAy = JXf.ZAy(jsonReader, qQVar);
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return jXfZAy;
    }
}
