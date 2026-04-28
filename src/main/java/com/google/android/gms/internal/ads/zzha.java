package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class zzha extends zzgk {
    public final int zzb;

    public zzha(zzgo zzgoVar, int i7, int i9) {
        super(zzb(2008, 1));
        this.zzb = 1;
    }

    public static zzha zza(IOException iOException, zzgo zzgoVar, int i7) {
        String message = iOException.getMessage();
        int i9 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !zzfuv.zza(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i9 == 2007 ? new zzgz(iOException, zzgoVar) : new zzha(iOException, zzgoVar, i9, i7);
    }

    private static int zzb(int i7, int i9) {
        return i7 == 2000 ? i9 != 1 ? 2000 : 2001 : i7;
    }

    public zzha(IOException iOException, zzgo zzgoVar, int i7, int i9) {
        super(iOException, zzb(i7, i9));
        this.zzb = i9;
    }

    public zzha(String str, zzgo zzgoVar, int i7, int i9) {
        super(str, zzb(i7, i9));
        this.zzb = i9;
    }

    public zzha(String str, @Nullable IOException iOException, zzgo zzgoVar, int i7, int i9) {
        super(str, iOException, zzb(i7, i9));
        this.zzb = i9;
    }
}
