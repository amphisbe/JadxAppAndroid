package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfoi {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzf = 1;
    private final Context zzb;
    private final Executor zzc;
    private final Task zzd;
    private final boolean zze;

    public zzfoi(@NonNull Context context, @NonNull Executor executor, @NonNull Task task, boolean z3) {
        this.zzb = context;
        this.zzc = executor;
        this.zzd = task;
        this.zze = z3;
    }

    public static zzfoi zza(@NonNull final Context context, @NonNull Executor executor, boolean z3) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (z3) {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfog
                @Override // java.lang.Runnable
                public final void run() {
                    taskCompletionSource.setResult(zzfqi.zzb(context, "GLAS", null));
                }
            });
        } else {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfoh
                @Override // java.lang.Runnable
                public final void run() {
                    taskCompletionSource.setResult(zzfqi.zzc());
                }
            });
        }
        return new zzfoi(context, executor, taskCompletionSource.getTask(), z3);
    }

    public static void zzg(int i7) {
        zzf = i7;
    }

    private final Task zzh(final int i7, long j, Exception exc, String str, Map map, String str2) {
        if (!this.zze) {
            return this.zzd.continueWith(this.zzc, new Continuation() { // from class: com.google.android.gms.internal.ads.zzfoe
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return Boolean.valueOf(task.isSuccessful());
                }
            });
        }
        Context context = this.zzb;
        final zzarz zzarzVarZza = zzasd.zza();
        zzarzVarZza.zza(context.getPackageName());
        zzarzVarZza.zze(j);
        zzarzVarZza.zzg(zzf);
        if (exc != null) {
            int i9 = zzfwm.zza;
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            zzarzVarZza.zzf(stringWriter.toString());
            zzarzVarZza.zzd(exc.getClass().getName());
        }
        if (str2 != null) {
            zzarzVarZza.zzb(str2);
        }
        if (str != null) {
            zzarzVarZza.zzc(str);
        }
        return this.zzd.continueWith(this.zzc, new Continuation() { // from class: com.google.android.gms.internal.ads.zzfof
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                if (!task.isSuccessful()) {
                    return Boolean.FALSE;
                }
                int i10 = i7;
                zzfqg zzfqgVarZza = ((zzfqi) task.getResult()).zza(((zzasd) zzarzVarZza.zzbr()).zzaV());
                zzfqgVarZza.zza(i10);
                zzfqgVarZza.zzc();
                return Boolean.TRUE;
            }
        });
    }

    public final Task zzb(int i7, String str) {
        return zzh(i7, 0L, null, null, null, str);
    }

    public final Task zzc(int i7, long j, Exception exc) {
        return zzh(i7, j, exc, null, null, null);
    }

    public final Task zzd(int i7, long j) {
        return zzh(i7, j, null, null, null, null);
    }

    public final Task zze(int i7, long j, String str) {
        return zzh(i7, j, null, null, null, str);
    }

    public final Task zzf(int i7, long j, String str, Map map) {
        return zzh(i7, j, null, str, null, null);
    }
}
