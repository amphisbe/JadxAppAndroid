package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadq implements zzaea {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final zzadp zzc = new zzadp(new zzado() { // from class: com.google.android.gms.internal.ads.zzadm
        @Override // com.google.android.gms.internal.ads.zzado
        public final Constructor zza() throws IllegalAccessException, InvocationTargetException {
            int i7 = zzadq.zza;
            if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(zzadv.class).getConstructor(Integer.TYPE);
            }
            return null;
        }
    });
    private static final zzadp zzd = new zzadp(new zzado() { // from class: com.google.android.gms.internal.ads.zzadn
        @Override // com.google.android.gms.internal.ads.zzado
        public final Constructor zza() {
            int i7 = zzadq.zza;
            return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(zzadv.class).getConstructor(null);
        }
    });

    @Nullable
    private zzfyq zze;
    private final zzakr zzf = new zzakm();

    private final void zzb(int i7, List list) {
        switch (i7) {
            case 0:
                list.add(new zzamq());
                break;
            case 1:
                list.add(new zzams());
                break;
            case 2:
                list.add(new zzamu(0));
                break;
            case 3:
                list.add(new zzafi(0));
                break;
            case 4:
                zzadv zzadvVarZza = zzc.zza(0);
                if (zzadvVarZza == null) {
                    list.add(new zzaga(0));
                } else {
                    list.add(zzadvVarZza);
                }
                break;
            case 5:
                list.add(new zzagc());
                break;
            case 6:
                list.add(new zzahy(this.zzf, 0));
                break;
            case 7:
                list.add(new zzaie(0));
                break;
            case 8:
                zzakr zzakrVar = this.zzf;
                list.add(new zzajd(zzakrVar, 0, null, null, zzfyq.zzn(), null));
                list.add(new zzajj(zzakrVar, 0));
                break;
            case 9:
                list.add(new zzajz());
                break;
            case 10:
                list.add(new zzanz());
                break;
            case 11:
                if (this.zze == null) {
                    this.zze = zzfyq.zzn();
                }
                list.add(new zzaoj(1, 0, this.zzf, new zzeu(0L), new zzamw(0, this.zze), 112800));
                break;
            case 12:
                list.add(new zzaov());
                break;
            case 14:
                list.add(new zzagi(0));
                break;
            case 15:
                zzadv zzadvVarZza2 = zzd.zza(new Object[0]);
                if (zzadvVarZza2 != null) {
                    list.add(zzadvVarZza2);
                }
                break;
            case 16:
                list.add(new zzafn(0, this.zzf));
                break;
            case 17:
                list.add(new zzakk());
                break;
            case 18:
                list.add(new zzapa());
                break;
            case 19:
                list.add(new zzafv());
                break;
            case 20:
                list.add(new zzagh());
                break;
            case 21:
                list.add(new zzafu());
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0204  */
    @Override // com.google.android.gms.internal.ads.zzaea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized com.google.android.gms.internal.ads.zzadv[] zza(android.net.Uri r25, java.util.Map r26) {
        /*
            Method dump skipped, instruction units count: 1180
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadq.zza(android.net.Uri, java.util.Map):com.google.android.gms.internal.ads.zzadv[]");
    }
}
