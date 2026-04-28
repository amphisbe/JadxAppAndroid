package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzhch extends zzhcg {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0080, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    @Override // com.google.android.gms.internal.ads.zzhcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(int r12, byte[] r13, int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhch.zza(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.ads.zzhcg
    public final String zzb(byte[] bArr, int i7, int i9) throws zzgzw {
        int i10;
        int length = bArr.length;
        if ((((length - i7) - i9) | i7 | i9) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i7), Integer.valueOf(i9)));
        }
        int i11 = i7 + i9;
        char[] cArr = new char[i9];
        int i12 = 0;
        while (i7 < i11) {
            byte b8 = bArr[i7];
            if (!zzhcf.zzd(b8)) {
                break;
            }
            i7++;
            cArr[i12] = (char) b8;
            i12++;
        }
        int i13 = i12;
        while (i7 < i11) {
            int i14 = i7 + 1;
            byte b10 = bArr[i7];
            if (zzhcf.zzd(b10)) {
                cArr[i13] = (char) b10;
                i13++;
                i7 = i14;
                while (i7 < i11) {
                    byte b11 = bArr[i7];
                    if (zzhcf.zzd(b11)) {
                        i7++;
                        cArr[i13] = (char) b11;
                        i13++;
                    }
                }
            } else {
                if (zzhcf.zzf(b10)) {
                    if (i14 >= i11) {
                        throw new zzgzw("Protocol message had invalid UTF-8.");
                    }
                    i10 = i13 + 1;
                    i7 += 2;
                    zzhcf.zzc(b10, bArr[i14], cArr, i13);
                } else if (zzhcf.zze(b10)) {
                    if (i14 >= i11 - 1) {
                        throw new zzgzw("Protocol message had invalid UTF-8.");
                    }
                    i10 = i13 + 1;
                    int i15 = i7 + 2;
                    i7 += 3;
                    zzhcf.zzb(b10, bArr[i14], bArr[i15], cArr, i13);
                } else {
                    if (i14 >= i11 - 2) {
                        throw new zzgzw("Protocol message had invalid UTF-8.");
                    }
                    byte b12 = bArr[i14];
                    int i16 = i7 + 3;
                    byte b13 = bArr[i7 + 2];
                    i7 += 4;
                    zzhcf.zza(b10, b12, b13, bArr[i16], cArr, i13);
                    i13 += 2;
                }
                i13 = i10;
            }
        }
        return new String(cArr, 0, i13);
    }
}
