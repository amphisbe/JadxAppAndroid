package com.kwai.network.a;

import androidx.annotation.NonNull;
import h8.EnumC3630a;
import n8.AbstractC4042a;
import n8.b;

/* JADX INFO: loaded from: classes3.dex */
public class ot<T extends n8.b, R> implements p8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AbstractC4042a f22967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final EnumC3630a f22968b;

    public ot(@NonNull AbstractC4042a abstractC4042a, @NonNull EnumC3630a enumC3630a) {
        this.f22967a = abstractC4042a;
        this.f22968b = enumC3630a;
    }

    @Override // p8.c
    public void loadAd(@NonNull T t10) {
        this.f22967a.f35035a.onAdLoadFailed("", this.f22968b);
    }

    @Override // p8.c
    public void release() {
    }
}
