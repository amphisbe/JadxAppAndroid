package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzck {
    private final zzfyq zza;
    private final List zzb = new ArrayList();
    private ByteBuffer[] zzc = new ByteBuffer[0];
    private boolean zzd;

    public zzck(zzfyq zzfyqVar) {
        this.zza = zzfyqVar;
        zzcl zzclVar = zzcl.zza;
        this.zzd = false;
    }

    private final int zzi() {
        return this.zzc.length - 1;
    }

    private final void zzj(ByteBuffer byteBuffer) {
        boolean z3;
        do {
            int i7 = 0;
            z3 = false;
            while (i7 <= zzi()) {
                if (!this.zzc[i7].hasRemaining()) {
                    List list = this.zzb;
                    zzcn zzcnVar = (zzcn) list.get(i7);
                    if (!zzcnVar.zzh()) {
                        ByteBuffer byteBuffer2 = i7 > 0 ? this.zzc[i7 - 1] : byteBuffer.hasRemaining() ? byteBuffer : zzcn.zza;
                        long jRemaining = byteBuffer2.remaining();
                        zzcnVar.zze(byteBuffer2);
                        this.zzc[i7] = zzcnVar.zzb();
                        boolean z7 = true;
                        if (jRemaining - ((long) byteBuffer2.remaining()) <= 0 && !this.zzc[i7].hasRemaining()) {
                            z7 = false;
                        }
                        z3 |= z7;
                    } else if (!this.zzc[i7].hasRemaining() && i7 < zzi()) {
                        ((zzcn) list.get(i7 + 1)).zzd();
                    }
                }
                i7++;
            }
        } while (z3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzck)) {
            return false;
        }
        zzfyq zzfyqVar = this.zza;
        int size = zzfyqVar.size();
        zzfyq zzfyqVar2 = ((zzck) obj).zza;
        if (size != zzfyqVar2.size()) {
            return false;
        }
        for (int i7 = 0; i7 < zzfyqVar.size(); i7++) {
            if (zzfyqVar.get(i7) != zzfyqVar2.get(i7)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final zzcl zza(zzcl zzclVar) throws zzcm {
        if (zzclVar.equals(zzcl.zza)) {
            throw new zzcm("Unhandled input format:", zzclVar);
        }
        int i7 = 0;
        while (true) {
            zzfyq zzfyqVar = this.zza;
            if (i7 >= zzfyqVar.size()) {
                return zzclVar;
            }
            zzcn zzcnVar = (zzcn) zzfyqVar.get(i7);
            zzcl zzclVarZza = zzcnVar.zza(zzclVar);
            if (zzcnVar.zzg()) {
                zzdd.zzf(!zzclVarZza.equals(r0));
                zzclVar = zzclVarZza;
            }
            i7++;
        }
    }

    public final ByteBuffer zzb() {
        if (!zzh()) {
            return zzcn.zza;
        }
        ByteBuffer byteBuffer = this.zzc[zzi()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        zzj(zzcn.zza);
        return this.zzc[zzi()];
    }

    public final void zzc() {
        List list = this.zzb;
        list.clear();
        this.zzd = false;
        int i7 = 0;
        while (true) {
            zzfyq zzfyqVar = this.zza;
            if (i7 >= zzfyqVar.size()) {
                break;
            }
            zzcn zzcnVar = (zzcn) zzfyqVar.get(i7);
            zzcnVar.zzc();
            if (zzcnVar.zzg()) {
                list.add(zzcnVar);
            }
            i7++;
        }
        this.zzc = new ByteBuffer[list.size()];
        for (int i9 = 0; i9 <= zzi(); i9++) {
            this.zzc[i9] = ((zzcn) list.get(i9)).zzb();
        }
    }

    public final void zzd() {
        if (!zzh() || this.zzd) {
            return;
        }
        this.zzd = true;
        ((zzcn) this.zzb.get(0)).zzd();
    }

    public final void zze(ByteBuffer byteBuffer) {
        if (!zzh() || this.zzd) {
            return;
        }
        zzj(byteBuffer);
    }

    public final void zzf() {
        int i7 = 0;
        while (true) {
            zzfyq zzfyqVar = this.zza;
            if (i7 >= zzfyqVar.size()) {
                this.zzc = new ByteBuffer[0];
                zzcl zzclVar = zzcl.zza;
                this.zzd = false;
                return;
            } else {
                zzcn zzcnVar = (zzcn) zzfyqVar.get(i7);
                zzcnVar.zzc();
                zzcnVar.zzf();
                i7++;
            }
        }
    }

    public final boolean zzg() {
        return this.zzd && ((zzcn) this.zzb.get(zzi())).zzh() && !this.zzc[zzi()].hasRemaining();
    }

    public final boolean zzh() {
        return !this.zzb.isEmpty();
    }
}
