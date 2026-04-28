package com.kwai.network.a;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class rg implements tg<bh> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rg f23194a = new rg();

    @Override // com.kwai.network.a.tg
    public bh a(JsonReader jsonReader, float f5) throws IOException {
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
        return new bh((fNextDouble / 100.0f) * f5, (fNextDouble2 / 100.0f) * f5);
    }
}
