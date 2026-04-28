package T;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface g {
    boolean isAvailableOnDevice();

    void onGetCredential(Context context, l lVar, CancellationSignal cancellationSignal, Executor executor, f fVar);
}
