package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaly implements zzakt {
    private final zzen zza = new zzen();
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final float zzf;
    private final int zzg;

    public zzaly(List list) {
        int size = list.size();
        String str = C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.zzc = 0;
            this.zzd = -1;
            this.zze = C.SANS_SERIF_NAME;
            this.zzb = false;
            this.zzf = 0.85f;
            this.zzg = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.zzc = bArr[24];
        this.zzd = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.zze = true == "Serif".equals(zzex.zzC(bArr, 43, bArr.length + (-43))) ? C.SERIF_NAME : str;
        int i7 = bArr[25] * 20;
        this.zzg = i7;
        boolean z3 = (bArr[0] & 32) != 0;
        this.zzb = z3;
        if (z3) {
            this.zzf = Math.max(0.0f, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i7, 0.95f));
        } else {
            this.zzf = 0.85f;
        }
    }

    private static void zzb(SpannableStringBuilder spannableStringBuilder, int i7, int i9, int i10, int i11, int i12) {
        if (i7 != i9) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i7 >>> 8) | ((i7 & 255) << 24)), i10, i11, i12 | 33);
        }
    }

    private static void zzc(SpannableStringBuilder spannableStringBuilder, int i7, int i9, int i10, int i11, int i12) {
        if (i7 != i9) {
            int i13 = i12 | 33;
            int i14 = i7 & 1;
            int i15 = i7 & 2;
            boolean z3 = true;
            if (i14 != 0) {
                if (i15 != 0) {
                    com.mbridge.msdk.video.bt.component.e.n(3, i10, i11, i13, spannableStringBuilder);
                } else {
                    com.mbridge.msdk.video.bt.component.e.n(1, i10, i11, i13, spannableStringBuilder);
                    z3 = false;
                }
            } else if (i15 != 0) {
                com.mbridge.msdk.video.bt.component.e.n(2, i10, i11, i13, spannableStringBuilder);
            } else {
                z3 = false;
            }
            if ((i7 & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, i13);
            } else {
                if (i14 != 0 || z3) {
                    return;
                }
                com.mbridge.msdk.video.bt.component.e.n(0, i10, i11, i13, spannableStringBuilder);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzakt
    public final void zza(byte[] bArr, int i7, int i9, zzaks zzaksVar, zzdn zzdnVar) {
        String strZzB;
        int i10;
        int i11;
        int i12;
        int length;
        zzen zzenVar = this.zza;
        zzenVar.zzJ(bArr, i7 + i9);
        zzenVar.zzL(i7);
        int i13 = 1;
        int i14 = 0;
        int i15 = 2;
        zzdd.zzd(zzenVar.zza() >= 2);
        int iZzq = zzenVar.zzq();
        if (iZzq == 0) {
            strZzB = "";
        } else {
            int iZzc = zzenVar.zzc();
            Charset charsetZzC = zzenVar.zzC();
            int iZzc2 = zzenVar.zzc() - iZzc;
            if (charsetZzC == null) {
                charsetZzC = StandardCharsets.UTF_8;
            }
            strZzB = zzenVar.zzB(iZzq - iZzc2, charsetZzC);
        }
        if (strZzB.isEmpty()) {
            zzdnVar.zza(new zzakl(zzfyq.zzn(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strZzB);
        int i16 = this.zzc;
        zzc(spannableStringBuilder, i16, 0, 0, spannableStringBuilder.length(), 16711680);
        int i17 = this.zzd;
        zzb(spannableStringBuilder, i17, -1, 0, spannableStringBuilder.length(), 16711680);
        String str = this.zze;
        int length2 = spannableStringBuilder.length();
        if (str != C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length2, 16711713);
        }
        float fMax = this.zzf;
        while (zzenVar.zza() >= 8) {
            int iZzc3 = zzenVar.zzc();
            int iZzg = zzenVar.zzg();
            int iZzg2 = zzenVar.zzg();
            if (iZzg2 == 1937013100) {
                zzdd.zzd(zzenVar.zza() >= i15 ? i13 : i14);
                int iZzq2 = zzenVar.zzq();
                int i18 = i14;
                while (i18 < iZzq2) {
                    zzdd.zzd(zzenVar.zza() >= 12 ? i13 : i14);
                    int iZzq3 = zzenVar.zzq();
                    int iZzq4 = zzenVar.zzq();
                    zzenVar.zzM(i15);
                    int iZzm = zzenVar.zzm();
                    zzenVar.zzM(i13);
                    int iZzg3 = zzenVar.zzg();
                    if (iZzq4 > spannableStringBuilder.length()) {
                        i12 = iZzq2;
                        zzea.zzf("Tx3gParser", AbstractC4549a.f("Truncating styl end (", iZzq4, ") to cueText.length() (", spannableStringBuilder.length(), ")."));
                        length = spannableStringBuilder.length();
                    } else {
                        i12 = iZzq2;
                        length = iZzq4;
                    }
                    if (iZzq3 >= length) {
                        zzea.zzf("Tx3gParser", AbstractC4549a.f("Ignoring styl with start (", iZzq3, ") >= end (", length, ")."));
                    } else {
                        int i19 = length;
                        zzc(spannableStringBuilder, iZzm, i16, iZzq3, i19, 0);
                        zzb(spannableStringBuilder, iZzg3, i17, iZzq3, i19, 0);
                    }
                    i18++;
                    iZzq2 = i12;
                    i13 = 1;
                    i14 = 0;
                    i15 = 2;
                }
                i10 = i13;
                i11 = i15;
            } else {
                i10 = i13;
                if (iZzg2 == 1952608120 && this.zzb) {
                    i11 = 2;
                    zzdd.zzd(zzenVar.zza() >= 2 ? i10 : 0);
                    float fZzq = zzenVar.zzq();
                    int i20 = this.zzg;
                    String str2 = zzex.zza;
                    fMax = Math.max(0.0f, Math.min(fZzq / i20, 0.95f));
                } else {
                    i11 = 2;
                }
            }
            zzenVar.zzL(iZzc3 + iZzg);
            i13 = i10;
            i15 = i11;
            i14 = 0;
        }
        zzcs zzcsVar = new zzcs();
        zzcsVar.zzl(spannableStringBuilder);
        zzcsVar.zze(fMax, 0);
        zzcsVar.zzf(0);
        zzdnVar.zza(new zzakl(zzfyq.zzo(zzcsVar.zzq()), -9223372036854775807L, -9223372036854775807L));
    }
}
