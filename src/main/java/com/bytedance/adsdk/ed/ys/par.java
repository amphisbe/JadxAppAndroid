package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import com.kuaishou.weapon.p0.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class par {
    private com.bytedance.adsdk.ed.JXf.ZAy.ed JXf;
    private com.bytedance.adsdk.ed.JXf.ZAy.ZAy ZAy;
    private com.bytedance.adsdk.ed.JXf.ZAy.ed ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.adsdk.ed.JXf.ZAy.ed f17199pc;
    private com.bytedance.adsdk.ed.JXf.ZAy.ed ys;

    private void ed(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals(t.f21486c)) {
                strNextString.getClass();
                switch (strNextString) {
                    case "Distance":
                        this.f17199pc = pc.ZAy(jsonReader, qQVar);
                        break;
                    case "Opacity":
                        this.ed = pc.ZAy(jsonReader, qQVar, false);
                        break;
                    case "Direction":
                        this.JXf = pc.ZAy(jsonReader, qQVar, false);
                        break;
                    case "Shadow Color":
                        this.ZAy = pc.qQ(jsonReader, qQVar);
                        break;
                    case "Softness":
                        this.ys = pc.ZAy(jsonReader, qQVar);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (strNextName.equals("nm")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    public cMH ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVar;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVar3;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVar4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    ed(jsonReader, qQVar);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        com.bytedance.adsdk.ed.JXf.ZAy.ZAy zAy = this.ZAy;
        if (zAy == null || (edVar = this.ed) == null || (edVar2 = this.JXf) == null || (edVar3 = this.f17199pc) == null || (edVar4 = this.ys) == null) {
            return null;
        }
        return new cMH(zAy, edVar, edVar2, edVar3, edVar4);
    }
}
