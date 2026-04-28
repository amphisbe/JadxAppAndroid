package i4;

import E4.b0;
import J9.A;
import W9.l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0909k;
import com.example.shortsky.Config;
import com.example.shortsky.modules.vip.BuyVipActivity;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3673d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3675f f33215b;

    public /* synthetic */ C3673d(C3675f c3675f, int i7) {
        this.f33214a = i7;
        this.f33215b = c3675f;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        C3675f this$0 = this.f33215b;
        switch (this.f33214a) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                LinearLayout vip = ((AbstractC0909k) this$0.getBinding()).f11375v;
                Intrinsics.checkNotNullExpressionValue(vip, "vip");
                b0 b0Var = b0.f2232a;
                vip.setVisibility((b0.n() || !Config.INSTANCE.isOpenVip()) ? 8 : 0);
                break;
            case 1:
                View it = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.c();
                break;
            case 2:
                View it2 = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                Context context = this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Intent intent = new Intent(context, (Class<?>) BuyVipActivity.class);
                if (jVarArr.length != 0) {
                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                }
                if (!(context instanceof Activity)) {
                    com.bumptech.glide.d.f0(intent);
                }
                context.startActivity(intent);
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                RecyclerView sectionRv = ((AbstractC0909k) this$0.getBinding()).f11373t;
                Intrinsics.checkNotNullExpressionValue(sectionRv, "sectionRv");
                fc.a.n(sectionRv).p(iIntValue, true);
                break;
        }
        return a3;
    }
}
