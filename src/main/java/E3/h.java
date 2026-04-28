package E3;

import android.app.Activity;
import com.applovin.impl.N;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.mbridge.msdk.out.SDKInitStatusListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements KwaiInitCallback, SDKInitStatusListener {
    public static void a(Activity activity, String position) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(position, "position");
        boolean z3 = M3.b.f5630a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(position, "position");
        M3.b.d(0, null, activity, position);
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onFail(int i7, String str) {
        y2.g.a(N.j(i7, "KwaiAdSDK init fail ", " - ", str));
    }

    @Override // com.mbridge.msdk.out.SDKInitStatusListener
    public void onInitFail(String s3) {
        Intrinsics.checkNotNullParameter(s3, "s");
        y2.g.a("onInitFail: MBridgeSDK 初始化失败");
    }

    @Override // com.mbridge.msdk.out.SDKInitStatusListener
    public void onInitSuccess() {
        y2.g.a("onInitSuccess: MBridgeSDK 初始化成功");
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onSuccess() {
        y2.g.a("KwaiAdSDK init success");
    }
}
