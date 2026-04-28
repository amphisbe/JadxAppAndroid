package E3;

import com.applovin.impl.N;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements PAGSdk.PAGInitCallback {
    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public final void fail(int i7, String str) {
        y2.g.a(N.j(i7, "PAGSdk init fail ", " - ", str));
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public final void success() {
        y2.g.a("PAGSdk init success");
    }
}
