package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class Vgq {
    public static com.bytedance.adsdk.ed.ZAy.ed.JEb ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        return new com.bytedance.adsdk.ed.ZAy.ed.JEb(qQVar, VN.ZAy(jsonReader, qQVar, com.bytedance.adsdk.ed.HFI.HFI.ZAy(), uH.ZAy, jsonReader.peek() == JsonToken.BEGIN_OBJECT, false));
    }
}
