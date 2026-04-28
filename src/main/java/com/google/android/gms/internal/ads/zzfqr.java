package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfqr extends zzfqy {
    private final String zzb;
    private final int zzc;
    private final int zzd;

    public /* synthetic */ zzfqr(String str, boolean z3, int i7, zzfqn zzfqnVar, zzfqo zzfqoVar, int i9, zzfqq zzfqqVar) {
        this.zzb = str;
        this.zzc = i7;
        this.zzd = i9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfqy) {
            zzfqy zzfqyVar = (zzfqy) obj;
            if (this.zzb.equals(zzfqyVar.zzc())) {
                zzfqyVar.zzd();
                int i7 = this.zzc;
                int iZze = zzfqyVar.zze();
                if (i7 == 0) {
                    throw null;
                }
                if (i7 == iZze) {
                    zzfqyVar.zza();
                    zzfqyVar.zzb();
                    int i9 = this.zzd;
                    int iZzf = zzfqyVar.zzf();
                    if (i9 == 0) {
                        throw null;
                    }
                    if (iZzf == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() ^ 1000003;
        int i7 = this.zzc;
        if (i7 == 0) {
            throw null;
        }
        int i9 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i7;
        if (this.zzd != 0) {
            return (i9 * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        int i7 = this.zzc;
        return com.mbridge.msdk.video.bt.component.e.i(Z1.a.q("FileComplianceOptions{fileOwner=", this.zzb, ", hasDifferentDmaOwner=false, fileChecks=", i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? "null" : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS", ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose="), this.zzd == 1 ? "READ_AND_WRITE" : "null", "}");
    }

    @Override // com.google.android.gms.internal.ads.zzfqy
    public final zzfqn zza() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfqy
    public final zzfqo zzb() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfqy
    public final String zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfqy
    public final boolean zzd() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfqy
    public final int zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfqy
    public final int zzf() {
        return this.zzd;
    }
}
