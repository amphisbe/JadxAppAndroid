package com.google.android.gms.internal.ads;

import C0.AbstractC0352d;
import android.content.Context;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaxl extends zzayk {
    private static final zzayl zzh = new zzayl();
    private final zzasp zzi;
    private final Context zzj;
    private final zzaup zzk;

    public zzaxl(zzawx zzawxVar, String str, String str2, zzast zzastVar, int i7, int i9, Context context, zzasg zzasgVar, zzasp zzaspVar, zzaup zzaupVar) {
        super(zzawxVar, "5l2BxulTXy+0Wovy9T0xreNvMgccuxz9Mfzqj2nIzDWreku9cf/hyHYbFP2gke7n", "rfz55QLsxMWzB2XqDjYWCElC2tXCWyMh5Hq3cP2KfWk=", zzastVar, i7, 27);
        this.zzj = context;
        this.zzi = zzaspVar;
        this.zzk = zzaupVar;
    }

    private final zzaum zzc() throws IllegalAccessException, InvocationTargetException {
        int iZza;
        String str;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcW)).booleanValue()) {
            iZza = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdb)).intValue();
        } else {
            iZza = this.zzi.zza();
        }
        zzaum zzaumVar = new zzaum((String) this.zze.invoke(null, this.zzj, Boolean.FALSE, ""));
        zzaup zzaupVar = this.zzk;
        if (zzaupVar == null || zzaupVar.zza() == null) {
            str = ExifInterface.LONGITUDE_EAST;
        } else {
            try {
                str = (String) zzaupVar.zza().get(iZza, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                str = ExifInterface.LONGITUDE_EAST;
            }
        }
        zzaumVar.zza = str;
        return zzaumVar;
    }

    private final String zzd() {
        try {
            zzawx zzawxVar = this.zza;
            if (zzawxVar.zzk() != null) {
                zzawxVar.zzk().get();
            }
            zzatq zzatqVarZzc = zzawxVar.zzc();
            if (zzatqVarZzc == null || !zzatqVarZzc.zzaf()) {
                return null;
            }
            return zzatqVarZzc.zzg();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzayk
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        int i7;
        zzaum zzaumVarZzc;
        zzaum zzaumVar;
        zzayl zzaylVar = zzh;
        Context context = this.zzj;
        AtomicReference atomicReferenceZza = zzaylVar.zza(context.getPackageName());
        synchronized (atomicReferenceZza) {
            try {
                zzaum zzaumVar2 = (zzaum) atomicReferenceZza.get();
                if (zzaumVar2 == null || zzaxa.zzd(zzaumVar2.zza) || zzaumVar2.zza.equals(ExifInterface.LONGITUDE_EAST) || zzaumVar2.zza.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                    if (zzaxa.zzd(null)) {
                        zzaxa.zzd(null);
                        i7 = 3;
                    } else {
                        i7 = 5;
                    }
                    if (this.zzk != null) {
                        zzaumVarZzc = zzc();
                    } else {
                        boolean z3 = false;
                        if (i7 == 3 && !this.zzi.zzd()) {
                            z3 = true;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        Boolean bool = (Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcK);
                        String strZzb = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcJ)).booleanValue() ? zzb() : null;
                        if (bool.booleanValue() && this.zza.zzo() && zzaxa.zzd(strZzb)) {
                            strZzb = zzd();
                        }
                        zzaum zzaumVar3 = new zzaum((String) this.zze.invoke(null, context, boolValueOf, strZzb));
                        if (zzaxa.zzd(zzaumVar3.zza) || zzaumVar3.zza.equals(ExifInterface.LONGITUDE_EAST)) {
                            int i9 = i7 - 1;
                            if (i9 == 3) {
                                String strZzd = zzd();
                                if (!zzaxa.zzd(strZzd)) {
                                    zzaumVar3.zza = strZzd;
                                }
                            } else if (i9 == 4) {
                                throw null;
                            }
                        }
                        zzaumVarZzc = zzaumVar3;
                    }
                    atomicReferenceZza.set(zzaumVarZzc);
                }
                zzaumVar = (zzaum) atomicReferenceZza.get();
            } finally {
            }
        }
        zzast zzastVar = this.zzd;
        synchronized (zzastVar) {
            if (zzaumVar != null) {
                try {
                    zzastVar.zzv(zzaumVar.zza);
                    zzastVar.zzV(zzaumVar.zzb);
                    zzastVar.zzX(zzaumVar.zzc);
                    zzastVar.zzi(zzaumVar.zzd);
                    zzastVar.zzu(zzaumVar.zze);
                } finally {
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzaym] */
    public final String zzb() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            byte[] bArrZzf = zzaxa.zzf((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcL));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrZzf)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(zzaxa.zzf((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcM)))));
            }
            Context context = this.zzj;
            String packageName = context.getPackageName();
            this.zza.zzj();
            if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals(ExifInterface.LATITUDE_SOUTH)) {
                return null;
            }
            final zzgeh zzgehVarZze = zzgeh.zze();
            context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new PackageManager$OnChecksumsReadyListener() { // from class: com.google.android.gms.internal.ads.zzaym
                public final void onChecksumsReady(List list) {
                    zzgeh zzgehVar = zzgehVarZze;
                    if (list == null) {
                        zzgehVar.zzc(null);
                        return;
                    }
                    try {
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ApkChecksum apkChecksumG = AbstractC0352d.g(list.get(i7));
                            if (apkChecksumG.getType() == 8) {
                                zzgehVar.zzc(zzaxa.zzb(apkChecksumG.getValue()));
                                return;
                            }
                        }
                        zzgehVar.zzc(null);
                    } catch (Throwable unused) {
                        zzgehVar.zzc(null);
                    }
                }
            });
            return (String) zzgehVarZze.get();
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }
}
