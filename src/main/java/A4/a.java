package A4;

import E4.C0404b;
import E4.C0419q;
import E4.b0;
import J9.A;
import K9.AbstractC0520d;
import android.app.Activity;
import android.content.Context;
import android.view.Menu;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.MediatorLiveData;
import b4.AbstractC0911k1;
import b4.v3;
import c4.C1037B;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.data.UserData;
import com.example.shortsky.model.ClassifyTabModel;
import com.example.shortsky.modules.classify.ClassifyActivity;
import com.example.shortsky.modules.h5.H5Activity;
import com.example.shortsky.modules.help.FeedbackHistoryActivity;
import com.example.shortsky.modules.settings.AccountCancelActivity;
import com.example.shortsky.modules.vip.VipStateActivity;
import com.formal.shortsky.R;
import com.hjq.toast.Toaster;
import d.AbstractActivityC3295p;
import d4.C3308f;
import e4.C3356d;
import e4.C3360h;
import e4.C3363k;
import e4.C3366n;
import f4.C3440F;
import f4.C3444J;
import f4.C3451b;
import f4.v;
import g4.r;
import i4.C3679j;
import java.util.ArrayList;
import java.util.List;
import k4.y;
import kotlin.jvm.internal.Intrinsics;
import m4.C3917h;
import n7.C4039a;
import n7.C4041c;
import o3.x;
import o4.C4111d;
import ob.AbstractC4133C;
import r6.C4350b;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f136b;

    public /* synthetic */ a(Object obj, int i7) {
        this.f135a = i7;
        this.f136b = obj;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        int i7 = 3;
        N9.d dVar = null;
        A a3 = A.f4453a;
        Object obj2 = this.f136b;
        switch (this.f135a) {
            case 0:
                int i9 = AccountCancelActivity.f19372d;
                AccountCancelActivity this$0 = (AccountCancelActivity) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter((View) obj, "it");
                com.facebook.appevents.g.w(this$0, new b(i7, dVar));
                break;
            case 1:
                UserData userData = (UserData) obj;
                int i10 = VipStateActivity.f19379d;
                VipStateActivity this$02 = (VipStateActivity) obj2;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                TextView textView = ((v3) this$02.j()).f11629v;
                b0 b0Var = b0.f2232a;
                textView.setText(b0.m() ? userData.getVip().getName() : com.example.shortsky.common.language.e.a("free_vip"));
                ((v3) this$02.j()).f11626s.setText(userData.getVip().getTimeStr());
                break;
            case 2:
                Throwable it = (Throwable) obj;
                D4.l this$03 = (D4.l) obj2;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                Toaster.show((CharSequence) W3.d.b(it));
                P3.e.b(this$03);
                break;
            case 3:
                C0419q this$04 = (C0419q) obj2;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Intrinsics.checkNotNullParameter("play_task", "$tag");
                this$04.f2309b.remove("play_task");
                break;
            case 4:
                if (obj != ((AbstractC0520d) obj2)) {
                    break;
                }
                break;
            case 5:
                String it2 = (String) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                ((ArrayList) obj2).add(it2);
                break;
            case 6:
                C1037B this$05 = (C1037B) obj2;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                Intrinsics.checkNotNullParameter((View) obj, "it");
                this$05.c();
                break;
            case 7:
                PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                int i11 = ClassifyActivity.f19256f;
                ClassifyActivity this$06 = (ClassifyActivity) obj2;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$06), null, null, new C3308f(this$06, onRefresh, null), 3);
                break;
            case 8:
                int i12 = ClassifyActivity.f19256f;
                ClassifyTabModel moreModel = (ClassifyTabModel) obj2;
                Intrinsics.checkNotNullParameter(moreModel, "$moreModel");
                moreModel.setOpenMore(false);
                moreModel.notifyChange();
                break;
            case 9:
                break;
            case 10:
                PageRefreshLayout onRefresh2 = (PageRefreshLayout) obj;
                C3360h this$07 = (C3360h) obj2;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh2, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$07), null, null, new C3356d(this$07, onRefresh2, null), 3);
                break;
            case 11:
                PageRefreshLayout onRefresh3 = (PageRefreshLayout) obj;
                C3366n this$08 = (C3366n) obj2;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh3, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$08), null, null, new C3363k(this$08, onRefresh3, null), 3);
                break;
            case 12:
                C4350b c4350b = C3440F.f31802S;
                ShortPlayFragment fragment = (ShortPlayFragment) obj2;
                Intrinsics.checkNotNullParameter(fragment, "$fragment");
                Lifecycle lifecycle = ((LifecycleOwner) obj).getLifecycle();
                lifecycle.addObserver(new v(lifecycle, fragment));
                break;
            case 13:
                Throwable it3 = (Throwable) obj;
                C3444J this$09 = (C3444J) obj2;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                this$09.f6311a.setValue(new P3.g(P3.f.f6315c, it3));
                break;
            case 14:
                Throwable it4 = (Throwable) obj;
                r this$010 = (r) obj2;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                Toaster.show((CharSequence) W3.d.b(it4));
                P3.e.b(this$010);
                break;
            case 15:
                C3679j this$011 = (C3679j) obj2;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                Intrinsics.checkNotNullParameter((View) obj, "it");
                this$011.c();
                break;
            case 16:
                Integer num = (Integer) obj;
                num.getClass();
                C3451b onSelectedSpeed = (C3451b) obj2;
                Intrinsics.checkNotNullParameter(onSelectedSpeed, "$onSelectedSpeed");
                onSelectedSpeed.invoke(num);
                break;
            case 17:
                t8.f view = (t8.f) obj;
                Intrinsics.checkNotNullParameter(view, "view");
                Activity activityI = AbstractC4667b.i();
                Intrinsics.checkNotNull(activityI, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
                C0404b.i((AbstractActivityC3295p) activityI, view, (JinbiInfoData) obj2, null, null);
                break;
            case 18:
                Throwable it5 = (Throwable) obj;
                y this$012 = (y) obj2;
                Intrinsics.checkNotNullParameter(this$012, "this$0");
                Intrinsics.checkNotNullParameter(it5, "it");
                y2.g.a("报错 " + it5);
                P3.e.b(this$012);
                break;
            case 19:
                break;
            case 20:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C3917h this$013 = (C3917h) obj2;
                Intrinsics.checkNotNullParameter(this$013, "this$0");
                if (zBooleanValue && this$013.f34494c.length() > 0) {
                    this$013.a(null, this$013.f34494c);
                    this$013.f34494c = "";
                }
                break;
            case 21:
                x it6 = (x) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                break;
            case 22:
                PageRefreshLayout onRefresh4 = (PageRefreshLayout) obj;
                int i13 = FeedbackHistoryActivity.f19325d;
                FeedbackHistoryActivity this$014 = (FeedbackHistoryActivity) obj2;
                Intrinsics.checkNotNullParameter(this$014, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh4, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$014), null, null, new C4111d(onRefresh4, null), 3);
                break;
            case 23:
                Toaster.show((CharSequence) W3.d.b((Throwable) obj));
                P3.e.b((p4.q) obj2);
                break;
            case 24:
                ((Menu) obj2).findItem(R.id.encode_url).setVisible(((Boolean) obj).booleanValue());
                break;
            case 25:
                C4039a c4039a = q4.m.f36293I;
                q4.m this$015 = (q4.m) obj2;
                Intrinsics.checkNotNullParameter(this$015, "this$0");
                Intrinsics.checkNotNullParameter((View) obj, "it");
                C4350b c4350b2 = H5Activity.f19297h;
                Context contextRequireContext = this$015.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                String str = ((q4.y) this$015.f36295G.getValue()).k;
                c4350b2.getClass();
                C4350b.w(contextRequireContext, str, "");
                break;
            case 26:
                C4041c c4041c = q4.x.f36333J;
                q4.x this$016 = (q4.x) obj2;
                Intrinsics.checkNotNullParameter(this$016, "this$0");
                t4.h hVar = t4.h.f37449a;
                LinearLayout rightLayout = ((AbstractC0911k1) this$016.m()).f11382s;
                Intrinsics.checkNotNullExpressionValue(rightLayout, "rightLayout");
                t4.h.a(rightLayout, (List) obj, "invite");
                break;
            case 27:
                String str2 = (String) obj;
                MediatorLiveData this_apply = (MediatorLiveData) obj2;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                Intrinsics.checkNotNull(str2);
                this_apply.setValue(Boolean.valueOf(str2.length() > 0));
                break;
            default:
                Throwable it7 = (Throwable) obj;
                w4.l this$017 = (w4.l) obj2;
                Intrinsics.checkNotNullParameter(this$017, "this$0");
                Intrinsics.checkNotNullParameter(it7, "it");
                Toaster.show((CharSequence) W3.d.b(it7));
                P3.e.b(this$017);
                break;
        }
        return a3;
    }
}
