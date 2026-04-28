package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class nZD {
    public static <T> List<com.bytedance.adsdk.ed.qQ.ZAy<T>> ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, float f5, bE<T> bEVar, boolean z3) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            qQVar.ZAy("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(VN.ZAy(jsonReader, qQVar, f5, bEVar, false, z3));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(VN.ZAy(jsonReader, qQVar, f5, bEVar, true, z3));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(VN.ZAy(jsonReader, qQVar, f5, bEVar, false, z3));
            }
        }
        jsonReader.endObject();
        ZAy(arrayList);
        return arrayList;
    }

    public static <T> void ZAy(List<? extends com.bytedance.adsdk.ed.qQ.ZAy<T>> list) {
        int i7;
        T t10;
        int size = list.size();
        int i9 = 0;
        while (true) {
            i7 = size - 1;
            if (i9 >= i7) {
                break;
            }
            com.bytedance.adsdk.ed.qQ.ZAy<T> zAy = list.get(i9);
            i9++;
            com.bytedance.adsdk.ed.qQ.ZAy<T> zAy2 = list.get(i9);
            zAy.qQ = Float.valueOf(zAy2.HFI);
            if (zAy.ed == null && (t10 = zAy2.ZAy) != null) {
                zAy.ed = t10;
                if (zAy instanceof com.bytedance.adsdk.ed.ZAy.ed.JEb) {
                    ((com.bytedance.adsdk.ed.ZAy.ed.JEb) zAy).ZAy();
                }
            }
        }
        com.bytedance.adsdk.ed.qQ.ZAy<T> zAy3 = list.get(i7);
        if ((zAy3.ZAy == null || zAy3.ed == null) && list.size() > 1) {
            list.remove(zAy3);
        }
    }
}
