package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
final class zzfvy extends zzfwc {
    final /* synthetic */ zzfva zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfvy(zzfwe zzfweVar, CharSequence charSequence, zzfva zzfvaVar) {
        super(zzfweVar, charSequence);
        this.zza = zzfvaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfwc
    public final int zzc(int i7) {
        return i7 + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfwc
    public final int zzd(int i7) {
        CharSequence charSequence = ((zzfwc) this).zzb;
        int length = charSequence.length();
        zzfvp.zzb(i7, length, TextureRenderKeys.KEY_IS_INDEX);
        while (i7 < length) {
            if (this.zza.zzb(charSequence.charAt(i7))) {
                return i7;
            }
            i7++;
        }
        return -1;
    }
}
