package p4;

import E4.C0404b;
import E4.l0;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import b4.AbstractC0904i2;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.TodaySignNotifyData;
import com.example.shortsky.modules.search.SearchActivity;
import com.hjq.toast.Toaster;
import e4.C3353a;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4201B f36019b;

    public /* synthetic */ w(C4201B c4201b, int i7) {
        this.f36018a = i7;
        this.f36019b = c4201b;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        C3353a c3353a;
        Intent intent;
        J9.A a3 = J9.A.f4453a;
        C4201B this$0 = this.f36019b;
        switch (this.f36018a) {
            case 0:
                TodaySignNotifyData it = (TodaySignNotifyData) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                ((C4202C) this$0.f35972G.getValue()).f35975c.setValue(it);
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (zBooleanValue && (c3353a = this$0.H) != null) {
                    ((AbstractC0904i2) this$0.m()).f11322v.setCurrentItem(Math.min(((AbstractC0904i2) this$0.m()).f11322v.getCurrentItem() + 1, c3353a.getItemCount()));
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter((View) obj, "it");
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
            case 3:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter((View) obj, "it");
                Context contextRequireContext = this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                C0404b.m(contextRequireContext);
                break;
            case 4:
                PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                this$0.f35974J = true;
                l0 l0Var = l0.f2293a;
                new C4.i(this$0, 13).invoke();
                break;
            default:
                Toaster.show((CharSequence) W3.d.b((Throwable) obj));
                PageRefreshLayout.K(((AbstractC0904i2) this$0.m()).f11319s, null, 3);
                break;
        }
        return a3;
    }
}
