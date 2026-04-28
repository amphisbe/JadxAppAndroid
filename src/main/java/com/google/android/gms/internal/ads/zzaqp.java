package com.google.android.gms.internal.ads;

import android.util.Log;
import java.util.Locale;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaqp {
    public static final String zza = "Volley";
    public static final boolean zzb = Log.isLoggable("Volley", 2);
    private static final String zzc = zzaqp.class.getName();

    public static void zza(String str, Object... objArr) {
        Log.d(zza, zze(str, objArr));
    }

    public static void zzb(String str, Object... objArr) {
        Log.e(zza, zze(str, objArr));
    }

    public static void zzc(Throwable th, String str, Object... objArr) {
        Log.e(zza, zze(str, objArr), th);
    }

    public static void zzd(String str, Object... objArr) {
        if (zzb) {
            Log.v(zza, zze(str, objArr));
        }
    }

    private static String zze(String str, Object... objArr) {
        String strN;
        String str2 = String.format(Locale.US, str, objArr);
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i7 = 2;
        while (true) {
            if (i7 >= stackTrace.length) {
                strN = "<unknown>";
                break;
            }
            if (!stackTrace[i7].getClassName().equals(zzc)) {
                String className = stackTrace[i7].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                strN = AbstractC3879d.n(strSubstring.substring(strSubstring.lastIndexOf(36) + 1), ".", stackTrace[i7].getMethodName());
                break;
            }
            i7++;
        }
        Locale locale = Locale.US;
        long id = Thread.currentThread().getId();
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(id);
        sb2.append("] ");
        sb2.append(strN);
        return com.mbridge.msdk.video.bt.component.e.i(sb2, ": ", str2);
    }
}
