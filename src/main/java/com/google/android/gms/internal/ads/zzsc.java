package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzsc {
    public final int zza;

    @Nullable
    public final zzvh zzb;
    private final CopyOnWriteArrayList zzc;

    private zzsc(CopyOnWriteArrayList copyOnWriteArrayList, int i7, @Nullable zzvh zzvhVar) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzvhVar;
    }

    @CheckResult
    public final zzsc zza(int i7, @Nullable zzvh zzvhVar) {
        return new zzsc(this.zzc, 0, zzvhVar);
    }

    public final void zzb(Handler handler, zzsd zzsdVar) {
        this.zzc.add(new zzsb(handler, zzsdVar));
    }

    public final void zzc(zzsd zzsdVar) {
        CopyOnWriteArrayList<zzsb> copyOnWriteArrayList = this.zzc;
        for (zzsb zzsbVar : copyOnWriteArrayList) {
            if (zzsbVar.zza == zzsdVar) {
                copyOnWriteArrayList.remove(zzsbVar);
            }
        }
    }

    public zzsc() {
        this(new CopyOnWriteArrayList(), 0, null);
    }
}
