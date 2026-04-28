package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdli {
    private final com.google.android.gms.ads.internal.util.zzbo zza;
    private final Clock zzb;
    private final Executor zzc;

    public zzdli(com.google.android.gms.ads.internal.util.zzbo zzboVar, Clock clock, Executor executor) {
        this.zza = zzboVar;
        this.zzb = clock;
        this.zzc = executor;
    }

    public static /* synthetic */ Bitmap zza(zzdli zzdliVar, double d9, boolean z3, zzapz zzapzVar) {
        byte[] bArr = zzapzVar.zzb;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (d9 * 160.0d);
        if (!z3) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgs)).booleanValue()) {
            options.inJustDecodeBounds = true;
            zzdliVar.zzc(bArr, options);
            options.inJustDecodeBounds = false;
            int i7 = options.outWidth * options.outHeight;
            if (i7 > 0) {
                options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i7 - 1) / ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgt)).intValue())) / 2);
            }
        }
        return zzdliVar.zzc(bArr, options);
    }

    private final Bitmap zzc(byte[] bArr, BitmapFactory.Options options) {
        Clock clock = this.zzb;
        long jElapsedRealtime = clock.elapsedRealtime();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        long jElapsedRealtime2 = clock.elapsedRealtime();
        if (bitmapDecodeByteArray != null) {
            long j = jElapsedRealtime2 - jElapsedRealtime;
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            int allocationByteCount = bitmapDecodeByteArray.getAllocationByteCount();
            boolean z3 = Looper.getMainLooper().getThread() == Thread.currentThread();
            StringBuilder sbS = AbstractC3879d.s("Decoded image w: ", width, " h:", height, " bytes: ");
            sbS.append(allocationByteCount);
            sbS.append(" time: ");
            sbS.append(j);
            sbS.append(" on ui thread: ");
            sbS.append(z3);
            com.google.android.gms.ads.internal.util.zze.zza(sbS.toString());
        }
        return bitmapDecodeByteArray;
    }

    public final j6.c zzb(String str, final double d9, final boolean z3) {
        return zzgdn.zzm(this.zza.zza(str), new zzfve() { // from class: com.google.android.gms.internal.ads.zzdlh
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                return zzdli.zza(this.zza, d9, z3, (zzapz) obj);
            }
        }, this.zzc);
    }
}
