package com.google.android.gms.internal.common;

import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
final class zzt extends zzw {
    final /* synthetic */ zzu zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzt(zzu zzuVar, zzx zzxVar, CharSequence charSequence) {
        super(zzxVar, charSequence);
        this.zza = zzuVar;
    }

    @Override // com.google.android.gms.internal.common.zzw
    public final int zzc(int i7) {
        return i7 + 1;
    }

    @Override // com.google.android.gms.internal.common.zzw
    public final int zzd(int i7) {
        CharSequence charSequence = ((zzw) this).zzb;
        int length = charSequence.length();
        zzs.zzb(i7, length, TextureRenderKeys.KEY_IS_INDEX);
        while (i7 < length) {
            zzu zzuVar = this.zza;
            if (zzuVar.zza.zza(charSequence.charAt(i7))) {
                return i7;
            }
            i7++;
        }
        return -1;
    }
}
