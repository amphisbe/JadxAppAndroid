package ob;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b4.X0;
import c4.C1042G;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase_Impl;
import com.example.shortsky.Config;
import com.example.shortsky.model.HomeStyle1Model;
import com.example.shortsky.modules.launch.LaunchActivity;
import com.hjq.toast.Toaster;
import h0.AbstractC3574m;
import i4.C3677h;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;
import n3.CallableC4013a;
import n7.C4039a;
import n7.C4040b;
import q4.C4269f;
import t3.EnumC4439a;
import w1.AbstractC4549a;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class X implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35604a;

    public /* synthetic */ X(int i7) {
        this.f35604a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) throws IllegalAccessException {
        String requestContentType;
        int i7 = 3;
        X0 x02 = null;
        boolean zF = false;
        int i9 = 1;
        J9.A a3 = J9.A.f4453a;
        switch (this.f35604a) {
            case 0:
                N9.g gVar = (N9.g) obj;
                if (gVar instanceof Y) {
                    return (Y) gVar;
                }
                return null;
            case 1:
                String str = (String) obj;
                R0.G g10 = com.facebook.appevents.i.f19518c;
                if (g10 == null) {
                    throw new IllegalStateException("You can't access the transaction repository if you don't initialize it!");
                }
                if (str != null && !mb.u.R(str)) {
                    return TextUtils.isDigitsOnly(str) ? g10.h(str, "") : g10.h("", str);
                }
                C4015c c4015cP = ((ChuckerDatabase) g10.f6803b).p();
                c4015cP.getClass();
                return ((ChuckerDatabase_Impl) c4015cP.f34895b).f820e.a(new String[]{"transactions"}, new CallableC4013a(c4015cP, C1.z.a(0, "SELECT id, requestDate, tookMs, protocol, method, host, path, scheme, responseCode, requestPayloadSize, responsePayloadSize, error, graphQLDetected, graphQlOperationName FROM transactions ORDER BY requestDate DESC"), i7));
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    t4.h hVar = t4.h.f37449a;
                    t4.h.e();
                }
                return a3;
            case 3:
                r3.b onBind = (r3.b) obj;
                Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
                Object objR = onBind.r();
                if (objR instanceof HomeStyle1Model) {
                    AbstractC3574m abstractC3574m = onBind.f36881w;
                    if (abstractC3574m == null) {
                        try {
                            Object objInvoke = X0.class.getMethod("B", View.class).invoke(null, onBind.itemView);
                            if (!(objInvoke instanceof X0)) {
                                objInvoke = null;
                            }
                            X0 x03 = (X0) objInvoke;
                            onBind.f36881w = x03;
                            x02 = x03;
                        } catch (InvocationTargetException unused) {
                        }
                    } else {
                        x02 = (X0) (abstractC3574m instanceof X0 ? abstractC3574m : null);
                    }
                    if (x02 != null) {
                        RecyclerView rv1 = x02.f11051r;
                        Intrinsics.checkNotNullExpressionValue(rv1, "rv1");
                        fc.a.z(rv1, ((HomeStyle1Model) objR).getList());
                    }
                }
                return a3;
            case 4:
                r3.g divider = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider, "$this$divider");
                divider.f36914d = AbstractC4667b.p(13);
                divider.b(0);
                EnumC4439a enumC4439a = EnumC4439a.f37429a;
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider.f36912b = enumC4439a;
                return a3;
            case 5:
                HttpTransaction httpTransaction = (HttpTransaction) obj;
                if (httpTransaction != null && !Intrinsics.areEqual(httpTransaction.getFormattedPath(true), httpTransaction.getFormattedPath(false))) {
                    zF = true;
                }
                return Boolean.valueOf(zF);
            case 6:
                HttpTransaction httpTransaction2 = (HttpTransaction) obj;
                if (httpTransaction2 != null && (requestContentType = httpTransaction2.getRequestContentType()) != null) {
                    zF = mb.u.F(requestContentType, "x-www-form-urlencoded", true);
                }
                return Boolean.valueOf(zF);
            case 7:
                r3.g divider2 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider2, "$this$divider");
                divider2.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                divider2.b(Color.parseColor("#F1F1F1"));
                return a3;
            case 8:
                r3.g divider3 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider3, "$this$divider");
                divider3.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                divider3.b(Color.parseColor("#F1F1F1"));
                return a3;
            case 9:
                View it = (View) obj;
                C4039a c4039a = q4.m.f36293I;
                Intrinsics.checkNotNullParameter(it, "it");
                E4.b0.p(new C3677h(9));
                return a3;
            case 10:
                View it2 = (View) obj;
                C4039a c4039a2 = q4.m.f36293I;
                Intrinsics.checkNotNullParameter(it2, "it");
                new C4269f().q();
                return a3;
            case 11:
                View it3 = (View) obj;
                C4039a c4039a3 = q4.m.f36293I;
                Intrinsics.checkNotNullParameter(it3, "it");
                E4.b0 b0Var = E4.b0.f2232a;
                String text = E4.b0.f();
                Intrinsics.checkNotNullParameter(text, "text");
                try {
                    ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                return a3;
            case 12:
                r3.g divider4 = (r3.g) obj;
                C4039a c4039a4 = q4.m.f36293I;
                Intrinsics.checkNotNullParameter(divider4, "$this$divider");
                divider4.f36914d = AbstractC4667b.p(12);
                divider4.b(0);
                return a3;
            case 13:
                View it4 = (View) obj;
                C4040b c4040b = q4.s.f36305I;
                Intrinsics.checkNotNullParameter(it4, "it");
                E4.b0.p(new C3677h(10));
                return a3;
            case 14:
                View it5 = (View) obj;
                C4040b c4040b2 = q4.s.f36305I;
                Intrinsics.checkNotNullParameter(it5, "it");
                new C4269f().q();
                return a3;
            case 15:
                View it6 = (View) obj;
                C4040b c4040b3 = q4.s.f36305I;
                Intrinsics.checkNotNullParameter(it6, "it");
                E4.b0 b0Var2 = E4.b0.f2232a;
                String text2 = E4.b0.f();
                Intrinsics.checkNotNullParameter(text2, "text");
                try {
                    ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text2));
                    break;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                return a3;
            case 16:
                r3.g divider5 = (r3.g) obj;
                C4040b c4040b4 = q4.s.f36305I;
                Intrinsics.checkNotNullParameter(divider5, "$this$divider");
                divider5.f36914d = AbstractC4667b.p(10);
                divider5.b(0);
                return a3;
            case 17:
                mb.e it7 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return new C3.b("#FF2E4F");
            case 18:
                mb.e it8 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                return new C3.b("#FF2E4F");
            case 19:
                t8.f it9 = (t8.f) obj;
                int i10 = LaunchActivity.f19337i;
                Intrinsics.checkNotNullParameter(it9, "it");
                AbstractC4667b.c();
                return a3;
            case 20:
                t8.f it10 = (t8.f) obj;
                int i11 = LaunchActivity.f19337i;
                Intrinsics.checkNotNullParameter(it10, "it");
                AbstractC4667b.c();
                return a3;
            case 21:
                ((t8.f) obj).c();
                Config.INSTANCE.setAccredit(true);
                return a3;
            case 22:
                AbstractC4667b.c();
                return a3;
            case 23:
                AbstractC4667b.c();
                return a3;
            case 24:
                return 1000L;
            case 25:
                Throwable it11 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it11, "it");
                return a3;
            case 26:
                r3.g divider6 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider6, "$this$divider");
                divider6.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f5 = 15;
                r3.g.c(divider6, AbstractC4667b.p(f5), AbstractC4667b.p(f5), false, 28);
                divider6.b(Color.parseColor("#444450"));
                return a3;
            case 27:
                View it12 = (View) obj;
                Intrinsics.checkNotNullParameter(it12, "it");
                new C1042G(null, 3).q();
                return a3;
            case 28:
                r3.g divider7 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider7, "$this$divider");
                divider7.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                divider7.b(Color.parseColor("#F5F5F5"));
                return a3;
            default:
                View it13 = (View) obj;
                Intrinsics.checkNotNullParameter(it13, "it");
                E4.b0.p(new C3677h(i9));
                return a3;
        }
    }
}
