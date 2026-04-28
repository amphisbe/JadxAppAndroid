package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.util.Base64;
import com.google.android.gms.internal.ads.zzbcj;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcc {
    private final zzbci zza;
    private final zzbcj.zzt.zza zzb;
    private final boolean zzc;

    private zzbcc() {
        this.zzb = zzbcj.zzt.zzj();
        this.zzc = false;
        this.zza = new zzbci();
    }

    public static zzbcc zza() {
        return new zzbcc();
    }

    private final synchronized String zzd(int i7) {
        StringBuilder sb2;
        zzbcj.zzt.zza zzaVar = this.zzb;
        String strZzah = zzaVar.zzah();
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
        String strEncodeToString = Base64.encodeToString(zzaVar.zzbr().zzaV(), 3);
        sb2 = new StringBuilder("id=");
        sb2.append(strZzah);
        sb2.append(",timestamp=");
        sb2.append(jElapsedRealtime);
        sb2.append(",event=");
        sb2.append(i7 - 1);
        sb2.append(",data=");
        sb2.append(strEncodeToString);
        sb2.append("\n");
        return sb2.toString();
    }

    private final synchronized void zze(int i7) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(zzfqt.zza(zzfqs.zza(), externalStorageDirectory, "clearcut_events.txt")), true);
            try {
                try {
                    fileOutputStream.write(zzd(i7).getBytes());
                } finally {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                        com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");
                    }
                }
            } catch (IOException unused2) {
                com.google.android.gms.ads.internal.util.zze.zza("Could not write Clearcut to file.");
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                    com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused4) {
            com.google.android.gms.ads.internal.util.zze.zza("Could not find file for Clearcut");
        }
    }

    private final synchronized void zzf(int i7) {
        zzbcj.zzt.zza zzaVar = this.zzb;
        zzaVar.zzq();
        zzaVar.zzj(com.google.android.gms.ads.internal.util.zzs.zzd());
        zzbcg zzbcgVar = new zzbcg(this.zza, zzaVar.zzbr().zzaV(), null);
        int i9 = i7 - 1;
        zzbcgVar.zza(i9);
        zzbcgVar.zzc();
        com.google.android.gms.ads.internal.util.zze.zza("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i9, 10))));
    }

    public final synchronized void zzb(zzbcb zzbcbVar) {
        if (this.zzc) {
            try {
                zzbcbVar.zza(this.zzb);
            } catch (NullPointerException e2) {
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "AdMobClearcutLogger.modify");
            }
        }
    }

    public final synchronized void zzc(int i7) {
        if (this.zzc) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfu)).booleanValue()) {
                zze(i7);
            } else {
                zzf(i7);
            }
        }
    }

    public zzbcc(zzbci zzbciVar) {
        this.zzb = zzbcj.zzt.zzj();
        this.zza = zzbciVar;
        this.zzc = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzft)).booleanValue();
    }
}
