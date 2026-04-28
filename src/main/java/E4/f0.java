package E4;

import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements PSSDK.CategoryListResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4155k f2252a;

    public f0(C4155k c4155k) {
        this.f2252a = c4155k;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.CategoryListResultListener, com.bytedance.sdk.shortplay.a.f.b
    public final void onFail(PSSDK.ErrorInfo errorInfo) {
        this.f2252a.resumeWith(K9.w.f4882a);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.CategoryListResultListener, com.bytedance.sdk.shortplay.a.f.b
    public final void onSuccess(PSSDK.FeedListLoadResult<ShortPlay.ShortPlayCategory> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f2252a.resumeWith(result.dataList);
    }
}
