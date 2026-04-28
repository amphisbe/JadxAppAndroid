package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ss.ttvideoengine.DataLoaderHelper;
import java.util.Arrays;
import java.util.HashSet;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfpi {
    public static boolean zza(int i7) {
        int i9 = i7 - 1;
        return i9 == 2 || i9 == 4 || i9 == 5 || i9 == 6 || i9 == 7;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int zzb(android.content.Context r14, com.google.android.gms.internal.ads.zzfoi r15) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfpi.zzb(android.content.Context, com.google.android.gms.internal.ads.zzfoi):int");
    }

    private static final String zzc(Context context, zzfoi zzfoiVar) {
        HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
        String strZza = zzfwf.OS_ARCH.zza();
        if (!TextUtils.isEmpty(strZza) && hashSet.contains(strZza)) {
            return strZza;
        }
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null && strArr.length > 0) {
                return strArr[0];
            }
        } catch (IllegalAccessException e2) {
            zzfoiVar.zzc(DataLoaderHelper.DATALOADER_KEY_INT_NET_LOG_MAX_SIZE, 0L, e2);
        } catch (NoSuchFieldException e10) {
            zzfoiVar.zzc(DataLoaderHelper.DATALOADER_KEY_INT_NET_LOG_MAX_SIZE, 0L, e10);
        }
        String str = Build.CPU_ABI;
        return str != null ? str : Build.CPU_ABI2;
    }

    private static final void zzd(byte[] bArr, String str, Context context, zzfoi zzfoiVar) {
        StringBuilder sb2 = new StringBuilder("os.arch:");
        sb2.append(zzfwf.OS_ARCH.zza());
        sb2.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb2.append("supported_abis:");
                sb2.append(Arrays.toString(strArr));
                sb2.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb2.append("CPU_ABI:");
        sb2.append(Build.CPU_ABI);
        sb2.append(";CPU_ABI2:");
        sb2.append(Build.CPU_ABI2);
        sb2.append(";");
        if (bArr != null) {
            sb2.append("ELF:");
            sb2.append(Arrays.toString(bArr));
            sb2.append(";");
        }
        if (str != null) {
            AbstractC3879d.v(sb2, "dbg:", str, ";");
        }
        zzfoiVar.zzb(4007, sb2.toString());
    }
}
