package s4;

import E4.C0415m;
import J9.A;
import R1.q;
import W9.l;
import android.view.View;
import androidx.view.LifecycleOwnerKt;
import com.example.shortsky.Config;
import com.example.shortsky.modules.h5.H5Activity;
import com.example.shortsky.modules.login.LoginActivity;
import com.facebook.InterfaceC3015l;
import com.facebook.login.z;
import kotlin.jvm.internal.Intrinsics;
import mb.e;
import n7.C4040b;
import ob.AbstractC4133C;
import r6.C4350b;
import t8.f;
import y2.g;

/* JADX INFO: renamed from: s4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4410a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoginActivity f37241b;

    public /* synthetic */ C4410a(LoginActivity loginActivity, int i7) {
        this.f37240a = i7;
        this.f37241b = loginActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        int i7 = 8;
        N9.d dVar = null;
        A a3 = A.f4453a;
        LoginActivity this$0 = this.f37241b;
        switch (this.f37240a) {
            case 0:
                View it = (View) obj;
                C4040b c4040b = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.finish();
                break;
            case 1:
                View it2 = (View) obj;
                C4040b c4040b2 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new C4412c(this$0, null), 3);
                break;
            case 2:
                View it3 = (View) obj;
                C4040b c4040b3 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                C0415m c0415m = C0415m.f2297a;
                C4410a onSuccess = new C4410a(this$0, i7);
                Intrinsics.checkNotNullParameter(this$0, "activity");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                try {
                    if (Config.INSTANCE.getSsDebug()) {
                        onSuccess.invoke("test");
                    } else {
                        z zVar = com.facebook.login.A.f19784b;
                        zVar.c().d((InterfaceC3015l) C0415m.f2298b.getValue(), new q(onSuccess, i7));
                        zVar.c().b(this$0, Yb.l.X("public_profile"));
                    }
                } catch (Exception e2) {
                    g.a("facebookLogin: 登录失败" + e2);
                }
                break;
            case 3:
                View it4 = (View) obj;
                C4040b c4040b4 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                this$0.finish();
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new C4413d(2, null), 3);
                break;
            case 4:
                e it5 = (e) obj;
                C4040b c4040b5 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it5, "it");
                break;
            case 5:
                e it6 = (e) obj;
                C4040b c4040b6 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it6, "it");
                break;
            case 6:
                View it7 = (View) obj;
                C4040b c4040b7 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it7, "it");
                C4350b c4350b = H5Activity.f19297h;
                String strA = com.example.shortsky.common.language.e.a("set_privacy");
                c4350b.getClass();
                C4350b.w(this$0, Config.POLICY_URL, strA);
                break;
            case 7:
                View it8 = (View) obj;
                C4040b c4040b8 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it8, "it");
                C4350b c4350b2 = H5Activity.f19297h;
                String strA2 = com.example.shortsky.common.language.e.a("set_service");
                c4350b2.getClass();
                C4350b.w(this$0, Config.SERVICE_URL, strA2);
                break;
            case 8:
                String token = (String) obj;
                C4040b c4040b9 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(token, "token");
                com.facebook.appevents.g.w(this$0, new C4411b(this$0, token, dVar, 1));
                break;
            case 9:
                f it9 = (f) obj;
                C4040b c4040b10 = LoginActivity.f19343d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it9, "it");
                this$0.finish();
                break;
            default:
                com.facebook.appevents.g.w(this$0, new C4411b(this$0, (String) obj, dVar, 0));
                break;
        }
        return a3;
        return a3;
    }
}
