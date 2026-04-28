package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfsj {
    public static j6.c zza(Task task, CancellationTokenSource cancellationTokenSource) {
        final zzfsi zzfsiVar = new zzfsi(task, null);
        task.addOnCompleteListener(zzgef.zzc(), new OnCompleteListener() { // from class: com.google.android.gms.internal.ads.zzfsh
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                zzfsi zzfsiVar2 = zzfsiVar;
                if (task2.isCanceled()) {
                    zzfsiVar2.cancel(false);
                    return;
                }
                if (task2.isSuccessful()) {
                    zzfsiVar2.zzc(task2.getResult());
                    return;
                }
                Exception exception = task2.getException();
                if (exception == null) {
                    throw new IllegalStateException();
                }
                zzfsiVar2.zzd(exception);
            }
        });
        return zzfsiVar;
    }
}
