package B4;

import J9.A;
import K9.w;
import android.content.Intent;
import android.view.View;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0871b3;
import com.applovin.sdk.AppLovinSdk;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.modules.invite.InviteFriendsActivity;
import com.example.shortsky.modules.settings.LanguageActivity;
import com.example.shortsky.modules.test.TestActivity;
import com.google.android.gms.ads.MobileAds;
import com.vungle.ads.internal.Constants;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.x0;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TestActivity f484b;

    public /* synthetic */ a(TestActivity testActivity, int i7) {
        this.f483a = i7;
        this.f484b = testActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        int i7 = 2;
        int i9 = 0;
        A a3 = A.f4453a;
        TestActivity this$0 = this.f484b;
        switch (this.f483a) {
            case 0:
                View it = (View) obj;
                int i10 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Intent intent = new Intent(this$0, (Class<?>) LanguageActivity.class);
                if (jVarArr.length != 0) {
                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent);
                }
                this$0.startActivity(intent);
                break;
            case 1:
                View it2 = (View) obj;
                int i11 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Intent intent2 = new Intent(this$0, (Class<?>) InviteFriendsActivity.class);
                if (jVarArr2.length != 0) {
                    com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent2);
                }
                this$0.startActivity(intent2);
                break;
            case 2:
                View it3 = (View) obj;
                int i12 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                this$0.w(new h(this$0, null));
                break;
            case 3:
                View it4 = (View) obj;
                int i13 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                this$0.w(new f(this$0, null));
                break;
            case 4:
                int i14 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ProgressBar progressBar = ((AbstractC0871b3) this$0.j()).f11156z;
                Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
                progressBar.setVisibility(8);
                this$0.f19377d = null;
                break;
            case 5:
                Throwable it5 = (Throwable) obj;
                int i15 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it5, "it");
                this$0.u("所有id上报失败");
                break;
            case 6:
                View it6 = (View) obj;
                int i16 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it6, "it");
                x0 x0Var = this$0.f19377d;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                break;
            case 7:
                View it7 = (View) obj;
                int i17 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it7, "it");
                RecyclerView rv = ((AbstractC0871b3) this$0.j()).f11139A;
                Intrinsics.checkNotNullExpressionValue(rv, "rv");
                fc.a.z(rv, w.f4882a);
                break;
            case 8:
                View it8 = (View) obj;
                int i18 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it8, "it");
                AppLovinSdk.getInstance(this$0).showMediationDebugger();
                break;
            case 9:
                View it9 = (View) obj;
                int i19 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it9, "it");
                MobileAds.openAdInspector(this$0, new b(i9));
                break;
            case 10:
                View it10 = (View) obj;
                int i20 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it10, "it");
                new H3.d().b(this$0, new AdInfoModel(0, "test", "google", "", Constants.PLACEMENT_TYPE_INTERSTITIAL, 0, 0, null, 224, null), new Rb.c(i7));
                break;
            default:
                View it11 = (View) obj;
                int i21 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it11, "it");
                boolean z3 = M3.b.f5630a;
                Intrinsics.checkNotNullParameter("test", "position");
                List list = (List) M3.b.f5632c.get("test");
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    ((N3.d) list.get(0)).a(this$0, new Z5.e(2));
                }
                break;
        }
        return a3;
    }
}
