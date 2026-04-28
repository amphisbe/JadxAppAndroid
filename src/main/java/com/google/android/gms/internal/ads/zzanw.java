package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzanw extends zzadg {
    public zzanw(zzeu zzeuVar, long j, long j9) {
        super(new zzadb(), new zzanu(zzeuVar, null), j, 0L, j + 1, 0L, j9, 188L, 1000);
    }

    public static /* bridge */ /* synthetic */ int zzh(byte[] bArr, int i7) {
        return (bArr[i7 + 3] & 255) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7 + 2] & 255) << 8);
    }
}
