package com.kwai.network.a;

import android.util.JsonReader;

/* JADX INFO: loaded from: classes3.dex */
public class mg implements tg<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mg f22731a = new mg();

    @Override // com.kwai.network.a.tg
    public Integer a(JsonReader jsonReader, float f5) {
        return Integer.valueOf(Math.round(u8.b(jsonReader) * f5));
    }
}
