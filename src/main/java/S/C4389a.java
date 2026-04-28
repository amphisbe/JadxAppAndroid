package s;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: s.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4389a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4389a f37165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4389a f37166d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CancellationException f37168b;

    static {
        if (AbstractC4395g.f37182d) {
            f37166d = null;
            f37165c = null;
        } else {
            f37166d = new C4389a(false, null);
            f37165c = new C4389a(true, null);
        }
    }

    public C4389a(boolean z3, CancellationException cancellationException) {
        this.f37167a = z3;
        this.f37168b = cancellationException;
    }
}
