package o4;

import J9.A;
import K9.F;
import K9.w;
import com.applovin.impl.N;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.FeedbackDetailData;
import com.example.shortsky.modules.help.FeedbackDetailsActivity;
import h1.C3578c;
import i4.C3670a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import n7.C4041c;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: o4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4109b extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeedbackDetailsActivity f35434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f35435c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4109b(FeedbackDetailsActivity feedbackDetailsActivity, PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f35434b = feedbackDetailsActivity;
        this.f35435c = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4109b(this.f35434b, this.f35435c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4109b) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35433a;
        FeedbackDetailsActivity feedbackDetailsActivity = this.f35434b;
        if (i7 == 0) {
            I4.d.u(obj);
            C4041c c4041c = FeedbackDetailsActivity.f19322e;
            Map mapB = F.B(new J9.j("id", new Integer(feedbackDetailsActivity.t())));
            w wVar = w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarL = AbstractC4549a.l("/v1.feedback/detail", new Object[0], true, aVarB, mapB);
            Type typeP = N.p(fVarL, "", wVar, FeedbackDetailData.class, "type");
            Type type = wc.d.c(typeP);
            if (type == null) {
                type = typeP;
            }
            Intrinsics.checkNotNullParameter(type, "type");
            uc.a aVar2 = new V3.a(new Type[]{type});
            if (!Intrinsics.areEqual(type, typeP)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            C3578c c3578cZ = M4.l.z(P4.f.J(fVarL, aVar2), 2L);
            W3.b bVar = new W3.b(1, cVar);
            this.f35433a = 1;
            obj = M4.l.J(c3578cZ, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        FeedbackDetailData feedbackDetailData = (FeedbackDetailData) obj;
        PageRefreshLayout pageRefreshLayout = this.f35435c;
        if (feedbackDetailData != null) {
            FeedbackDetailsActivity.s(feedbackDetailsActivity, feedbackDetailData.getState());
            List<FeedbackDetailData.ItemData> dataList = feedbackDetailData.getDataList();
            ArrayList arrayList = new ArrayList(K9.q.k0(dataList, 10));
            Iterator<T> it = dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(((FeedbackDetailData.ItemData) it.next()).toFeedbackDetailsModel());
            }
            PageRefreshLayout.z(pageRefreshLayout, arrayList, new C3670a(22));
        } else {
            PageRefreshLayout.K(pageRefreshLayout, null, 3);
        }
        return A.f4453a;
    }
}
