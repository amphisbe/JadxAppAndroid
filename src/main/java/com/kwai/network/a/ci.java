package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ci implements fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Map<Integer, qj<?>> f21888a;

    public ci(@NonNull Map<Integer, qj<?>> map) {
        this.f21888a = map;
    }

    @Override // com.kwai.network.a.fl
    @Nullable
    public qj<?> a(int i7) {
        if (i7 != 0) {
            return this.f21888a.get(Integer.valueOf(i7));
        }
        return null;
    }

    @Override // com.kwai.network.a.fl
    @NonNull
    public Map<Integer, qj<?>> a() {
        return this.f21888a;
    }
}
