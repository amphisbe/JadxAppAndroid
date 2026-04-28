package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaup {
    private final j6.c zza;
    private final zzavx zzb;
    private final zzasp zzc;

    public zzaup(final Context context, Executor executor, zzasp zzaspVar, zzavx zzavxVar) {
        this.zzb = zzavxVar;
        this.zzc = zzaspVar;
        this.zza = zzgdn.zzj(new Callable() { // from class: com.google.android.gms.internal.ads.zzaun
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzd(context);
            }
        }, executor);
    }

    private static String zzc(Context context) {
        File file = new File(context.getPackageResourcePath());
        if (!file.exists() || !file.canRead()) {
            return "";
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[16384];
                MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
                for (int i7 = fileInputStream.read(bArr); i7 != -1; i7 = fileInputStream.read(bArr)) {
                    messageDigest.update(bArr, 0, i7);
                }
                zzgbd zzgbdVarZzf = zzgbd.zzi().zzf();
                byte[] bArrDigest = messageDigest.digest();
                String strZzj = zzgbdVarZzf.zzj(bArrDigest, 0, bArrDigest.length);
                fileInputStream.close();
                return strZzj;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | UnsupportedOperationException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String zzd(android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaup.zzd(android.content.Context):java.lang.String");
    }

    public final j6.c zza() {
        return this.zza;
    }
}
