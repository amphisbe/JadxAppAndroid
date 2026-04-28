package C4;

import J9.A;
import K9.t;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0956w;
import com.example.shortsky.model.VipItemModel;
import com.example.shortsky.modules.vip.BuyVipActivity;
import com.example.shortsky.modules.vip.VipStateActivity;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BuyVipActivity f869b;

    public /* synthetic */ b(BuyVipActivity buyVipActivity, int i7) {
        this.f868a = i7;
        this.f869b = buyVipActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        A a3 = A.f4453a;
        BuyVipActivity this$0 = this.f869b;
        int i7 = 0;
        switch (this.f868a) {
            case 0:
                int i9 = BuyVipActivity.f19378d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                RecyclerView rv = ((AbstractC0956w) this$0.j()).f11632t;
                Intrinsics.checkNotNullExpressionValue(rv, "rv");
                VipItemModel vipItemModel = (VipItemModel) t.F0(0, fc.a.n(rv).f());
                if (vipItemModel != null) {
                    com.facebook.appevents.g.w(this$0, new e(this$0, vipItemModel, null, i7));
                }
                break;
            case 1:
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Intent intent = new Intent(this$0, (Class<?>) VipStateActivity.class);
                if (jVarArr.length != 0) {
                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent);
                }
                this$0.startActivity(intent);
                this$0.finish();
                break;
            default:
                J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Intent intent2 = new Intent(this$0, (Class<?>) VipStateActivity.class);
                if (jVarArr2.length != 0) {
                    com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent2);
                }
                this$0.startActivity(intent2);
                this$0.finish();
                break;
        }
        return a3;
    }
}
