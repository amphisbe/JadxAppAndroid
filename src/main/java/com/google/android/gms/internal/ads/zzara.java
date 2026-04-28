package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.mbridge.msdk.foundation.download.Command;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class zzara {
    public static long zza(String str) {
        try {
            return zzd("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException e2) {
            if ("0".equals(str) || PerfUtils.NATIVE_SECURITY_SESSION_ID.equals(str)) {
                zzaqp.zzd("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            zzaqp.zzc(e2, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    @Nullable
    public static zzapm zzb(zzapz zzapzVar) {
        boolean z3;
        long j;
        long j9;
        long j10;
        long j11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = zzapzVar.zzc;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        long jZza = str != null ? zza(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i7 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z3 = false;
            j = 0;
            j9 = 0;
            while (i7 < strArrSplit.length) {
                String strTrim = strArrSplit[i7].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j9 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z3 = true;
                }
                i7++;
            }
            i7 = 1;
        } else {
            z3 = false;
            j = 0;
            j9 = 0;
        }
        String str3 = (String) map.get("Expires");
        long jZza2 = str3 != null ? zza(str3) : 0L;
        String str4 = (String) map.get("Last-Modified");
        long jZza3 = str4 != null ? zza(str4) : 0L;
        String str5 = (String) map.get(Command.HTTP_HEADER_ETAG);
        if (i7 != 0) {
            j11 = jCurrentTimeMillis + (j9 * 1000);
            j10 = z3 ? j11 : (j * 1000) + j11;
        } else {
            j10 = 0;
            if (jZza <= 0 || jZza2 < jZza) {
                j11 = 0;
            } else {
                j11 = jCurrentTimeMillis + (jZza2 - jZza);
                j10 = j11;
            }
        }
        zzapm zzapmVar = new zzapm();
        zzapmVar.zza = zzapzVar.zzb;
        zzapmVar.zzb = str5;
        zzapmVar.zzf = j11;
        zzapmVar.zze = j10;
        zzapmVar.zzc = jZza;
        zzapmVar.zzd = jZza3;
        zzapmVar.zzg = map;
        zzapmVar.zzh = zzapzVar.zzd;
        return zzapmVar;
    }

    public static String zzc(long j) {
        return zzd("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j));
    }

    private static SimpleDateFormat zzd(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }
}
