package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzajg {
    public static String zza(List list) {
        Iterator it = list.iterator();
        String str = null;
        boolean z3 = false;
        while (it.hasNext()) {
            String str2 = ((zzajs) it.next()).zza.zzg.zzo;
            if (zzay.zzj(str2)) {
                return MimeTypes.VIDEO_MP4;
            }
            if (zzay.zzh(str2)) {
                z3 = true;
            } else if (zzay.zzi(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        return z3 ? MimeTypes.AUDIO_MP4 : str != null ? str : MimeTypes.APPLICATION_MP4;
    }
}
