package A4;

import E4.b0;
import J0.r;
import J9.A;
import Pb.C;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import c4.C1048M;
import com.android.billingclient.api.Purchase;
import com.example.shortsky.Config;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.launch.LaunchActivity;
import com.example.shortsky.modules.settings.LanguageActivity;
import com.example.shortsky.modules.test.TestActivity;
import com.example.shortsky.modules.vip.VipStateActivity;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import r8.C4352a;
import t3.EnumC4439a;
import w1.AbstractC4549a;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f144a;

    public /* synthetic */ e(int i7) {
        this.f144a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i7 = 4;
        int i9 = 28;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        A a3 = A.f4453a;
        switch (this.f144a) {
            case 0:
                r3.g divider = (r3.g) obj;
                int i10 = LanguageActivity.f19374d;
                Intrinsics.checkNotNullParameter(divider, "$this$divider");
                divider.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f5 = 16;
                r3.g.c(divider, AbstractC4667b.p(f5), AbstractC4667b.p(f5), false, 28);
                divider.b(Color.parseColor("#1AEBEBEB"));
                break;
            case 1:
                long jLongValue = ((Long) obj).longValue();
                int i11 = TestActivity.f19376e;
                break;
            case 2:
                View it = (View) obj;
                int i12 = TestActivity.f19376e;
                Intrinsics.checkNotNullParameter(it, "it");
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new B4.g(2, null), 3);
                break;
            case 3:
                mb.e it2 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                break;
            case 4:
                View it3 = (View) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                Activity context = AbstractC4667b.i();
                String packageName = context.getPackageName();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                try {
                    StringBuilder sb2 = new StringBuilder("https://play.google.com/store/account/subscriptions");
                    sb2.append("?package=" + packageName);
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
                    intent.setPackage("com.android.vending");
                    context.startActivity(intent);
                } catch (Exception unused) {
                    StringBuilder sb3 = new StringBuilder("https://play.google.com/store/account/subscriptions");
                    sb3.append("?package=" + packageName);
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(sb3.toString())));
                }
                break;
            case 5:
                View it4 = (View) obj;
                int i13 = VipStateActivity.f19379d;
                Intrinsics.checkNotNullParameter(it4, "it");
                new C1048M(com.example.shortsky.common.language.e.a("vip_description"), com.example.shortsky.common.language.e.a("android_subscriber_vip_brief"), com.example.shortsky.common.language.e.a("ok"), 8388611, null, null, 100).q();
                break;
            case 6:
                r3.g divider2 = (r3.g) obj;
                int i14 = WithdrawActivity.f19380f;
                Intrinsics.checkNotNullParameter(divider2, "$this$divider");
                divider2.f36914d = AbstractC4667b.p(13);
                divider2.b(0);
                EnumC4439a enumC4439a = EnumC4439a.f37431c;
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider2.f36912b = enumC4439a;
                break;
            case 7:
                Throwable it5 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                break;
            case 8:
                Purchase it6 = (Purchase) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                break;
            case 9:
                String it7 = (String) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                break;
            case 10:
                Purchase it8 = (Purchase) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                break;
            case 11:
                String it9 = (String) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                break;
            case 12:
                mb.e it10 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it10, "it");
                break;
            case 13:
                mb.e it11 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it11, "it");
                break;
            case 14:
                Throwable it12 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it12, "it");
                break;
            case 15:
                VideoModel it13 = (VideoModel) obj;
                Intrinsics.checkNotNullParameter(it13, "it");
                break;
            case 16:
                VideoModel it14 = (VideoModel) obj;
                Intrinsics.checkNotNullParameter(it14, "it");
                break;
            case 17:
                Throwable it15 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it15, "it");
                Intrinsics.checkNotNullParameter("handleMtg error", "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                break;
            case 18:
                Intrinsics.checkNotNullParameter("handleMtg error", "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                break;
            case 19:
                break;
            case 20:
                int i15 = S3.c.f7265x;
                break;
            case 21:
                int i16 = S3.c.f7265x;
                break;
            case 22:
                int i17 = S3.d.f7270x;
                break;
            case 23:
                int i18 = S3.d.f7270x;
                break;
            case 24:
                C4352a build = (C4352a) obj;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.f36975a.f8951f = Boolean.FALSE;
                break;
            case 25:
                tc.a aVar = (tc.a) obj;
                Intrinsics.checkNotNull(aVar);
                tc.c cVar = aVar.f37695c;
                Intrinsics.checkNotNullExpressionValue(cVar, "getMethod(...)");
                ArrayList arrayList3 = new ArrayList();
                if (cVar.name().equals("GET")) {
                    if ((aVar instanceof tc.d) && (arrayList2 = ((tc.d) aVar).f37697e) != null) {
                        arrayList3.addAll(arrayList2);
                    }
                } else if (cVar.name().equals("POST") && (aVar instanceof tc.b) && (arrayList = ((tc.b) aVar).j) != null) {
                    arrayList3.addAll(arrayList);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
                Y9.e.f8659a.getClass();
                Y9.a aVar2 = Y9.e.f8660b;
                int iD = aVar2.d(0, 100);
                int iD2 = aVar2.d(0, 100);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(iD);
                sb4.append(jCurrentTimeMillis);
                sb4.append(iD2);
                String strF = com.facebook.appevents.i.f(sb4.toString());
                if (strF.length() > 15) {
                    Intrinsics.checkNotNull(strF);
                    strF = strF.substring(0, 12);
                    Intrinsics.checkNotNullExpressionValue(strF, "substring(...)");
                }
                arrayList3.add(new qc.b(MBridgeConstans.APP_KEY, "anzhuo_v1"));
                arrayList3.add(new qc.b("shijianchuo", Long.valueOf(jCurrentTimeMillis)));
                arrayList3.add(new qc.b("suiji_str", strF));
                if (Config.INSTANCE.getSsDebug()) {
                    arrayList3.add(new qc.b("ss_debug", "1"));
                }
                K9.q.n0(arrayList3, new r(new B4.d(i7), z3 ? 1 : 0));
                StringBuilder sb5 = new StringBuilder();
                Iterator it16 = arrayList3.iterator();
                while (it16.hasNext()) {
                    qc.b bVar = (qc.b) it16.next();
                    Object obj2 = bVar.f36527b;
                    Iterator it17 = it16;
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    if (str == null || str.length() != 0) {
                        sb5.append(bVar.f36526a);
                        sb5.append("=");
                        sb5.append(bVar.f36527b);
                        sb5.append("&");
                    }
                    it16 = it17;
                }
                sb5.append("key=!GLB0lb5g3lIVH733m64KBp_r0x7HaDDE!");
                String string = sb5.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                y2.g.a(Z1.a.l("apiSign: sign = ", string));
                tc.a aVarA = aVar.a("anzhuo_v1", MBridgeConstans.APP_KEY).a(Long.valueOf(jCurrentTimeMillis), "shijianchuo").a(strF, "suiji_str");
                String strF2 = com.facebook.appevents.i.f(string);
                Intrinsics.checkNotNullExpressionValue(strF2, "encrtpyMD5(...)");
                String upperCase = strF2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                aVarA.a(upperCase, "qianming");
                if (Config.INSTANCE.getSsDebug()) {
                    aVar.a("1", "ss_debug");
                }
                for (Map.Entry entry : V3.b.a().entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (aVar.f37694b == null) {
                        aVar.f37694b = new C(0);
                    }
                    aVar.f37694b.a(str2, str3);
                }
                break;
            case 26:
                Throwable t10 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(t10, "t");
                y2.g.b(Z1.a.l("rxhttp 请求异常:", t10.getMessage()));
                int iA = W3.d.a(t10);
                if (iA != -2) {
                    if (iA != 2006) {
                        switch (iA) {
                            case 2001:
                            case 2002:
                            case 2003:
                            case 2004:
                                b0 b0Var = b0.f2232a;
                                Intrinsics.checkNotNullParameter("", BidResponsed.KEY_TOKEN);
                                Config.INSTANCE.setAuthToken("");
                                Application applicationA = com.example.shortsky.b.a();
                                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                                Intent intent2 = new Intent(applicationA, (Class<?>) LaunchActivity.class);
                                if (jVarArr.length != 0) {
                                    com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                                }
                                Intrinsics.checkNotNullParameter(intent2, "<this>");
                                intent2.addFlags(32768);
                                com.bumptech.glide.d.f0(intent2);
                                applicationA.startActivity(intent2);
                                break;
                            default:
                                z3 = false;
                                break;
                        }
                    } else {
                        new C1048M(null, com.example.shortsky.common.language.e.a("login_error"), com.example.shortsky.common.language.e.a("confirm"), 0, new e(i9), new e(29), 21).r();
                    }
                }
                break;
            case 27:
                Throwable t11 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(t11, "t");
                if (t11 instanceof rc.b) {
                    String message = t11.getMessage();
                    if (message == null) {
                        message = ((rc.b) t11).getErrorCode();
                    }
                    Intrinsics.checkNotNull(message);
                }
                break;
            case 28:
                t8.f dialog = (t8.f) obj;
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.c();
                AbstractC4667b.c();
                break;
            default:
                t8.f it18 = (t8.f) obj;
                Intrinsics.checkNotNullParameter(it18, "it");
                AbstractC4667b.c();
                break;
        }
        return a3;
        return a3;
    }
}
