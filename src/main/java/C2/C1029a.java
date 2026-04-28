package c2;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: c2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1029a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1029a f11947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1029a f11948d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CancellationException f11950b;

    static {
        if (i.f11968d) {
            f11948d = null;
            f11947c = null;
        } else {
            f11948d = new C1029a(false, null);
            f11947c = new C1029a(true, null);
        }
    }

    public C1029a(boolean z3, CancellationException cancellationException) {
        this.f11949a = z3;
        this.f11950b = cancellationException;
    }
}
