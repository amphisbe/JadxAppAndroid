package z4;

import J9.A;
import K9.w;
import W9.l;
import android.content.Intent;
import android.view.View;
import androidx.view.LifecycleOwnerKt;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.Config;
import com.example.shortsky.data.SearchHistoryData;
import com.example.shortsky.modules.main.MainActivity;
import com.example.shortsky.modules.search.SearchActivity;
import com.ss.ttm.player.C;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f39908b;

    public /* synthetic */ b(SearchActivity searchActivity, int i7) {
        this.f39907a = i7;
        this.f39908b = searchActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        SearchActivity this$0 = this.f39908b;
        switch (this.f39907a) {
            case 0:
                PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                int i7 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new f(this$0, onRefresh, null), 3);
                break;
            case 1:
                View it = (View) obj;
                int i9 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                Intrinsics.checkNotNullParameter(this$0, "context");
                if (!(AbstractC4667b.i() instanceof MainActivity)) {
                    J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                    Intent intent = new Intent(this$0, (Class<?>) MainActivity.class);
                    if (jVarArr.length != 0) {
                        com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                    }
                    Intrinsics.checkNotNullParameter(intent, "<this>");
                    intent.addFlags(67108864);
                    Intrinsics.checkNotNullParameter(intent, "<this>");
                    intent.addFlags(C.ENCODING_PCM_A_LAW);
                    this$0.startActivity(intent);
                }
                break;
            case 2:
                View it2 = (View) obj;
                int i10 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                this$0.t();
                break;
            default:
                View it3 = (View) obj;
                int i11 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                k kVarL = this$0.l();
                kVarL.getClass();
                Config.INSTANCE.setSearchHistory(new SearchHistoryData(new ArrayList()));
                kVarL.f39934e.setValue(w.f4882a);
                this$0.u(false);
                break;
        }
        return a3;
    }
}
