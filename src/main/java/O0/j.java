package O0;

import A0.A;
import A0.z;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f6039d = new g(2, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f6040e = new g(3, -9223372036854775807L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f6041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f6042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f6043c;

    public j(String str) {
        String strConcat = str.length() != 0 ? "ExoPlayer:Loader:".concat(str) : new String("ExoPlayer:Loader:");
        int i7 = A.f7a;
        this.f6041a = Executors.newSingleThreadExecutor(new z(strConcat, 0));
    }

    public final boolean a() {
        return this.f6042b != null;
    }
}
