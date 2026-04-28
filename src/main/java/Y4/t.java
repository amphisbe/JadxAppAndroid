package y4;

import E4.b0;
import android.view.View;
import androidx.fragment.app.N;
import b4.AbstractC0963x2;
import com.example.shortsky.model.TopTabModel;
import kotlin.jvm.internal.Intrinsics;
import n7.C4041c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f39387b;

    public /* synthetic */ t(u uVar, int i7) {
        this.f39386a = i7;
        this.f39387b = uVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        J9.A a3 = J9.A.f4453a;
        u this$0 = this.f39387b;
        switch (this.f39386a) {
            case 0:
                String tag = (String) obj;
                C4041c c4041c = u.f39388J;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(tag, "tag");
                TopTabModel topTabModel = (TopTabModel) K9.t.L0(this$0.f39390G);
                topTabModel.setTag(tag);
                topTabModel.notifyChange();
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                C4041c c4041c2 = u.f39388J;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.getClass();
                if (!((Boolean) this$0.f39391I.b(this$0, u.f39389K[1])).booleanValue()) {
                    ((AbstractC0963x2) this$0.m()).f11681u.setCurrentItem(iIntValue, false);
                }
                break;
            case 2:
                C4041c c4041c3 = u.f39388J;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                TopTabModel topTabModel2 = (TopTabModel) K9.t.C0(this$0.f39390G);
                b0 b0Var = b0.f2232a;
                topTabModel2.setName(b0.f2233b.isKol() == 1 ? com.example.shortsky.common.language.e.a("app_ui_kol") : com.example.shortsky.common.language.e.a("app_ui_invite"));
                topTabModel2.notifyChange();
                break;
            default:
                View it = (View) obj;
                C4041c c4041c4 = u.f39388J;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                N activity = this$0.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
        }
        return a3;
    }
}
