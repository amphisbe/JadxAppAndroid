package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgcn extends zzgcs {
    private static final zzgdw zza = new zzgdw(zzgcn.class);
    private zzfyl zzb;
    private final boolean zzc;
    private final boolean zzd;

    public zzgcn(zzfyl zzfylVar, boolean z3, boolean z7) {
        super(zzfylVar.size());
        this.zzb = zzfylVar;
        this.zzc = z3;
        this.zzd = z7;
    }

    private final void zzD(int i7, Future future) {
        try {
            zzx(i7, zzgeq.zza(future));
        } catch (ExecutionException e2) {
            zzF(e2.getCause());
        } catch (Throwable th) {
            zzF(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzE(zzfyl zzfylVar) {
        int iZzB = zzB();
        int i7 = 0;
        zzfvp.zzm(iZzB >= 0, "Less than 0 remaining futures");
        if (iZzB == 0) {
            if (zzfylVar != null) {
                zzgaw it = zzfylVar.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        zzD(i7, future);
                    }
                    i7++;
                }
            }
            this.seenExceptionsField = null;
            zzy();
            zzA(2);
        }
    }

    private final void zzF(Throwable th) {
        th.getClass();
        if (this.zzc && !zzd(th) && zzI(zzC(), th)) {
            zzG(th);
        } else if (th instanceof Error) {
            zzG(th);
        }
    }

    private static void zzG(Throwable th) {
        zza.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzH(int i7, j6.c cVar) {
        try {
            if (cVar.isCancelled()) {
                this.zzb = null;
                cancel(false);
            } else {
                zzD(i7, cVar);
            }
            zzE(null);
        } catch (Throwable th) {
            zzE(null);
            throw th;
        }
    }

    private static boolean zzI(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    public void zzA(int i7) {
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final String zza() {
        zzfyl zzfylVar = this.zzb;
        return zzfylVar != null ? "futures=".concat(zzfylVar.toString()) : super.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final void zzb() {
        zzfyl zzfylVar = this.zzb;
        zzA(1);
        if ((zzfylVar != null) && isCancelled()) {
            boolean zZzo = zzo();
            zzgaw it = zzfylVar.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zZzo);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcs
    public final void zzw(Set set) {
        set.getClass();
        if (isCancelled()) {
            return;
        }
        Throwable thZzi = zzi();
        Objects.requireNonNull(thZzi);
        zzI(set, thZzi);
    }

    public abstract void zzx(int i7, Object obj);

    public abstract void zzy();

    public final void zzz() {
        Objects.requireNonNull(this.zzb);
        if (this.zzb.isEmpty()) {
            zzy();
            return;
        }
        if (this.zzc) {
            zzgaw it = this.zzb.iterator();
            final int i7 = 0;
            while (it.hasNext()) {
                final j6.c cVar = (j6.c) it.next();
                int i9 = i7 + 1;
                if (cVar.isDone()) {
                    zzH(i7, cVar);
                } else {
                    cVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgcl
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zzH(i7, cVar);
                        }
                    }, zzgdb.INSTANCE);
                }
                i7 = i9;
            }
            return;
        }
        zzfyl zzfylVar = this.zzb;
        final zzfyl zzfylVar2 = true != this.zzd ? null : zzfylVar;
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzgcm
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzE(zzfylVar2);
            }
        };
        zzgaw it2 = zzfylVar.iterator();
        while (it2.hasNext()) {
            j6.c cVar2 = (j6.c) it2.next();
            if (cVar2.isDone()) {
                zzE(zzfylVar2);
            } else {
                cVar2.addListener(runnable, zzgdb.INSTANCE);
            }
        }
    }
}
