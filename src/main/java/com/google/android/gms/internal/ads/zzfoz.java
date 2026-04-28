package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.ss.ttvideoengine.DataLoaderHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfoz {
    private final Context zza;
    private final Executor zzb;
    private final zzfoi zzc;
    private final zzfoy zzd;
    private Task zze;

    public zzfoz(Context context, Executor executor, zzfoi zzfoiVar, zzfok zzfokVar, zzfox zzfoxVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzfoiVar;
        this.zzd = zzfoxVar;
    }

    public static /* synthetic */ zzatq zza(zzfoz zzfozVar) throws PackageManager.NameNotFoundException {
        Context context = zzfozVar.zza;
        return zzfoq.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
    }

    public static zzfoz zzc(@NonNull Context context, @NonNull Executor executor, @NonNull zzfoi zzfoiVar, @NonNull zzfok zzfokVar) {
        final zzfoz zzfozVar = new zzfoz(context, executor, zzfoiVar, zzfokVar, new zzfox());
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzfov
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzfoz.zza(this.zza);
            }
        };
        Executor executor2 = zzfozVar.zzb;
        zzfozVar.zze = Tasks.call(executor2, callable).addOnFailureListener(executor2, new OnFailureListener() { // from class: com.google.android.gms.internal.ads.zzfow
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                zzfoz.zzd(this.zza, exc);
            }
        });
        return zzfozVar;
    }

    public static /* synthetic */ void zzd(zzfoz zzfozVar, Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        zzfozVar.zzc.zzc(DataLoaderHelper.DATALOADER_KEY_INT_CHECK_CACHE_DIR, -1L, exc);
    }

    public final zzatq zzb() {
        zzfoy zzfoyVar = this.zzd;
        Task task = this.zze;
        return !task.isSuccessful() ? zzfoyVar.zza() : (zzatq) task.getResult();
    }
}
