package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class yk implements wi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<Class<?>, a<?>> f23851a = new HashMap<>();

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final T f23852a;

        public a(@Nullable T t10) {
            this.f23852a = t10;
        }
    }

    @Nullable
    public <T> T a(@NonNull Class<T> cls) {
        if (this.f23851a.get(cls) != null) {
            return this.f23851a.get(cls).f23852a;
        }
        return null;
    }

    public <T> void a(@NonNull Class<T> cls, @Nullable T t10) {
        if (t10 != null) {
            this.f23851a.put(cls, new a<>(t10));
        }
    }
}
