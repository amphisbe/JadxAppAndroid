package q6;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f36383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Handler f36384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k[] f36385c;

    static {
        k kVar = new k("INSTANCE", 0);
        f36383a = kVar;
        f36385c = new k[]{kVar};
        f36384b = new Handler(Looper.getMainLooper());
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f36385c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f36384b.post(runnable);
    }
}
