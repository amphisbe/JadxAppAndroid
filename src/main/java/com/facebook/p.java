package com.facebook;

import com.facebook.internal.C3012t;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class p extends RuntimeException {
    public static final long serialVersionUID = 1;

    public p(String str) {
        super(str);
        Random random = new Random();
        if (str == null || !v.f19964o.get() || random.nextInt(100) <= 50) {
            return;
        }
        C3012t c3012t = C3012t.f19738a;
        C3012t.a(new F0.r(str, 20), com.facebook.internal.r.ErrorReport);
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? "" : message;
    }
}
