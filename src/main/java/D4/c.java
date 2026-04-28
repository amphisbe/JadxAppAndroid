package D4;

import E4.C0404b;
import E4.b0;
import J9.A;
import K9.t;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b4.z3;
import com.example.shortsky.model.WithdrawItemModel;
import com.example.shortsky.model.WithdrawTypeModel;
import com.example.shortsky.modules.coin.CoinDetailActivity;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import com.hjq.toast.Toaster;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WithdrawActivity f1431b;

    public /* synthetic */ c(WithdrawActivity withdrawActivity, int i7) {
        this.f1430a = i7;
        this.f1431b = withdrawActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W9.l
    public final Object invoke(Object obj) {
        String showName;
        String name;
        WithdrawActivity this$0 = this.f1431b;
        A a3 = A.f4453a;
        switch (this.f1430a) {
            case 0:
                t8.f it = (t8.f) obj;
                int i7 = WithdrawActivity.f19380f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                C0404b.k(this$0);
                break;
            case 1:
                int i9 = WithdrawActivity.f19380f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.l().e();
                break;
            case 2:
                View it2 = (View) obj;
                int i10 = WithdrawActivity.f19380f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                CoinDetailActivity.f19259f.getClass();
                Intrinsics.checkNotNullParameter(this$0, "context");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("openExchangeItem", Boolean.TRUE)}, 1);
                Intent intent = new Intent(this$0, (Class<?>) CoinDetailActivity.class);
                if (jVarArr.length != 0) {
                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent);
                }
                this$0.startActivity(intent);
                break;
            default:
                View it3 = (View) obj;
                int i11 = WithdrawActivity.f19380f;
                WithdrawActivity this$02 = this.f1431b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                RecyclerView rv = ((z3) this$02.j()).f11735s;
                Intrinsics.checkNotNullExpressionValue(rv, "rv");
                WithdrawItemModel withdrawItemModel = (WithdrawItemModel) t.E0(fc.a.n(rv).f());
                WithdrawTypeModel withdrawTypeModel = (WithdrawTypeModel) this$02.l().f1460e.getValue();
                String str = (withdrawTypeModel == null || (name = withdrawTypeModel.getName()) == null) ? "" : name;
                WithdrawTypeModel withdrawTypeModel2 = (WithdrawTypeModel) this$02.l().f1460e.getValue();
                String str2 = (withdrawTypeModel2 == null || (showName = withdrawTypeModel2.getShowName()) == null) ? "" : showName;
                if (withdrawItemModel == null || str.length() == 0) {
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("toast_type"));
                } else {
                    b0.p(new d(0, this$02, withdrawItemModel, str, str2));
                }
                break;
        }
        return a3;
    }
}
