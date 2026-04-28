package A4;

import E4.b0;
import J9.A;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import b4.AbstractC0877d;
import com.example.shortsky.modules.settings.AccountCancelActivity;
import com.example.shortsky.modules.settings.AccountManageActivity;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountManageActivity f141b;

    public /* synthetic */ c(AccountManageActivity accountManageActivity, int i7) {
        this.f140a = i7;
        this.f141b = accountManageActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        AccountManageActivity this$0 = this.f141b;
        switch (this.f140a) {
            case 0:
                View it = (View) obj;
                int i7 = AccountManageActivity.f19373d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Intent intent = new Intent(this$0, (Class<?>) AccountCancelActivity.class);
                if (jVarArr.length != 0) {
                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent);
                }
                this$0.startActivity(intent);
                break;
            default:
                int i9 = AccountManageActivity.f19373d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                AbstractC0877d abstractC0877d = (AbstractC0877d) this$0.j();
                if (b0.f2233b.getGoogleState()) {
                    abstractC0877d.f11171t.setTextColor(Color.parseColor("#B7B7B7"));
                    abstractC0877d.f11171t.setText(com.example.shortsky.common.language.e.a("account_bound"));
                } else {
                    abstractC0877d.f11171t.setText(com.example.shortsky.common.language.e.a("account_bound_not"));
                }
                if (!b0.f2233b.getFacebookState()) {
                    abstractC0877d.f11170s.setText(com.example.shortsky.common.language.e.a("account_bound_not"));
                } else {
                    abstractC0877d.f11170s.setTextColor(Color.parseColor("#B7B7B7"));
                    abstractC0877d.f11170s.setText(com.example.shortsky.common.language.e.a("account_bound"));
                }
                break;
        }
        return a3;
    }
}
