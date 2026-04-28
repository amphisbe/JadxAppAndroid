package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import com.kuaishou.weapon.p0.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ys {
    public static com.bytedance.adsdk.ed.JXf.ed.ZAy ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        com.bytedance.adsdk.ed.JXf.ed.ZAy zAy = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.ed.JXf.ed.ZAy zAyEd = ed(jsonReader, qQVar);
                    if (zAyEd != null) {
                        zAy = zAyEd;
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        return zAy;
    }

    private static com.bytedance.adsdk.ed.JXf.ed.ZAy ed(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.ed.JXf.ed.ZAy zAy = null;
        while (true) {
            boolean z3 = false;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                if (strNextName.equals(t.f21486c)) {
                    if (z3) {
                        zAy = new com.bytedance.adsdk.ed.JXf.ed.ZAy(pc.ZAy(jsonReader, qQVar));
                    } else {
                        jsonReader.skipValue();
                    }
                } else if (!strNextName.equals("ty")) {
                    jsonReader.skipValue();
                } else if (jsonReader.nextInt() == 0) {
                    z3 = true;
                }
            }
            jsonReader.endObject();
            return zAy;
        }
    }
}
