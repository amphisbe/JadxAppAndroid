package E4;

import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.example.shortsky.model.PageModel;
import com.example.shortsky.model.VideoType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 implements PSSDK.FeedListResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoType f2256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4155k f2257b;

    public g0(VideoType videoType, C4155k c4155k) {
        this.f2256a = videoType;
        this.f2257b = c4155k;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
    public final void onFail(PSSDK.ErrorInfo errorInfo) {
        y2.g.b(this.f2256a + " 获取getData 失败", errorInfo);
        Integer numValueOf = errorInfo != null ? Integer.valueOf(errorInfo.code) : null;
        C4155k c4155k = this.f2257b;
        if ((numValueOf != null && numValueOf.intValue() == 10013) || (numValueOf != null && numValueOf.intValue() == 10012)) {
            c4155k.resumeWith(new PageModel(false, K9.w.f4882a));
        } else {
            c4155k.resumeWith(null);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
    public final void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
        C4155k c4155k = this.f2257b;
        if (feedListLoadResult != null) {
            boolean z3 = feedListLoadResult.hasMore;
            List<ShortPlay> dataList = feedListLoadResult.dataList;
            Intrinsics.checkNotNullExpressionValue(dataList, "dataList");
            c4155k.resumeWith(new PageModel(z3, dataList));
            return;
        }
        y2.g.b(this.f2256a + " 获取getData 为空");
        c4155k.resumeWith(null);
    }
}
