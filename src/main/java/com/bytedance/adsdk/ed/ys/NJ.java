package com.bytedance.adsdk.ed.ys;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
class NJ {
    public static com.bytedance.adsdk.ed.JXf.ed.ys ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        com.bytedance.adsdk.ed.JXf.ZAy.pc pcVarEd = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        com.bytedance.adsdk.ed.JXf.ed.qQ qQVar2 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.JXf jXfZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.HFI hfiJXf = null;
        com.bytedance.adsdk.ed.JXf.ZAy.HFI hfiJXf2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    hfiJXf2 = pc.JXf(jsonReader, qQVar);
                    break;
                case "g":
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("k")) {
                            jXfZAy = pc.ZAy(jsonReader, qQVar, iNextInt);
                        } else if (strNextName2.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    pcVarEd = pc.ed(jsonReader, qQVar);
                    break;
                case "r":
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case "s":
                    hfiJXf = pc.JXf(jsonReader, qQVar);
                    break;
                case "t":
                    qQVar2 = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.ed.JXf.ed.qQ.LINEAR : com.bytedance.adsdk.ed.JXf.ed.qQ.RADIAL;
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
        return new com.bytedance.adsdk.ed.JXf.ed.ys(strNextString, qQVar2, fillType, jXfZAy, pcVarEd == null ? new com.bytedance.adsdk.ed.JXf.ZAy.pc(Collections.singletonList(new com.bytedance.adsdk.ed.qQ.ZAy(100))) : pcVarEd, hfiJXf, hfiJXf2, null, null, zNextBoolean);
    }
}
