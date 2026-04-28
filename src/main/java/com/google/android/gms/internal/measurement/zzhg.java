package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import g6.C3515a;
import g6.f;
import g6.g;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import r.k;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhg {

    public static class zza {
        private static volatile f zza;

        private zza() {
        }

        public static f zza(Context context) {
            f fVarZza;
            f fVar = zza;
            if (fVar == null) {
                synchronized (zza.class) {
                    try {
                        fVar = zza;
                        if (fVar == null) {
                            new zzhg();
                            if (zzhk.zza(Build.TYPE, Build.TAGS)) {
                                if (zzgs.zza() && !context.isDeviceProtectedStorage()) {
                                    context = context.createDeviceProtectedStorageContext();
                                }
                                fVarZza = zzhg.zza(context);
                            } else {
                                fVarZza = C3515a.f32327a;
                            }
                            zza = fVarZza;
                            fVar = fVarZza;
                        }
                    } finally {
                    }
                }
            }
            return fVar;
        }
    }

    private static zzhh zza(Context context, File file) {
        BufferedReader bufferedReader;
        k kVar;
        HashMap map;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                kVar = new k();
                map = new HashMap();
            } finally {
            }
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                Log.w("HermeticFileOverrides", "Parsed " + String.valueOf(file) + " for Android package " + context.getPackageName());
                zzgy zzgyVar = new zzgy(kVar);
                bufferedReader.close();
                return zzgyVar;
            }
            String[] strArrSplit = line.split(" ", 3);
            if (strArrSplit.length != 3) {
                Log.e("HermeticFileOverrides", "Invalid: " + line);
            } else {
                String strZza = zza(strArrSplit[0]);
                String strDecode = Uri.decode(zza(strArrSplit[1]));
                String strDecode2 = (String) map.get(strArrSplit[2]);
                if (strDecode2 == null) {
                    String strZza2 = zza(strArrSplit[2]);
                    strDecode2 = Uri.decode(strZza2);
                    if (strDecode2.length() < 1024 || strDecode2 == strZza2) {
                        map.put(strZza2, strDecode2);
                    }
                }
                k kVar2 = (k) kVar.getOrDefault(strZza, null);
                if (kVar2 == null) {
                    kVar2 = new k();
                    kVar.put(strZza, kVar2);
                }
                kVar2.put(strDecode, strDecode2);
            }
            throw new RuntimeException(e2);
        }
    }

    private static f zzb(Context context) {
        C3515a c3515a = C3515a.f32327a;
        try {
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            return file.exists() ? new g(file) : c3515a;
        } catch (RuntimeException e2) {
            Log.e("HermeticFileOverrides", "no data dir", e2);
            return c3515a;
        }
    }

    public static f zza(Context context) {
        f gVar;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            f fVarZzb = zzb(context);
            if (fVarZzb.b()) {
                zzhh zzhhVarZza = zza(context, (File) fVarZzb.a());
                zzhhVarZza.getClass();
                gVar = new g(zzhhVarZza);
            } else {
                gVar = C3515a.f32327a;
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return gVar;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    private static final String zza(String str) {
        return new String(str);
    }
}
