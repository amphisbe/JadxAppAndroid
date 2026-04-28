package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class zzamc {
    private static final Pattern zza = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern zzb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final zzen zzc = new zzen();
    private final StringBuilder zzd = new StringBuilder();

    @Nullable
    public static String zza(zzen zzenVar, StringBuilder sb2) {
        zzc(zzenVar);
        if (zzenVar.zza() == 0) {
            return null;
        }
        String strZzd = zzd(zzenVar, sb2);
        if (!"".equals(strZzd)) {
            return strZzd;
        }
        char cZzm = (char) zzenVar.zzm();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(cZzm);
        return sb3.toString();
    }

    public static void zzc(zzen zzenVar) {
        while (true) {
            for (boolean z3 = true; zzenVar.zza() > 0 && z3; z3 = false) {
                char c5 = (char) zzenVar.zzN()[zzenVar.zzc()];
                if (c5 == '\t' || c5 == '\n' || c5 == '\f' || c5 == '\r' || c5 == ' ') {
                    zzenVar.zzM(1);
                } else {
                    int iZzc = zzenVar.zzc();
                    int iZzd = zzenVar.zzd();
                    byte[] bArrZzN = zzenVar.zzN();
                    if (iZzc + 2 <= iZzd) {
                        int i7 = iZzc + 1;
                        if (bArrZzN[iZzc] == 47) {
                            int i9 = iZzc + 2;
                            if (bArrZzN[i7] == 42) {
                                while (true) {
                                    int i10 = i9 + 1;
                                    if (i10 >= iZzd) {
                                        break;
                                    }
                                    if (((char) bArrZzN[i9]) == '*' && ((char) bArrZzN[i10]) == '/') {
                                        iZzd = i9 + 2;
                                        i9 = iZzd;
                                    } else {
                                        i9 = i10;
                                    }
                                }
                                zzenVar.zzM(iZzd - zzenVar.zzc());
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    private static String zzd(zzen zzenVar, StringBuilder sb2) {
        boolean z3;
        char c5;
        sb2.setLength(0);
        int iZzc = zzenVar.zzc();
        int iZzd = zzenVar.zzd();
        loop0: while (true) {
            for (false; iZzc < iZzd && !z3; true) {
                c5 = (char) zzenVar.zzN()[iZzc];
                z3 = (c5 < 'A' || c5 > 'Z') && (c5 < 'a' || c5 > 'z') && !((c5 >= '0' && c5 <= '9') || c5 == '#' || c5 == '-' || c5 == '.' || c5 == '_');
            }
            sb2.append(c5);
            iZzc++;
        }
        zzenVar.zzM(iZzc - zzenVar.zzc());
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0301, code lost:
    
        return r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List zzb(com.google.android.gms.internal.ads.zzen r18) {
        /*
            Method dump skipped, instruction units count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamc.zzb(com.google.android.gms.internal.ads.zzen):java.util.List");
    }
}
