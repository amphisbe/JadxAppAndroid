package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaau extends zzth {
    public zzaau(Throwable th, @Nullable zzti zztiVar, @Nullable Surface surface) {
        super(th, zztiVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
    }
}
