package p4;

import E4.C0404b;
import E4.C0420s;
import E4.b0;
import E4.l0;
import F0.C0470q;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.view.Lifecycle;
import b4.R0;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.TodaySignNotifyData;
import com.example.shortsky.model.HomeBannerModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.search.SearchActivity;
import com.formal.shortsky.R;
import com.zhpan.bannerview.BannerViewPager;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: p4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4205c implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f35979b;

    public /* synthetic */ C4205c(m mVar, int i7) {
        this.f35978a = i7;
        this.f35979b = mVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W9.l
    public final Object invoke(Object obj) {
        Intent intent;
        int i7 = 0;
        J9.A a3 = J9.A.f4453a;
        m this$0 = this.f35979b;
        switch (this.f35978a) {
            case 0:
                PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                l0 l0Var = l0.f2293a;
                new C0420s(5, this$0, onRefresh).invoke();
                break;
            case 1:
                List list = (List) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                BannerViewPager banner = ((R0) this$0.m()).f10946s;
                Intrinsics.checkNotNullExpressionValue(banner, "banner");
                Intrinsics.checkNotNull(list);
                banner.setVisibility(!list.isEmpty() ? 0 : 8);
                View viewFindViewById = ((R0) this$0.m()).f32523d.findViewById(R.id.banner);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                BannerViewPager bannerViewPager = (BannerViewPager) viewFindViewById;
                this$0.u((HomeBannerModel) K9.t.E0(list));
                bannerViewPager.f30888i = new C4203a(i7);
                Lifecycle lifecycle = this$0.getViewLifecycleOwner().getLifecycle();
                lifecycle.addObserver(bannerViewPager);
                bannerViewPager.f30891n = lifecycle;
                bannerViewPager.f30886g.a().f37500a = 5000;
                bannerViewPager.f30886g.a().f37509l = 1000;
                bannerViewPager.f30886g.a().k = 8;
                bannerViewPager.f30886g.f37495a.f37504e = AbstractC4667b.p(15);
                float f5 = 52;
                int iP = AbstractC4667b.p(f5);
                bannerViewPager.f30886g.a().f37505f = AbstractC4667b.p(f5);
                bannerViewPager.f30886g.a().f37506g = iP;
                bannerViewPager.f30886g.a().f37507h = 8;
                bannerViewPager.f30886g.a().f37508i = 0.75f;
                bannerViewPager.j = new i(bannerViewPager, this$0);
                C0470q c0470q = new C0470q(23, bannerViewPager, this$0);
                s9.c cVar = bannerViewPager.f30888i;
                if (cVar != null) {
                    cVar.k = new C0470q(25, bannerViewPager, c0470q);
                }
                bannerViewPager.c(list);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                t4.h hVar = t4.h.f37449a;
                LinearLayout rightLayout = ((R0) this$0.m()).f10940A;
                Intrinsics.checkNotNullExpressionValue(rightLayout, "rightLayout");
                t4.h.a(rightLayout, (List) obj, "home");
                this$0.v();
                break;
            case 3:
                Drawable drawable = (Drawable) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                ((R0) this$0.m()).f10949v.setImageDrawable(drawable);
                break;
            case 4:
                View it = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Context context = this$0.getContext();
                if (context != null) {
                    J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length);
                    intent = new Intent(context, (Class<?>) SearchActivity.class);
                    if (jVarArr2.length != 0) {
                        com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                    }
                } else {
                    intent = new Intent();
                }
                this$0.startActivity(intent);
                break;
            case 5:
                View it2 = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                Context contextRequireContext = this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                C0404b.m(contextRequireContext);
                break;
            case 6:
                View it3 = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                VideoModel videoModel = (VideoModel) this$0.o().f36003c.getValue();
                if (videoModel != null) {
                    Z5.e eVar = DramaPlayActivity.f19263w;
                    Context contextRequireContext2 = this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    Z5.e.z(eVar, contextRequireContext2, videoModel.getId(), 0, false, 0, 28);
                }
                break;
            case 7:
                View it4 = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                q qVarT = this$0.o();
                qVarT.getClass();
                q.f36002g = false;
                qVarT.f36003c.setValue(null);
                break;
            default:
                TodaySignNotifyData it5 = (TodaySignNotifyData) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it5, "it");
                b0 b0Var = b0.f2232a;
                if (!b0.k()) {
                    this$0.o().f36005e.setValue(it5);
                }
                break;
        }
        return a3;
    }
}
