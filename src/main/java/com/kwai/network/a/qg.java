package com.kwai.network.a;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class qg implements tg<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qg f23111a = new qg();

    @Override // com.kwai.network.a.tg
    public PointF a(JsonReader jsonReader, float f5) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek == JsonToken.BEGIN_ARRAY || jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
            return u8.a(jsonReader, f5);
        }
        if (jsonTokenPeek != JsonToken.NUMBER) {
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + jsonTokenPeek);
        }
        PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f5, ((float) jsonReader.nextDouble()) * f5);
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        return pointF;
    }
}
