package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class uBq implements bE<com.bytedance.adsdk.ed.qQ.JXf> {
    public static final uBq ZAy = new uBq();

    private uBq() {
    }

    @Override // com.bytedance.adsdk.ed.ys.bE
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ed.qQ.JXf ed(JsonReader jsonReader, float f5) throws IOException {
        boolean z3 = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z3) {
            jsonReader.beginArray();
        }
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z3) {
            jsonReader.endArray();
        }
        return new com.bytedance.adsdk.ed.qQ.JXf((fNextDouble / 100.0f) * f5, (fNextDouble2 / 100.0f) * f5);
    }
}
