package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.ss.ttvideoengine.DataLoaderHelper;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfqe {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzfqf zzc;
    private final zzfoi zzd;
    private final zzfod zze;

    @Nullable
    private zzfpt zzf;
    private final Object zzg = new Object();

    public zzfqe(@NonNull Context context, @NonNull zzfqf zzfqfVar, @NonNull zzfoi zzfoiVar, @NonNull zzfod zzfodVar, boolean z3) {
        this.zzb = context;
        this.zzc = zzfqfVar;
        this.zzd = zzfoiVar;
        this.zze = zzfodVar;
    }

    private final synchronized Class zzd(@NonNull zzfpu zzfpuVar) throws zzfqd {
        try {
            String strZzk = zzfpuVar.zza().zzk();
            HashMap map = zza;
            Class cls = (Class) map.get(strZzk);
            if (cls != null) {
                return cls;
            }
            try {
                if (!this.zze.zza(zzfpuVar.zzc())) {
                    throw new zzfqd(DataLoaderHelper.DATALOADER_KEY_INT_ENABLE_USE_GROUP_ID, "VM did not pass signature verification");
                }
                try {
                    File fileZzb = zzfpuVar.zzb();
                    if (!fileZzb.exists()) {
                        fileZzb.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(zzfpuVar.zzc().getAbsolutePath(), fileZzb.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strZzk, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e2) {
                    e = e2;
                    throw new zzfqd(2008, e);
                } catch (IllegalArgumentException e10) {
                    e = e10;
                    throw new zzfqd(2008, e);
                } catch (SecurityException e11) {
                    e = e11;
                    throw new zzfqd(2008, e);
                }
            } catch (GeneralSecurityException e12) {
                throw new zzfqd(DataLoaderHelper.DATALOADER_KEY_INT_ENABLE_USE_GROUP_ID, e12);
            }
        } finally {
        }
    }

    @Nullable
    public final zzfol zza() {
        zzfpt zzfptVar;
        synchronized (this.zzg) {
            zzfptVar = this.zzf;
        }
        return zzfptVar;
    }

    @Nullable
    public final zzfpu zzb() {
        synchronized (this.zzg) {
            try {
                zzfpt zzfptVar = this.zzf;
                if (zzfptVar == null) {
                    return null;
                }
                return zzfptVar.zzf();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc(@NonNull zzfpu zzfpuVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzfpt zzfptVar = new zzfpt(zzd(zzfpuVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzfpuVar.zze(), null, new Bundle(), 2), zzfpuVar, this.zzc, this.zzd, false);
                if (!zzfptVar.zzh()) {
                    throw new zzfqd(4000, "init failed");
                }
                int iZze = zzfptVar.zze();
                if (iZze != 0) {
                    throw new zzfqd(4001, "ci: " + iZze);
                }
                synchronized (this.zzg) {
                    zzfpt zzfptVar2 = this.zzf;
                    if (zzfptVar2 != null) {
                        try {
                            zzfptVar2.zzg();
                        } catch (zzfqd e2) {
                            this.zzd.zzc(e2.zza(), -1L, e2);
                        }
                        this.zzf = zzfptVar;
                    } else {
                        this.zzf = zzfptVar;
                    }
                }
                this.zzd.zzd(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e10) {
                throw new zzfqd(2004, e10);
            }
        } catch (zzfqd e11) {
            this.zzd.zzc(e11.zza(), System.currentTimeMillis() - jCurrentTimeMillis, e11);
            return false;
        } catch (Exception e12) {
            this.zzd.zzc(4010, System.currentTimeMillis() - jCurrentTimeMillis, e12);
            return false;
        }
    }
}
