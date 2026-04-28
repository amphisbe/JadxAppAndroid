package y0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class H extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38977b;

    public H(String str, Exception exc, boolean z3, int i7) {
        super(str, exc);
        this.f38976a = z3;
        this.f38977b = i7;
    }

    public static H a(String str, Exception exc) {
        return new H(str, exc, true, 1);
    }

    public static H b(String str) {
        return new H(str, null, false, 1);
    }
}
