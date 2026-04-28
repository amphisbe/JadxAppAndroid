package T;

import androidx.arch.core.executor.ArchTaskExecutor;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7402a;

    public /* synthetic */ c(int i7) {
        this.f7402a = i7;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f7402a) {
            case 0:
                runnable.run();
                break;
            case 1:
                ArchTaskExecutor.lambda$static$0(runnable);
                break;
            case 2:
                ArchTaskExecutor.lambda$static$1(runnable);
                break;
            default:
                AppLovinSdkUtils.runOnUiThread(runnable);
                break;
        }
    }
}
