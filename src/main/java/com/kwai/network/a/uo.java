package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class uo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Object f23438a;

    public uo(@NonNull Object obj) {
        this.f23438a = obj;
    }

    @Nullable
    public j0[] a() {
        Object obj = this.f23438a;
        if (obj instanceof c1) {
            return ((c1) obj).f21853b;
        }
        if (obj instanceof r1) {
            return ((r1) obj).f23162c;
        }
        if (obj instanceof d1) {
            return ((d1) obj).f21899d;
        }
        if (obj instanceof v0) {
            return null;
        }
        if (obj instanceof y0) {
            return ((y0) obj).f23722d;
        }
        if (obj instanceof d2) {
            return ((d2) obj).f21903d;
        }
        return null;
    }
}
