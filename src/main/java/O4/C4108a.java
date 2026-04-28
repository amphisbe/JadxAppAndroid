package o4;

import J9.A;
import android.view.View;
import androidx.view.LifecycleOwnerKt;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.modules.help.FeedbackDetailsActivity;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import kotlin.jvm.internal.Intrinsics;
import n6.C4034b;
import n7.C4041c;
import ob.AbstractC4133C;

/* JADX INFO: renamed from: o4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4108a implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeedbackDetailsActivity f35432b;

    public /* synthetic */ C4108a(FeedbackDetailsActivity feedbackDetailsActivity, int i7) {
        this.f35431a = i7;
        this.f35432b = feedbackDetailsActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        N9.d dVar = null;
        A a3 = A.f4453a;
        FeedbackDetailsActivity this$0 = this.f35432b;
        switch (this.f35431a) {
            case 0:
                View it = (View) obj;
                C4041c c4041c = FeedbackDetailsActivity.f19322e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                C4034b c4034b = SubmitFeedbackActivity.f19331f;
                int iT = this$0.t();
                c4034b.getClass();
                C4034b.b(this$0, iT);
                this$0.finish();
                break;
            case 1:
                View it2 = (View) obj;
                C4041c c4041c2 = FeedbackDetailsActivity.f19322e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                this$0.getClass();
                com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, 4));
                break;
            default:
                PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                C4041c c4041c3 = FeedbackDetailsActivity.f19322e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new C4109b(this$0, onRefresh, null), 3);
                break;
        }
        return a3;
    }
}
