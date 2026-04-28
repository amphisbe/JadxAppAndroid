package w6;

import Gb.k;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f38554d = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f38555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f38556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f38557c;

    public e(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        Intrinsics.checkNotNullParameter(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.checkNotNullParameter(blockingExecutorService, "blockingExecutorService");
        this.f38555a = new b(backgroundExecutorService);
        this.f38556b = new b(backgroundExecutorService);
        Tasks.forResult(null);
        this.f38557c = new b(blockingExecutorService);
    }

    public static final void a() {
        d.a(new k(5), c.f38550f);
    }
}
