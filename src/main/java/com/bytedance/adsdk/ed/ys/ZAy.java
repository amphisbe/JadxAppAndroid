package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static com.bytedance.adsdk.ed.JXf.ZAy.ys ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(Vgq.ZAy(jsonReader, qQVar));
            }
            jsonReader.endArray();
            nZD.ZAy(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.ed.qQ.ZAy(blP.ed(jsonReader, com.bytedance.adsdk.ed.HFI.HFI.ZAy())));
        }
        return new com.bytedance.adsdk.ed.JXf.ZAy.ys(arrayList);
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> ed(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.ed.JXf.ZAy.ys ysVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy2 = null;
        boolean z3 = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "k":
                    ysVarZAy = ZAy(jsonReader, qQVar);
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        edVarZAy = pc.ZAy(jsonReader, qQVar);
                        break;
                    } else {
                        z3 = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        edVarZAy2 = pc.ZAy(jsonReader, qQVar);
                        break;
                    } else {
                        z3 = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z3) {
            qQVar.ZAy("Lottie doesn't support expressions.");
        }
        return ysVarZAy != null ? ysVarZAy : new com.bytedance.adsdk.ed.JXf.ZAy.JEb(edVarZAy, edVarZAy2);
    }
}
