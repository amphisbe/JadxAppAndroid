package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzdwm extends Exception {
    private final int zza;

    public zzdwm(int i7) {
        this.zza = i7;
    }

    public final int zza() {
        return this.zza;
    }

    public zzdwm(int i7, String str) {
        super(str);
        this.zza = i7;
    }

    public zzdwm(int i7, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }
}
