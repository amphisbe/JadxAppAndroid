package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzamm implements zzakt {
    private final zzen zza = new zzen();
    private final zzamc zzb = new zzamc();

    @Override // com.google.android.gms.internal.ads.zzakt
    public final void zza(byte[] bArr, int i7, int i9, zzaks zzaksVar, zzdn zzdnVar) {
        zzen zzenVar = this.zza;
        zzenVar.zzJ(bArr, i9 + i7);
        zzenVar.zzL(i7);
        ArrayList arrayList = new ArrayList();
        try {
            int iZzc = zzenVar.zzc();
            Charset charset = StandardCharsets.UTF_8;
            String strZzz = zzenVar.zzz(charset);
            if (strZzz == null || !strZzz.startsWith("WEBVTT")) {
                zzenVar.zzL(iZzc);
                throw zzaz.zza("Expected WEBVTT. Got ".concat(String.valueOf(zzenVar.zzz(charset))), null);
            }
            while (!TextUtils.isEmpty(zzenVar.zzz(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                byte b8 = -1;
                int iZzc2 = 0;
                while (b8 == -1) {
                    iZzc2 = zzenVar.zzc();
                    String strZzz2 = zzenVar.zzz(StandardCharsets.UTF_8);
                    b8 = strZzz2 == null ? (byte) 0 : "STYLE".equals(strZzz2) ? (byte) 2 : strZzz2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                }
                zzenVar.zzL(iZzc2);
                if (b8 == 0) {
                    zzakn.zza(new zzamp(arrayList2), zzaksVar, zzdnVar);
                    return;
                }
                if (b8 == 1) {
                    while (!TextUtils.isEmpty(zzenVar.zzz(StandardCharsets.UTF_8))) {
                    }
                } else if (b8 != 2) {
                    zzame zzameVarZzc = zzaml.zzc(zzenVar, arrayList);
                    if (zzameVarZzc != null) {
                        arrayList2.add(zzameVarZzc);
                    }
                } else {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    zzenVar.zzz(StandardCharsets.UTF_8);
                    arrayList.addAll(this.zzb.zzb(zzenVar));
                }
            }
        } catch (zzaz e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
