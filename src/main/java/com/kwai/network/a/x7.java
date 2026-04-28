package com.kwai.network.a;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public enum x7 implements h0 {
    SWITCH_CRASH_RATE("crash_ration", "crash采样率");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23681a;

    x7(String str, String str2) {
        this.f23681a = str;
    }

    @Override // com.kwai.network.a.h0
    @NonNull
    public String a() {
        return this.f23681a;
    }
}
