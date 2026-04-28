package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class Ztl implements bE<PointF> {
    public static final Ztl ZAy = new Ztl();

    private Ztl() {
    }

    @Override // com.bytedance.adsdk.ed.ys.bE
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public PointF ed(JsonReader jsonReader, float f5) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek != JsonToken.BEGIN_ARRAY && jsonTokenPeek != JsonToken.BEGIN_OBJECT) {
            if (jsonTokenPeek != JsonToken.NUMBER) {
                throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(String.valueOf(jsonTokenPeek)));
            }
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f5, ((float) jsonReader.nextDouble()) * f5);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        return blP.ed(jsonReader, f5);
    }
}
