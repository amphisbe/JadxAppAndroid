package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzarh extends ByteArrayOutputStream {
    private final zzaqu zza;

    public zzarh(zzaqu zzaquVar, int i7) {
        this.zza = zzaquVar;
        ((ByteArrayOutputStream) this).buf = zzaquVar.zzb(Math.max(i7, 256));
    }

    private final void zza(int i7) {
        int i9 = ((ByteArrayOutputStream) this).count;
        if (i9 + i7 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        zzaqu zzaquVar = this.zza;
        int i10 = i9 + i7;
        byte[] bArrZzb = zzaquVar.zzb(i10 + i10);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrZzb, 0, ((ByteArrayOutputStream) this).count);
        zzaquVar.zza(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrZzb;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.zza(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void finalize() {
        this.zza.zza(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i7) {
        zza(1);
        super.write(i7);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i7, int i9) {
        zza(i9);
        super.write(bArr, i7, i9);
    }
}
