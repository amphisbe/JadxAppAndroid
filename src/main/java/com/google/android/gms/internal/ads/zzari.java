package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zzari extends zzaqd {
    private final Object zza;

    @Nullable
    private final zzaqi zzb;

    public zzari(int i7, String str, zzaqi zzaqiVar, @Nullable zzaqh zzaqhVar) {
        super(i7, str, zzaqhVar);
        this.zza = new Object();
        this.zzb = zzaqiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqd
    public final zzaqj zzh(zzapz zzapzVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzapzVar.zzb;
            Map map = zzapzVar.zzc;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get(CommonGatewayClient.HEADER_CONTENT_TYPE)) != null) {
                String[] strArrSplit = str2.split(";", 0);
                int i7 = 1;
                while (true) {
                    if (i7 >= strArrSplit.length) {
                        break;
                    }
                    String[] strArrSplit2 = strArrSplit[i7].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                    i7++;
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzapzVar.zzb);
        }
        return zzaqj.zzb(str, zzara.zzb(zzapzVar));
    }

    @Override // com.google.android.gms.internal.ads.zzaqd
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public void zzo(String str) {
        zzaqi zzaqiVar;
        synchronized (this.zza) {
            zzaqiVar = this.zzb;
        }
        zzaqiVar.zza(str);
    }
}
