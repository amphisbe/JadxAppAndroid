package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafh {
    public static int zza(int i7) {
        int i9 = 0;
        while (i7 > 0) {
            i7 >>>= 1;
            i9++;
        }
        return i9;
    }

    @Nullable
    public static zzav zzb(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            String str = (String) list.get(i7);
            String str2 = zzex.zza;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                zzea.zzf("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(zzagt.zzb(new zzen(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e2) {
                    zzea.zzg("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new zzahq(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzav(arrayList);
    }

    public static zzafe zzc(zzen zzenVar, boolean z3, boolean z7) throws zzaz {
        if (z3) {
            zzd(3, zzenVar, false);
        }
        String strZzB = zzenVar.zzB((int) zzenVar.zzs(), StandardCharsets.UTF_8);
        int length = strZzB.length();
        long jZzs = zzenVar.zzs();
        String[] strArr = new String[(int) jZzs];
        int length2 = length + 15;
        for (int i7 = 0; i7 < jZzs; i7++) {
            String strZzB2 = zzenVar.zzB((int) zzenVar.zzs(), StandardCharsets.UTF_8);
            strArr[i7] = strZzB2;
            length2 = length2 + 4 + strZzB2.length();
        }
        if (z7 && (zzenVar.zzm() & 1) == 0) {
            throw zzaz.zza("framing bit expected to be set", null);
        }
        return new zzafe(strZzB, strArr, length2 + 1);
    }

    public static boolean zzd(int i7, zzen zzenVar, boolean z3) throws zzaz {
        if (zzenVar.zza() < 7) {
            if (z3) {
                return false;
            }
            throw zzaz.zza("too short header: " + zzenVar.zza(), null);
        }
        if (zzenVar.zzm() != i7) {
            if (z3) {
                return false;
            }
            throw zzaz.zza("expected header type ".concat(String.valueOf(Integer.toHexString(i7))), null);
        }
        if (zzenVar.zzm() == 118 && zzenVar.zzm() == 111 && zzenVar.zzm() == 114 && zzenVar.zzm() == 98 && zzenVar.zzm() == 105 && zzenVar.zzm() == 115) {
            return true;
        }
        if (z3) {
            return false;
        }
        throw zzaz.zza("expected characters 'vorbis'", null);
    }
}
