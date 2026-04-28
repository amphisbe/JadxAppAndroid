package com.kwai.network.a;

import android.util.JsonReader;

/* JADX INFO: loaded from: classes3.dex */
public class kg implements tg<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kg f22524a = new kg();

    @Override // com.kwai.network.a.tg
    public Float a(JsonReader jsonReader, float f5) {
        return Float.valueOf(u8.b(jsonReader) * f5);
    }
}
