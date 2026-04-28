package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"InlinedApi"})
public final class zzuc {
    public static final /* synthetic */ int zza = 0;
    private static final HashMap zzb = new HashMap();

    @Nullable
    public static zzti zza() throws zztw {
        List listZzd = zzd(MimeTypes.AUDIO_RAW, false, false);
        if (listZzd.isEmpty()) {
            return null;
        }
        return (zzti) listZzd.get(0);
    }

    @Nullable
    public static String zzb(zzz zzzVar) {
        Pair pairZza;
        String str = zzzVar.zzo;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if ("video/dolby-vision".equals(str) && (pairZza = zzdk.zza(zzzVar)) != null) {
            int iIntValue = ((Integer) pairZza.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    public static List zzc(zztr zztrVar, zzz zzzVar, boolean z3, boolean z7) throws zztw {
        String strZzb = zzb(zzzVar);
        return strZzb == null ? zzfyq.zzn() : zztrVar.zza(strZzb, z3, z7);
    }

    public static synchronized List zzd(String str, boolean z3, boolean z7) throws zztw {
        try {
            zztv zztvVar = new zztv(str, z3, z7);
            HashMap map = zzb;
            List list = (List) map.get(zztvVar);
            if (list != null) {
                return list;
            }
            ArrayList arrayListZzg = zzg(zztvVar, new zztz(z3, z7, str.equals("video/mv-hevc")));
            if (z3) {
                arrayListZzg.isEmpty();
            }
            if (MimeTypes.AUDIO_RAW.equals(str)) {
                zzh(arrayListZzg, new zzua() { // from class: com.google.android.gms.internal.ads.zztt
                    @Override // com.google.android.gms.internal.ads.zzua
                    public final int zza(Object obj) {
                        int i7 = zzuc.zza;
                        String str2 = ((zzti) obj).zza;
                        return (str2.startsWith("OMX.google") || str2.startsWith("c2.android")) ? 1 : 0;
                    }
                });
            }
            if (Build.VERSION.SDK_INT < 32 && arrayListZzg.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzti) arrayListZzg.get(0)).zza)) {
                arrayListZzg.add((zzti) arrayListZzg.remove(0));
            }
            zzfyq zzfyqVarZzl = zzfyq.zzl(arrayListZzg);
            map.put(zztvVar, zzfyqVarZzl);
            return zzfyqVarZzl;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static List zze(zztr zztrVar, zzz zzzVar, boolean z3, boolean z7) throws zztw {
        List listZza = zztrVar.zza(zzzVar.zzo, z3, z7);
        List listZzc = zzc(zztrVar, zzzVar, z3, z7);
        int i7 = zzfyq.zzd;
        zzfyn zzfynVar = new zzfyn();
        zzfynVar.zzh(listZza);
        zzfynVar.zzh(listZzc);
        return zzfynVar.zzi();
    }

    @CheckResult
    public static List zzf(List list, final zzz zzzVar) {
        ArrayList arrayList = new ArrayList(list);
        zzh(arrayList, new zzua() { // from class: com.google.android.gms.internal.ads.zztu
            @Override // com.google.android.gms.internal.ads.zzua
            public final int zza(Object obj) {
                int i7 = zzuc.zza;
                return ((zzti) obj).zze(zzzVar) ? 1 : 0;
            }
        });
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0189, code lost:
    
        r2 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x018e, code lost:
    
        r3 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0190, code lost:
    
        r2.append(r3);
        r2.append(".secure");
        r5.add(com.google.android.gms.internal.ads.zzti.zzd(r2.toString(), r15, r4, r9, r0, r20, r1, false, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01aa, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ab, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f A[Catch: Exception -> 0x0114, TryCatch #3 {Exception -> 0x0114, blocks: (B:59:0x00df, B:65:0x00f6, B:71:0x0109, B:73:0x010f, B:80:0x0122, B:82:0x012a, B:83:0x012f, B:85:0x013f, B:87:0x0147, B:76:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0118 A[Catch: Exception -> 0x0114, TryCatch #3 {Exception -> 0x0114, blocks: (B:59:0x00df, B:65:0x00f6, B:71:0x0109, B:73:0x010f, B:80:0x0122, B:82:0x012a, B:83:0x012f, B:85:0x013f, B:87:0x0147, B:76:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012a A[Catch: Exception -> 0x0114, TryCatch #3 {Exception -> 0x0114, blocks: (B:59:0x00df, B:65:0x00f6, B:71:0x0109, B:73:0x010f, B:80:0x0122, B:82:0x012a, B:83:0x012f, B:85:0x013f, B:87:0x0147, B:76:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012f A[Catch: Exception -> 0x0114, TryCatch #3 {Exception -> 0x0114, blocks: (B:59:0x00df, B:65:0x00f6, B:71:0x0109, B:73:0x010f, B:80:0x0122, B:82:0x012a, B:83:0x012f, B:85:0x013f, B:87:0x0147, B:76:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.ArrayList zzg(com.google.android.gms.internal.ads.zztv r23, com.google.android.gms.internal.ads.zztx r24) throws com.google.android.gms.internal.ads.zztw {
        /*
            Method dump skipped, instruction units count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzuc.zzg(com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zztx):java.util.ArrayList");
    }

    private static void zzh(List list, final zzua zzuaVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzts
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i7 = zzuc.zza;
                zzua zzuaVar2 = zzuaVar;
                return zzuaVar2.zza(obj2) - zzuaVar2.zza(obj);
            }
        });
    }

    private static boolean zzi(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzay.zzh(str)) {
            return true;
        }
        String strZza = zzfuv.zza(mediaCodecInfo.getName());
        if (strZza.startsWith("arc.")) {
            return false;
        }
        if (strZza.startsWith("omx.google.") || strZza.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strZza.startsWith("omx.sec.") && strZza.contains(".sw.")) || strZza.equals("omx.qcom.video.decoder.hevcswvdec") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
            return true;
        }
        return (strZza.startsWith("omx.") || strZza.startsWith("c2.")) ? false : true;
    }
}
