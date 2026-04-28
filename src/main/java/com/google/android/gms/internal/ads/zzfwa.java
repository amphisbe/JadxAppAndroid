package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfwa extends zzfwc {
    public zzfwa(zzfwe zzfweVar, CharSequence charSequence, int i7) {
        super(zzfweVar, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.zzfwc
    public final int zzc(int i7) {
        return i7;
    }

    @Override // com.google.android.gms.internal.ads.zzfwc
    public final int zzd(int i7) {
        int i9 = i7 + 4000;
        if (i9 < ((zzfwc) this).zzb.length()) {
            return i9;
        }
        return -1;
    }
}
