package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import com.bytedance.adsdk.ed.JXf.ed.CjQ;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ycf {
    public static com.bytedance.adsdk.ed.JXf.ed.CjQ ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        jsonReader.beginObject();
        CjQ.ZAy zAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.CjQ cjQYs = null;
        com.bytedance.adsdk.ed.JXf.ZAy.pc pcVarEd = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "o":
                    pcVarEd = pc.ed(jsonReader, qQVar);
                    break;
                case "pt":
                    cjQYs = pc.ys(jsonReader, qQVar);
                    break;
                case "inv":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mode":
                    String strNextString = jsonReader.nextString();
                    strNextString.getClass();
                    switch (strNextString) {
                        case "a":
                            zAy = CjQ.ZAy.MASK_MODE_ADD;
                            break;
                        case "i":
                            qQVar.ZAy("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            zAy = CjQ.ZAy.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            zAy = CjQ.ZAy.MASK_MODE_NONE;
                            break;
                        case "s":
                            zAy = CjQ.ZAy.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            zAy = CjQ.ZAy.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.ed.JXf.ed.CjQ(zAy, cjQYs, pcVarEd, zNextBoolean);
    }
}
