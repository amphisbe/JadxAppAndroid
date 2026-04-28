package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaej {
    private static final Pattern zzc = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int zza = -1;
    public int zzb = -1;

    private final boolean zzc(String str) {
        Matcher matcher = zzc.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = zzex.zza;
            int i7 = Integer.parseInt(strGroup, 16);
            int i9 = Integer.parseInt(matcher.group(2), 16);
            if (i7 <= 0 && i9 <= 0) {
                return false;
            }
            this.zza = i7;
            this.zzb = i9;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean zza() {
        return (this.zza == -1 || this.zzb == -1) ? false : true;
    }

    public final boolean zzb(zzav zzavVar) {
        for (int i7 = 0; i7 < zzavVar.zza(); i7++) {
            zzau zzauVarZzb = zzavVar.zzb(i7);
            if (zzauVarZzb instanceof zzaha) {
                zzaha zzahaVar = (zzaha) zzauVarZzb;
                if ("iTunSMPB".equals(zzahaVar.zzb) && zzc(zzahaVar.zzc)) {
                    return true;
                }
            } else if (zzauVarZzb instanceof zzahh) {
                zzahh zzahhVar = (zzahh) zzauVarZzb;
                if ("com.apple.iTunes".equals(zzahhVar.zza) && "iTunSMPB".equals(zzahhVar.zzb) && zzc(zzahhVar.zzc)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
