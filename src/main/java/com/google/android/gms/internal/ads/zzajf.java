package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: loaded from: classes2.dex */
final class zzajf {
    /* JADX WARN: Removed duplicated region for block: B:128:0x0260 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:9:0x003b, B:11:0x0046, B:14:0x0055, B:17:0x0061, B:20:0x006e, B:23:0x007d, B:26:0x008a, B:29:0x0098, B:31:0x00a2, B:39:0x00bf, B:40:0x00d0, B:41:0x00e3, B:44:0x00ef, B:47:0x00fc, B:50:0x0109, B:53:0x0116, B:56:0x0123, B:59:0x0130, B:62:0x013d, B:64:0x0147, B:66:0x0151, B:68:0x015b, B:72:0x016c, B:74:0x0172, B:76:0x0186, B:77:0x018d, B:79:0x0194, B:84:0x019f, B:90:0x01ac, B:128:0x0260, B:91:0x01c1, B:93:0x01c8, B:95:0x01d2, B:96:0x01e6, B:109:0x0212, B:112:0x021f, B:115:0x022b, B:118:0x0237, B:121:0x0243, B:124:0x024f, B:127:0x0259, B:129:0x0274, B:130:0x027b), top: B:135:0x002d }] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzau zza(com.google.android.gms.internal.ads.zzen r17) {
        /*
            Method dump skipped, instruction units count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajf.zza(com.google.android.gms.internal.ads.zzen):com.google.android.gms.internal.ads.zzau");
    }

    private static int zzb(zzen zzenVar) {
        int iZzg = zzenVar.zzg();
        if (zzenVar.zzg() == 1684108385) {
            zzenVar.zzM(8);
            int i7 = iZzg - 16;
            if (i7 == 1) {
                return zzenVar.zzm();
            }
            if (i7 == 2) {
                return zzenVar.zzq();
            }
            if (i7 == 3) {
                return zzenVar.zzo();
            }
            if (i7 == 4 && (zzenVar.zzf() & 128) == 0) {
                return zzenVar.zzp();
            }
        }
        zzea.zzf("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    @Nullable
    private static zzahf zzc(int i7, String str, zzen zzenVar, boolean z3, boolean z7) {
        int iZzb = zzb(zzenVar);
        if (z7) {
            iZzb = Math.min(1, iZzb);
        }
        if (iZzb >= 0) {
            return z3 ? new zzahk(str, null, zzfyq.zzo(Integer.toString(iZzb))) : new zzaha(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iZzb));
        }
        zzea.zzf("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzff.zze(i7)));
        return null;
    }

    @Nullable
    private static zzahk zzd(int i7, String str, zzen zzenVar) {
        int iZzg = zzenVar.zzg();
        if (zzenVar.zzg() == 1684108385 && iZzg >= 22) {
            zzenVar.zzM(10);
            int iZzq = zzenVar.zzq();
            if (iZzq > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iZzq);
                String string = sb2.toString();
                int iZzq2 = zzenVar.zzq();
                if (iZzq2 > 0) {
                    string = string + "/" + iZzq2;
                }
                return new zzahk(str, null, zzfyq.zzo(string));
            }
        }
        zzea.zzf("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzff.zze(i7)));
        return null;
    }

    @Nullable
    private static zzahk zze(int i7, String str, zzen zzenVar) {
        int iZzg = zzenVar.zzg();
        if (zzenVar.zzg() == 1684108385) {
            zzenVar.zzM(8);
            return new zzahk(str, null, zzfyq.zzo(zzenVar.zzA(iZzg - 16)));
        }
        zzea.zzf("MetadataUtil", "Failed to parse text attribute: ".concat(zzff.zze(i7)));
        return null;
    }
}
