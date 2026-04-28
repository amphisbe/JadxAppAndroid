package A4;

import E4.b0;
import J9.A;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import b4.H2;
import com.example.shortsky.Config;
import com.example.shortsky.modules.h5.H5Activity;
import com.example.shortsky.modules.settings.AccountManageActivity;
import com.example.shortsky.modules.settings.SettingsActivity;
import com.hjq.shape.view.ShapeTextView;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import r6.C4350b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingsActivity f161b;

    public /* synthetic */ l(SettingsActivity settingsActivity, int i7) {
        this.f160a = i7;
        this.f161b = settingsActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        int i7 = 3;
        int i9 = 1;
        N9.d dVar = null;
        A a3 = A.f4453a;
        SettingsActivity this$0 = this.f161b;
        switch (this.f160a) {
            case 0:
                View it = (View) obj;
                int i10 = SettingsActivity.f19375d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Intent intent = new Intent(this$0, (Class<?>) AccountManageActivity.class);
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
                int i11 = SettingsActivity.f19375d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                C4350b c4350b = H5Activity.f19297h;
                String strA = com.example.shortsky.common.language.e.a("set_privacy");
                c4350b.getClass();
                C4350b.w(this$0, Config.POLICY_URL, strA);
                break;
            case 2:
                View it3 = (View) obj;
                int i12 = SettingsActivity.f19375d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                C4350b c4350b2 = H5Activity.f19297h;
                String strA2 = com.example.shortsky.common.language.e.a("set_service");
                c4350b2.getClass();
                C4350b.w(this$0, Config.SERVICE_URL, strA2);
                break;
            case 3:
                View it4 = (View) obj;
                int i13 = SettingsActivity.f19375d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                com.facebook.appevents.g.w(this$0, new n(i7, dVar, i));
                break;
            case 4:
                View it5 = (View) obj;
                int i14 = SettingsActivity.f19375d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it5, "it");
                com.facebook.appevents.g.w(this$0, new n(i7, dVar, i9));
                break;
            case 5:
                View it6 = (View) obj;
                int i15 = SettingsActivity.f19375d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it6, "it");
                com.facebook.appevents.g.w(this$0, new b(this$0, dVar, i9));
                break;
            default:
                int i16 = SettingsActivity.f19375d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ShapeTextView logOut = ((H2) this$0.j()).f10778v;
                Intrinsics.checkNotNullExpressionValue(logOut, "logOut");
                b0 b0Var = b0.f2232a;
                logOut.setVisibility(b0.j() ? 8 : 0);
                LinearLayout accountManage = ((H2) this$0.j()).f10774r;
                Intrinsics.checkNotNullExpressionValue(accountManage, "accountManage");
                accountManage.setVisibility(b0.j() ? 8 : 0);
                break;
        }
        return a3;
    }
}
