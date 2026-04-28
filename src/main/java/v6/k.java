package v6;

import android.os.Bundle;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f38236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f38237b;

    public k(l lVar, long j) {
        this.f38237b = lVar;
        this.f38236a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong(CampaignEx.JSON_KEY_TIMESTAMP, this.f38236a);
        this.f38237b.k.c(bundle);
        return null;
    }
}
