package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.zzbcj;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzebe extends zzebf {
    private static final SparseArray zzb;
    private final Context zzc;
    private final zzcvb zzd;
    private final TelephonyManager zze;
    private final zzeaw zzf;
    private zzbcj.zzq zzg;

    static {
        SparseArray sparseArray = new SparseArray();
        zzb = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zzbcj.zzaf.zzd.CONNECTED);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        zzbcj.zzaf.zzd zzdVar = zzbcj.zzaf.zzd.CONNECTING;
        sparseArray.put(iOrdinal, zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zzbcj.zzaf.zzd.DISCONNECTING);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        zzbcj.zzaf.zzd zzdVar2 = zzbcj.zzaf.zzd.DISCONNECTED;
        sparseArray.put(iOrdinal2, zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zzbcj.zzaf.zzd.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), zzdVar);
    }

    public zzebe(Context context, zzcvb zzcvbVar, zzeaw zzeawVar, zzeas zzeasVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        super(zzeasVar, zzgVar);
        this.zzc = context;
        this.zzd = zzcvbVar;
        this.zzf = zzeawVar;
        this.zze = (TelephonyManager) context.getSystemService("phone");
    }

    public static /* bridge */ /* synthetic */ zzbcj.zzab zza(zzebe zzebeVar, Bundle bundle) {
        zzbcj.zzab.zzb zzbVar;
        zzbcj.zzab.zza zzaVarZza = zzbcj.zzab.zza();
        int i7 = bundle.getInt("cnt", -2);
        int i9 = bundle.getInt("gnt", 0);
        if (i7 == -1) {
            zzebeVar.zzg = zzbcj.zzq.ENUM_TRUE;
        } else {
            zzebeVar.zzg = zzbcj.zzq.ENUM_FALSE;
            if (i7 == 0) {
                zzaVarZza.zzd(zzbcj.zzab.zzc.CELL);
            } else if (i7 != 1) {
                zzaVarZza.zzd(zzbcj.zzab.zzc.NETWORKTYPE_UNSPECIFIED);
            } else {
                zzaVarZza.zzd(zzbcj.zzab.zzc.WIFI);
            }
            switch (i9) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    zzbVar = zzbcj.zzab.zzb.TWO_G;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    zzbVar = zzbcj.zzab.zzb.THREE_G;
                    break;
                case 13:
                    zzbVar = zzbcj.zzab.zzb.LTE;
                    break;
                default:
                    zzbVar = zzbcj.zzab.zzb.CELLULAR_NETWORK_TYPE_UNSPECIFIED;
                    break;
            }
            zzaVarZza.zzc(zzbVar);
        }
        return zzaVarZza.zzbr();
    }

    public static /* bridge */ /* synthetic */ zzbcj.zzaf.zzd zzb(zzebe zzebeVar, Bundle bundle) {
        return (zzbcj.zzaf.zzd) zzb.get(zzfdk.zza(zzfdk.zza(bundle, "device"), "network").getInt("active_network_state", -1), zzbcj.zzaf.zzd.UNSPECIFIED);
    }

    public static /* bridge */ /* synthetic */ byte[] zze(zzebe zzebeVar, boolean z3, ArrayList arrayList, zzbcj.zzab zzabVar, zzbcj.zzaf.zzd zzdVar) {
        zzbcj.zzaf.zza.C0172zza c0172zzaZzn = zzbcj.zzaf.zza.zzn();
        c0172zzaZzn.zzn(arrayList);
        Context context = zzebeVar.zzc;
        c0172zzaZzn.zzD(zzg(Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0));
        c0172zzaZzn.zzE(com.google.android.gms.ads.internal.zzv.zzs().zzg(context, zzebeVar.zze));
        zzeaw zzeawVar = zzebeVar.zzf;
        c0172zzaZzn.zzM(zzeawVar.zze());
        c0172zzaZzn.zzL(zzeawVar.zzb());
        c0172zzaZzn.zzG(zzeawVar.zza());
        c0172zzaZzn.zzH(zzdVar);
        c0172zzaZzn.zzJ(zzabVar);
        c0172zzaZzn.zzK(zzebeVar.zzg);
        c0172zzaZzn.zzN(zzg(z3));
        c0172zzaZzn.zzP(zzeawVar.zzd());
        c0172zzaZzn.zzO(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        c0172zzaZzn.zzQ(zzg(Settings.Global.getInt(context.getContentResolver(), "wifi_on", 0) != 0));
        return c0172zzaZzn.zzbr().zzaV();
    }

    private static final zzbcj.zzq zzg(boolean z3) {
        return z3 ? zzbcj.zzq.ENUM_TRUE : zzbcj.zzq.ENUM_FALSE;
    }

    public final void zzd(boolean z3) {
        zzgdn.zzr(this.zzd.zzb(new Bundle()), new zzebd(this, z3), zzcaf.zzg);
    }
}
