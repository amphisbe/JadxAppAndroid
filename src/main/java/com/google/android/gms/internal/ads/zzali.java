package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes2.dex */
final class zzali {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;

    private zzali(int i7, int i9, int i10, int i11, int i12, int i13) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = i10;
        this.zzd = i11;
        this.zze = i12;
        this.zzf = i13;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static zzali zza(String str) {
        byte b8;
        zzdd.zzd(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i7 = 0;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i7 >= length) {
                if (i10 == -1 || i11 == -1 || i13 == -1) {
                    return null;
                }
                return new zzali(i9, i10, i11, i12, i13, length);
            }
            String strZza = zzfuv.zza(strArrSplit[i7].trim());
            switch (strZza.hashCode()) {
                case 100571:
                    b8 = !strZza.equals("end") ? (byte) -1 : (byte) 2;
                    break;
                case 3556653:
                    b8 = !strZza.equals(MimeTypes.BASE_TYPE_TEXT) ? (byte) -1 : (byte) 4;
                    break;
                case 102749521:
                    b8 = !strZza.equals("layer") ? (byte) -1 : (byte) 0;
                    break;
                case 109757538:
                    b8 = !strZza.equals("start") ? (byte) -1 : (byte) 1;
                    break;
                case 109780401:
                    b8 = !strZza.equals(TtmlNode.TAG_STYLE) ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b8 = -1;
                    break;
            }
            if (b8 == 0) {
                i9 = i7;
            } else if (b8 == 1) {
                i10 = i7;
            } else if (b8 == 2) {
                i11 = i7;
            } else if (b8 == 3) {
                i12 = i7;
            } else if (b8 == 4) {
                i13 = i7;
            }
            i7++;
        }
    }
}
