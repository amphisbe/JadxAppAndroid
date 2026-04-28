package Z5;

import E4.l0;
import F0.C0470q;
import K9.C;
import Pb.W;
import Pb.X;
import R0.B;
import R0.E;
import aa.C0709e;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import ba.InterfaceC0999d;
import c4.C1040E;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytertc.volcbaselog.VolcBaseLogNative;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.facebook.C3014k;
import com.facebook.I;
import com.facebook.InterfaceC2989e;
import com.facebook.internal.K;
import com.facebook.internal.L;
import com.google.firebase.components.ComponentRegistrar;
import com.hjq.toast.Toaster;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.utils.TTVideoEngineLogListener;
import h0.AbstractC3574m;
import h0.C3571j;
import h0.C3575n;
import h0.InterfaceC3563b;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.InterfaceC3900y;
import m.MenuC3888m;
import ob.AbstractC4133C;
import org.json.JSONArray;
import org.json.JSONObject;
import p6.C4213b;
import s4.C4410a;

/* JADX INFO: loaded from: classes3.dex */
public class e implements B1.c, N3.a, TTVideoEngineLogListener, E6.a, Y2.a, K2.o, Q2.e, R0.p, c7.m, InterfaceC2989e, K, KwaiInitCallback, InterfaceC3563b, h7.d, InterfaceC3900y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8767a;

    public /* synthetic */ e(int i7) {
        this.f8767a = i7;
    }

    public static void B() {
        File[] fileArrListFiles;
        if (L.B()) {
            return;
        }
        File fileA0 = Yb.d.a0();
        if (fileA0 == null) {
            fileArrListFiles = new File[0];
        } else {
            fileArrListFiles = fileA0.listFiles(new B6.b(2));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            arrayList.add(U8.b.z(file));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((V4.d) obj).a()) {
                arrayList2.add(obj);
            }
        }
        List listY0 = K9.t.Y0(new B6.a(9), arrayList2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = S3.b.O(0, Math.min(listY0.size(), 5)).iterator();
        while (((C0709e) it).f9131c) {
            jSONArray.put(listY0.get(((C) it).nextInt()));
        }
        Yb.d.k0("crash_reports", jSONArray, new W4.b(listY0, 1));
    }

    public static void C(Context context, String str, String reward, String yue, C4410a c4410a, int i7) {
        int i9 = C1040E.f12023J;
        String title = (i7 & 2) != 0 ? com.example.shortsky.common.language.e.a("receiving_title") : str;
        C4410a c4410a2 = (i7 & 32) != 0 ? null : c4410a;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(yue, "yue");
        new C1040E(context, title, null, com.example.shortsky.common.language.e.c("pop_receiving_tips", new J9.j(MetricsSQLiteCacheKt.METRICS_PARAMS, yue)), reward, null, null, null, null, c4410a2, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_TEXTURE_RENDER_NO_RENDER_CHECK).q();
    }

    public static final X b(X x3) {
        if ((x3 != null ? x3.f6534g : null) == null) {
            return x3;
        }
        W wK = x3.k();
        wK.f6523g = null;
        return wK.a();
    }

    public static boolean y(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static void z(e eVar, Context context, long j, int i7, boolean z3, int i9, int i10) {
        if ((i10 & 4) != 0) {
            i7 = 1;
        }
        if ((i10 & 8) != 0) {
            z3 = false;
        }
        if ((i10 & 16) != 0) {
            i9 = 0;
        }
        eVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (i7 == 1) {
            l0 l0Var = l0.f2293a;
            i7 = l0.d(j).getIndex();
        }
        Adjust.trackEvent(new AdjustEvent("xewvnw"));
        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("shortPlayId", Long.valueOf(j)), new J9.j("startIndex", Integer.valueOf(i7)), new J9.j("isTg", Boolean.valueOf(z3)), new J9.j("startTime", Integer.valueOf(i9))}, 4);
        Intent intent = new Intent(context, (Class<?>) DramaPlayActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        if (!(context instanceof Activity)) {
            com.bumptech.glide.d.f0(intent);
        }
        context.startActivity(intent);
    }

    public List A(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C4213b c4213b : componentRegistrar.getComponents()) {
            String str = c4213b.f36044a;
            if (str != null) {
                C0470q c0470q = new C0470q(13, str, c4213b);
                c4213b = new C4213b(str, c4213b.f36045b, c4213b.f36046c, c4213b.f36047d, c4213b.f36048e, c0470q, c4213b.f36050g);
            }
            arrayList.add(c4213b);
        }
        return arrayList;
    }

    @Override // m.InterfaceC3900y
    public void a(MenuC3888m menuC3888m, boolean z3) {
    }

    @Override // B1.c
    public void c(int i7, Serializable serializable) {
        String str;
        switch (i7) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i7 == 6 || i7 == 7 || i7 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // com.ss.ttvideoengine.utils.TTVideoEngineLogListener
    public void consoleLog(String str) {
        VolcBaseLogNative.writeLogContent(D8.b.f1513b, 1, str);
    }

    @Override // c7.m
    public Object construct() {
        switch (this.f8767a) {
            case 18:
                return new ArrayList();
            default:
                return new c7.l(true);
        }
    }

    @Override // Y2.a
    public Object create() {
        try {
            return new F2.g(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.facebook.InterfaceC2989e
    public String d() {
        return "fb_extend_sso_token";
    }

    @Override // B1.c
    public void e() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // R0.p
    public void endTracks() {
        throw new UnsupportedOperationException();
    }

    @Override // N3.a
    public void f(AdInfoModel ad) {
        switch (this.f8767a) {
            case 2:
                com.bumptech.glide.d.n0(ad);
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ad.setZhanshi(true);
                com.facebook.appevents.n.f19532d = System.currentTimeMillis();
                break;
        }
    }

    @Override // m.InterfaceC3900y
    public boolean g(MenuC3888m menuC3888m) {
        return false;
    }

    @Override // R0.p
    public void h(B b8) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    @Override // h7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k7.C3783b i(java.lang.String r20, int r21, java.util.EnumMap r22) {
        /*
            Method dump skipped, instruction units count: 1109
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z5.e.i(java.lang.String, int, java.util.EnumMap):k7.b");
    }

    @Override // h0.InterfaceC3563b
    public C3575n j(AbstractC3574m abstractC3574m, int i7, ReferenceQueue referenceQueue) {
        return new C3571j(abstractC3574m, i7, referenceQueue).f32510a;
    }

    @Override // com.facebook.internal.K
    public void k(JSONObject jSONObject) {
        String strOptString = jSONObject == null ? null : jSONObject.optString("id");
        if (strOptString == null) {
            Log.w("I", "No user ID returned on Me request");
            return;
        }
        String strOptString2 = jSONObject.optString("link");
        String strOptString3 = jSONObject.optString("profile_picture", null);
        C3014k.f19779f.u().a(new I(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), strOptString2 != null ? Uri.parse(strOptString2) : null, strOptString3 != null ? Uri.parse(strOptString3) : null), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    @Override // E6.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.StackTraceElement[] l(java.lang.StackTraceElement[] r15) {
        /*
            r14 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            int r1 = r15.length
            java.lang.StackTraceElement[] r1 = new java.lang.StackTraceElement[r1]
            r2 = 1
            r3 = 0
            r6 = r2
            r4 = r3
            r5 = r4
        Ld:
            int r7 = r15.length
            if (r4 >= r7) goto L61
            r7 = r15[r4]
            java.lang.Object r8 = r0.get(r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 == 0) goto L4f
            int r9 = r8.intValue()
            int r10 = r4 - r9
            int r11 = r4 + r10
            int r12 = r15.length
            if (r11 <= r12) goto L26
            goto L4f
        L26:
            r11 = r3
        L27:
            if (r11 >= r10) goto L3b
            int r12 = r9 + r11
            r12 = r15[r12]
            int r13 = r4 + r11
            r13 = r15[r13]
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L38
            goto L4f
        L38:
            int r11 = r11 + 1
            goto L27
        L3b:
            int r8 = r8.intValue()
            int r8 = r4 - r8
            r9 = 10
            if (r6 >= r9) goto L4b
            java.lang.System.arraycopy(r15, r4, r1, r5, r8)
            int r5 = r5 + r8
            int r6 = r6 + 1
        L4b:
            int r8 = r8 + (-1)
            int r8 = r8 + r4
            goto L57
        L4f:
            r6 = r15[r4]
            r1[r5] = r6
            int r5 = r5 + 1
            r6 = r2
            r8 = r4
        L57:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.put(r7, r4)
            int r4 = r8 + 1
            goto Ld
        L61:
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r5]
            java.lang.System.arraycopy(r1, r3, r0, r3, r5)
            int r1 = r15.length
            if (r5 >= r1) goto L6a
            return r0
        L6a:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: Z5.e.l(java.lang.StackTraceElement[]):java.lang.StackTraceElement[]");
    }

    @Override // K2.o
    public void m() {
    }

    @Override // com.facebook.internal.K
    public void n(com.facebook.p pVar) {
        Log.e("I", Intrinsics.stringPlus("Got unexpected exception: ", pVar));
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        switch (this.f8767a) {
            case 2:
                com.bumptech.glide.d.i0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.i0(adInfoModel);
                break;
        }
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onFail(int i7, String str) {
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onSuccess() {
    }

    @Override // com.facebook.InterfaceC2989e
    public String p() {
        return "oauth/access_token";
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String error) {
        switch (this.f8767a) {
            case 2:
                com.bumptech.glide.d.k0(adInfoModel, error);
                break;
            default:
                Intrinsics.checkNotNullParameter(error, "error");
                String msg = "AdOpenTool onAdError: 开屏广告展示失败 " + adInfoModel + " - " + error;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                com.facebook.appevents.n.q();
                break;
        }
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        switch (this.f8767a) {
            case 2:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
        }
    }

    @Override // K2.o
    public void s(E2.a aVar, Bitmap bitmap) {
    }

    @Override // N3.a
    public void t(AdInfoModel ad) {
        switch (this.f8767a) {
            case 2:
                Intrinsics.checkNotNullParameter(ad, "ad");
                Toaster.show((CharSequence) "关闭");
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ad.setWancheng(true);
                Intrinsics.checkNotNullParameter(ad, "model");
                Intrinsics.checkNotNullParameter(" ", "errMsg");
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(ad, 8, " ", null), 3);
                com.facebook.appevents.n.q();
                break;
        }
    }

    @Override // R0.p
    public E track(int i7, int i9) {
        throw new UnsupportedOperationException();
    }

    public void u(InterfaceC0999d kClass, List typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        switch (this.f8767a) {
            case 2:
                com.bumptech.glide.d.m0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.m0(adInfoModel);
                break;
        }
    }

    @Override // N3.a
    public void w(AdInfoModel ad) {
        switch (this.f8767a) {
            case 2:
                com.bumptech.glide.d.g0(ad);
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ad.setClick(true);
                break;
        }
    }

    public int x(int i7) {
        return i7 == 7 ? 6 : 3;
    }
}
