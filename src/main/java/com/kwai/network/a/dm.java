package com.kwai.network.a;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class dm<T> extends xl<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Class<T> f21963c;

    public dm(@NonNull ul ulVar, @NonNull Class<T> cls, @NonNull T t10) {
        super(ulVar, t10);
        this.f21963c = cls;
    }

    @Override // com.kwai.network.a.wl
    public boolean a() {
        this.f23713a.f23419c.a(this.f21963c, this.f23714b);
        return true;
    }
}
