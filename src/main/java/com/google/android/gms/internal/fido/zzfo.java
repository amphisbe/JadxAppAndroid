package com.google.android.gms.internal.fido;

/* JADX INFO: loaded from: classes2.dex */
final class zzfo implements zzfn {
    @Override // com.google.android.gms.internal.fido.zzfn
    public final StackTraceElement zza(Class cls, int i7) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String name = cls.getName();
        int i9 = 3;
        boolean z3 = false;
        while (true) {
            if (i9 >= stackTrace.length) {
                i9 = -1;
                break;
            }
            if (stackTrace[i9].getClassName().equals(name)) {
                z3 = true;
            } else {
                if (z3) {
                    break;
                }
                z3 = false;
            }
            i9++;
        }
        if (i9 != -1) {
            return stackTrace[i9];
        }
        return null;
    }
}
