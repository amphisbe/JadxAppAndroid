package com.google.android.gms.internal.fido;

import com.mbridge.msdk.video.bt.component.e;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes2.dex */
public class zzdk {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;

    public zzdk(String str, Class cls, boolean z3) {
        this(str, cls, z3, true);
    }

    public static zzdk zza(String str, Class cls) {
        return new zzdk(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        String name = getClass().getName();
        return e.j(AbstractC4428f.c(name, "/"), this.zza, "[", cls.getName(), "]");
    }

    public final boolean zzb() {
        return this.zzc;
    }

    private zzdk(String str, Class cls, boolean z3, boolean z7) {
        zzfk.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z3;
        System.identityHashCode(this);
        for (int i7 = 0; i7 < 5; i7++) {
        }
    }
}
