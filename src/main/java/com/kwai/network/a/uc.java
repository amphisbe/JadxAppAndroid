package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class uc<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final V f23391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Throwable f23392b;

    public uc(V v10) {
        this.f23391a = v10;
        this.f23392b = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc)) {
            return false;
        }
        uc ucVar = (uc) obj;
        V v10 = this.f23391a;
        if (v10 != null && v10.equals(ucVar.f23391a)) {
            return true;
        }
        Throwable th = this.f23392b;
        if (th == null || ucVar.f23392b == null) {
            return false;
        }
        return th.toString().equals(this.f23392b.toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23391a, this.f23392b});
    }

    public uc(Throwable th) {
        this.f23392b = th;
        this.f23391a = null;
    }
}
