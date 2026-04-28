package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.util.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfpu {
    private final zzays zza;
    private final File zzb;
    private final File zzc;
    private final File zzd;
    private byte[] zze;

    public zzfpu(@NonNull zzays zzaysVar, @NonNull File file, @NonNull File file2, @NonNull File file3) {
        this.zza = zzaysVar;
        this.zzb = file;
        this.zzc = file3;
        this.zzd = file2;
    }

    public final zzays zza() {
        return this.zza;
    }

    public final File zzb() {
        return this.zzc;
    }

    public final File zzc() {
        return this.zzb;
    }

    public final boolean zzd(long j) {
        return this.zza.zzb() - (System.currentTimeMillis() / 1000) < 3600;
    }

    public final byte[] zze() throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrZzA;
        ArrayList arrayList;
        int iMin;
        FileInputStream fileInputStream2 = null;
        if (this.zze == null) {
            try {
                fileInputStream = new FileInputStream(this.zzd);
            } catch (IOException unused) {
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                zzgxz zzgxzVar = zzgxz.zzb;
                arrayList = new ArrayList();
                iMin = 256;
            } catch (IOException unused2) {
                IOUtils.closeQuietly(fileInputStream);
                bArrZzA = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                IOUtils.closeQuietly(fileInputStream2);
                throw th;
            }
            while (true) {
                byte[] bArr = new byte[iMin];
                int i7 = 0;
                while (i7 < iMin) {
                    int i9 = fileInputStream.read(bArr, i7, iMin - i7);
                    if (i9 == -1) {
                        break;
                    }
                    i7 += i9;
                }
                zzgxz zzgxzVarZzv = i7 == 0 ? null : zzgxz.zzv(bArr, 0, i7);
                if (zzgxzVarZzv == null) {
                    break;
                }
                arrayList.add(zzgxzVarZzv);
                iMin = Math.min(iMin + iMin, 8192);
                this.zze = bArrZzA;
            }
            bArrZzA = zzgxz.zzu(arrayList).zzA();
            IOUtils.closeQuietly(fileInputStream);
            this.zze = bArrZzA;
        }
        byte[] bArr2 = this.zze;
        if (bArr2 == null) {
            return null;
        }
        return Arrays.copyOf(bArr2, bArr2.length);
    }
}
