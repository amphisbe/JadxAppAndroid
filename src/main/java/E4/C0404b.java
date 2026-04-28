package E4;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import c4.C1040E;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.data.ZiXunInfo;
import com.example.shortsky.model.AdType;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.modules.coin.CoinDetailActivity;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.firefly.FireFlyH5Activity;
import com.example.shortsky.modules.h5.H5Activity;
import com.example.shortsky.modules.hd.HdActivity;
import com.example.shortsky.modules.help.FeedbackDetailsActivity;
import com.example.shortsky.modules.help.FeedbackHistoryActivity;
import com.example.shortsky.modules.help.HelpCenterActivity;
import com.example.shortsky.modules.invite.InviteFriendsActivity;
import com.example.shortsky.modules.main.MainActivity;
import com.example.shortsky.modules.mine.PlayListActivity;
import com.example.shortsky.modules.settings.SettingsActivity;
import com.example.shortsky.modules.vip.BuyVipActivity;
import com.google.android.gms.common.Scopes;
import com.hjq.toast.Toaster;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import d.AbstractActivityC3295p;
import i4.C3677h;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import n4.C4019d;
import n7.C4040b;
import n7.C4041c;
import r6.C4350b;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: E4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0404b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0404b f2230a = new C0404b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f2231b = "";

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(t8.f r8, java.lang.String r9, P9.c r10) {
        /*
            r0 = 0
            r1 = 1
            boolean r2 = r10 instanceof E4.C0426y
            if (r2 == 0) goto L15
            r2 = r10
            E4.y r2 = (E4.C0426y) r2
            int r3 = r2.f2333c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f2333c = r3
            goto L1a
        L15:
            E4.y r2 = new E4.y
            r2.<init>(r10)
        L1a:
            java.lang.Object r10 = r2.f2332b
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f2333c
            if (r4 == 0) goto L32
            if (r4 != r1) goto L2a
            t8.f r8 = r2.f2331a
            I4.d.u(r10)
            goto L95
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            I4.d.u(r10)
            J9.j r10 = new J9.j
            java.lang.String r4 = "scene"
            r10.<init>(r4, r9)
            java.util.Map r9 = K9.F.B(r10)
            K9.w r10 = K9.w.f4882a
            nc.a r4 = V3.b.b()
            W3.c r5 = W3.c.f8090a
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.String r7 = "/v1.scoreRace/grasp"
            tc.f r9 = w1.AbstractC4549a.l(r7, r6, r1, r4, r9)
            java.lang.String r4 = ""
            java.lang.Class<com.example.shortsky.data.ScoreRaceGraspData> r6 = com.example.shortsky.data.ScoreRaceGraspData.class
            java.lang.String r7 = "type"
            java.lang.reflect.Type r10 = com.applovin.impl.N.p(r9, r4, r10, r6, r7)
            java.lang.reflect.Type r4 = wc.d.c(r10)
            if (r4 != 0) goto L61
            r4 = r10
        L61:
            V3.a r6 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
            java.lang.reflect.Type[] r7 = new java.lang.reflect.Type[r1]
            r7[r0] = r4
            r6.<init>(r7)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r10)
            if (r10 == 0) goto L74
            goto L7b
        L74:
            pa.c r10 = new pa.c
            r4 = 6
            r10.<init>(r6, r4)
            r6 = r10
        L7b:
            Za.J r9 = P4.f.J(r9, r6)
            r6 = 2
            h1.c r9 = M4.l.z(r9, r6)
            W3.b r10 = new W3.b
            r10.<init>(r1, r5)
            r2.f2331a = r8
            r2.f2333c = r1
            java.lang.Object r10 = M4.l.J(r9, r10, r2)
            if (r10 != r3) goto L95
            goto Lb5
        L95:
            com.example.shortsky.data.ScoreRaceGraspData r10 = (com.example.shortsky.data.ScoreRaceGraspData) r10
            if (r10 == 0) goto Lad
            x4.i r9 = new x4.i
            int r2 = r10.getCoin()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r9.<init>(r2)
            r9.q()
            r8.c()
            goto Lae
        Lad:
            r10 = 0
        Lae:
            if (r10 == 0) goto Lb1
            r0 = r1
        Lb1:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        Lb5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.C0404b.a(t8.f, java.lang.String, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(d.AbstractActivityC3295p r15, com.example.shortsky.data.JinbiInfoData r16, t8.f r17, W9.a r18, P9.c r19) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.C0404b.b(d.p, com.example.shortsky.data.JinbiInfoData, t8.f, W9.a, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(java.lang.String r4, W9.l r5, P9.c r6) {
        /*
            boolean r0 = r6 instanceof E4.A
            if (r0 == 0) goto L13
            r0 = r6
            E4.A r0 = (E4.A) r0
            int r1 = r0.f2135c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2135c = r1
            goto L18
        L13:
            E4.A r0 = new E4.A
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f2134b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f2135c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.String r4 = r0.f2133a
            I4.d.u(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            I4.d.u(r6)
            r0.f2133a = r4
            r0.f2135c = r3
            java.lang.Object r6 = r5.invoke(r0)
            if (r6 != r1) goto L3f
            goto L4d
        L3f:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 == 0) goto L49
            java.lang.String r4 = ""
        L49:
            E4.C0404b.f2231b = r4
            J9.A r1 = J9.A.f4453a
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.C0404b.c(java.lang.String, W9.l, P9.c):java.lang.Object");
    }

    public static String d(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return "shortsky://" + host;
    }

    public static String e(Date date, int i7) {
        if ((i7 & 1) != 0) {
            date = new Date();
        }
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter("yyyy-MM-dd", "format");
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static Map f(long j) {
        Intrinsics.checkNotNullParameter("%02d", "format");
        long j9 = 3600;
        long j10 = j / j9;
        long j11 = 60;
        long j12 = (j % j9) / j11;
        long j13 = j % j11;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return K9.F.C(new J9.j("hours", com.applovin.impl.N.m("%02d", "format(...)", 1, new Object[]{Long.valueOf(j10)})), new J9.j("minutes", com.applovin.impl.N.m("%02d", "format(...)", 1, new Object[]{Long.valueOf(j12)})), new J9.j("seconds", com.applovin.impl.N.m("%02d", "format(...)", 1, new Object[]{Long.valueOf(j13)})));
    }

    public static void g(AbstractActivityC3295p activity, RewardTaskModel model) {
        String url;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Map<String, String> peiZhi = model.getPeiZhi();
        if (peiZhi == null || (url = peiZhi.get("url")) == null) {
            url = "";
        }
        Map<String, String> peiZhi2 = model.getPeiZhi();
        int i7 = (peiZhi2 == null || (str2 = peiZhi2.get("seconds")) == null) ? 30 : Integer.parseInt(str2);
        Map<String, String> peiZhi3 = model.getPeiZhi();
        int i9 = (peiZhi3 == null || (str = peiZhi3.get("click_count")) == null) ? 4 : Integer.parseInt(str);
        C4019d c4019d = HdActivity.f19303w;
        String tid = model.getTid();
        String coin = model.getReward();
        A4.f callback = new A4.f(activity, 2);
        c4019d.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tid, "tid");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(coin, "coin");
        Intrinsics.checkNotNullParameter(callback, "callback");
        P3.c cVar = activity instanceof P3.c ? (P3.c) activity : null;
        if (cVar != null) {
            J9.j[] jVarArr = {new J9.j("url", url), new J9.j(ScarConstants.TOKEN_ID_KEY, tid), new J9.j("time", Integer.valueOf(i7)), new J9.j("clickNum", Integer.valueOf(i9)), new J9.j("coin", coin)};
            P3.b bVar = new P3.b(callback, 0);
            J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(jVarArr, 5);
            Intent intent = new Intent(cVar, (Class<?>) HdActivity.class);
            if (jVarArr2.length != 0) {
                com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
            }
            cVar.r(intent, bVar);
        }
    }

    public static void i(AbstractActivityC3295p activity, t8.f popupView, JinbiInfoData jinbiXinxi, String str, W9.a aVar) {
        ZiXunInfo ziXunInfo;
        int i7 = 1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(popupView, "popupView");
        Intrinsics.checkNotNullParameter(jinbiXinxi, "jinbiXinxi");
        int i9 = AbstractC0425x.f2330a[jinbiXinxi.tcType().ordinal()];
        N9.d dVar = null;
        if (i9 != 1) {
            if (i9 == 2 && (ziXunInfo = jinbiXinxi.getZiXunInfo()) != null) {
                String url = ziXunInfo.getUrl();
                String taskId = ziXunInfo.getTaskId();
                E onComplete = new E(jinbiXinxi, popupView, aVar, null);
                C3677h onStateRefresh = new C3677h(i7);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(taskId, "taskId");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter("double_reward", "type");
                Intrinsics.checkNotNullParameter(onStateRefresh, "onStateRefresh");
                Intrinsics.checkNotNullParameter(onComplete, "onComplete");
                com.facebook.appevents.g.w(activity, new M(taskId, onComplete, activity, url, "double_reward", onStateRefresh, null));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
            com.facebook.appevents.g.x(popupView, new D(jinbiXinxi, popupView, aVar, dVar, 0));
            return;
        }
        Context context = popupView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity2 = (Activity) context;
        String position = str == null ? "task_video_2x" : str;
        com.facebook.applinks.a aVar2 = new com.facebook.applinks.a(6, popupView, jinbiXinxi, aVar);
        Intrinsics.checkNotNullParameter(activity2, "activity");
        Intrinsics.checkNotNullParameter(position, "position");
        boolean z3 = M3.c.f5634a;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        Intrinsics.checkNotNullParameter(position, "position");
        M3.c.b(0, aVar2, activity2, position);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void j(Context context, String tiaozhuan, Map map) {
        String url;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tiaozhuan, "tiaozhuan");
        String host = Uri.parse(tiaozhuan).getHost();
        if (host != null) {
            switch (host.hashCode()) {
                case -2123572796:
                    if (host.equals("viprecharge")) {
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(context, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (!(context instanceof Activity)) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        context.startActivity(intent);
                        return;
                    }
                    break;
                case -1268767050:
                    if (host.equals("foryou")) {
                        n(context);
                        MainActivity.f19344f.getClass();
                        MainActivity.f19346h = 1;
                        LiveEventBus.get("jump_page_index").post(1);
                        return;
                    }
                    break;
                case -1263171382:
                    if (host.equals("openweb")) {
                        if (map == null || (url = (String) map.get("url")) == null) {
                            return;
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(url, "url");
                        try {
                            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                            return;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                    break;
                case -1183699191:
                    if (host.equals("invite")) {
                        int i7 = InviteFriendsActivity.f19335e;
                        J4.i.t(context);
                        return;
                    }
                    break;
                case -934326481:
                    if (host.equals("reward")) {
                        n(context);
                        MainActivity.f19344f.getClass();
                        MainActivity.f19346h = 2;
                        LiveEventBus.get("jump_page_index").post(2);
                        LiveEventBus.get("jump_invite_page_index").post(1);
                        return;
                    }
                    break;
                case -849452419:
                    if (host.equals("firefly")) {
                        if (map != null) {
                            String url2 = (String) map.get("url");
                            String group = (String) map.get("taskGroup");
                            if (url2 == null || url2.length() == 0 || group == null || group.length() == 0) {
                                return;
                            }
                            FireFlyH5Activity.f19284h.getClass();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(url2, "url");
                            Intrinsics.checkNotNullParameter(group, "group");
                            J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("url", url2), new J9.j(IPortraitService.TYPE_GROUP_PORTRAITS, group)}, 2);
                            Intent intent2 = new Intent(context, (Class<?>) FireFlyH5Activity.class);
                            if (jVarArr2.length != 0) {
                                com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                            }
                            if (!(context instanceof Activity)) {
                                com.bumptech.glide.d.f0(intent2);
                            }
                            context.startActivity(intent2);
                            return;
                        }
                        return;
                    }
                    break;
                case -309425751:
                    if (host.equals(Scopes.PROFILE)) {
                        n(context);
                        MainActivity.f19344f.getClass();
                        MainActivity.f19346h = 4;
                        LiveEventBus.get("jump_page_index").post(4);
                        return;
                    }
                    break;
                case -201281543:
                    if (host.equals("mefollowing")) {
                        PlayListActivity.f19349f.getClass();
                        C4040b.d(context, 0);
                        return;
                    }
                    break;
                case -180319210:
                    if (host.equals("feedbackdetail")) {
                        if (map == null || (str = (String) map.get("feedbackId")) == null) {
                            return;
                        }
                        C4041c c4041c = FeedbackDetailsActivity.f19322e;
                        int i9 = Integer.parseInt(str);
                        c4041c.getClass();
                        C4041c.m(context, i9);
                        return;
                    }
                    break;
                case 3198785:
                    if (host.equals("help")) {
                        J9.j[] jVarArr3 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent3 = new Intent(context, (Class<?>) HelpCenterActivity.class);
                        if (jVarArr3.length != 0) {
                            com.bumptech.glide.d.A0(intent3, (J9.j[]) Arrays.copyOf(jVarArr3, jVarArr3.length));
                        }
                        if (!(context instanceof Activity)) {
                            com.bumptech.glide.d.f0(intent3);
                        }
                        context.startActivity(intent3);
                        return;
                    }
                    break;
                case 3208415:
                    if (host.equals("home")) {
                        n(context);
                        MainActivity.f19344f.getClass();
                        MainActivity.f19346h = 0;
                        LiveEventBus.get("jump_page_index").post(0);
                        return;
                    }
                    break;
                case 745658461:
                    if (host.equals("openappweb")) {
                        if (map == null || (str2 = (String) map.get("url")) == null) {
                            return;
                        }
                        H5Activity.f19297h.getClass();
                        C4350b.w(context, str2, "");
                        return;
                    }
                    break;
                case 1341451921:
                    if (host.equals("coindetails")) {
                        J9.j[] jVarArr4 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent4 = new Intent(context, (Class<?>) CoinDetailActivity.class);
                        if (jVarArr4.length != 0) {
                            com.bumptech.glide.d.A0(intent4, (J9.j[]) Arrays.copyOf(jVarArr4, jVarArr4.length));
                        }
                        if (!(context instanceof Activity)) {
                            com.bumptech.glide.d.f0(intent4);
                        }
                        context.startActivity(intent4);
                        return;
                    }
                    break;
                case 1434631203:
                    if (host.equals("settings")) {
                        J9.j[] jVarArr5 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent5 = new Intent(context, (Class<?>) SettingsActivity.class);
                        if (jVarArr5.length != 0) {
                            com.bumptech.glide.d.A0(intent5, (J9.j[]) Arrays.copyOf(jVarArr5, jVarArr5.length));
                        }
                        if (!(context instanceof Activity)) {
                            com.bumptech.glide.d.f0(intent5);
                        }
                        context.startActivity(intent5);
                        return;
                    }
                    break;
                case 1879585731:
                    if (host.equals("playpage")) {
                        if (map == null || (str3 = (String) map.get("playletId")) == null) {
                            return;
                        }
                        Z5.e.z(DramaPlayActivity.f19263w, context, Long.parseLong(str3), 0, false, 0, 28);
                        return;
                    }
                    break;
                case 1994055965:
                    if (host.equals("mefeedback")) {
                        J9.j[] jVarArr6 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent6 = new Intent(context, (Class<?>) FeedbackHistoryActivity.class);
                        if (jVarArr6.length != 0) {
                            com.bumptech.glide.d.A0(intent6, (J9.j[]) Arrays.copyOf(jVarArr6, jVarArr6.length));
                        }
                        if (!(context instanceof Activity)) {
                            com.bumptech.glide.d.f0(intent6);
                        }
                        context.startActivity(intent6);
                        return;
                    }
                    break;
            }
        }
        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("set_upgrade_must"));
    }

    public static void k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        j(context, d("foryou"), null);
    }

    public static void l() {
        Activity context = AbstractC4667b.i();
        String uri = "market://details?id=" + context.getPackageName();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(uri));
            intent.setPackage("com.android.vending");
            intent.addFlags(com.ss.ttm.player.C.ENCODING_PCM_MU_LAW);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void m(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        j(context, d("reward"), null);
    }

    public static void n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AbstractC4667b.i() instanceof MainActivity) {
            return;
        }
        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        Intrinsics.checkNotNullParameter(intent, "<this>");
        intent.addFlags(67108864);
        Intrinsics.checkNotNullParameter(intent, "<this>");
        intent.addFlags(com.ss.ttm.player.C.ENCODING_PCM_A_LAW);
        context.startActivity(intent);
    }

    public static AnimatorSet o(View view, float f5, long j, int i7, int i9) {
        Lifecycle lifecycle;
        if ((i9 & 2) != 0) {
            f5 = 1.1f;
        }
        if ((i9 & 4) != 0) {
            j = 800;
        }
        if ((i9 & 8) != 0) {
            i7 = -1;
        }
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, f5, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, f5, 1.0f);
        objectAnimatorOfFloat.setRepeatCount(i7);
        objectAnimatorOfFloat2.setRepeatCount(i7);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.setDuration(j);
        animatorSet.setStartDelay(0L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        LifecycleOwner lifecycleOwner = androidx.view.View.get(view);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new C0403a(lifecycle, view, animatorSet));
        }
        return animatorSet;
    }

    public static String p(long j, boolean z3) {
        long j9 = j / 60;
        long j10 = j9 / 60;
        long j11 = j % 60;
        long j12 = j9 % 60;
        if (j10 != 0 || z3) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            return com.applovin.impl.N.m("%02d:%02d:%02d", "format(...)", 3, new Object[]{Long.valueOf(j10), Long.valueOf(j12), Long.valueOf(j11)});
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        return com.applovin.impl.N.m("%02d:%02d", "format(...)", 2, new Object[]{Long.valueOf(j12), Long.valueOf(j11)});
    }

    public static void q(AbstractActivityC3295p activity, JinbiInfoData jinbiXinxi, String str, W9.l lVar, int i7) {
        String title = com.example.shortsky.common.language.e.a("receiving_title");
        W9.a aVar = null;
        String str2 = (i7 & 8) != 0 ? null : str;
        W9.l lVar2 = (i7 & 32) != 0 ? null : lVar;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(jinbiXinxi, "jinbiXinxi");
        Intrinsics.checkNotNullParameter(title, "title");
        if (jinbiXinxi.getFanbeiX() <= 0) {
            new C1040E(activity, title, null, com.example.shortsky.common.language.e.c("pop_receiving_tips", new J9.j(MetricsSQLiteCacheKt.METRICS_PARAMS, jinbiXinxi.getJinbiYue())), jinbiXinxi.getJinbi(), Integer.valueOf(jinbiXinxi.getVipDays()), null, null, null, lVar2, 964).q();
            return;
        }
        int i9 = AbstractC0425x.f2330a[jinbiXinxi.tcType().ordinal()];
        if (i9 == 1) {
            new C1040E(activity, title, null, com.example.shortsky.common.language.e.c("pop_receiving_tips", new J9.j(MetricsSQLiteCacheKt.METRICS_PARAMS, jinbiXinxi.getJinbiYue())), jinbiXinxi.getJinbi(), null, AdType.DOUBLE, com.example.shortsky.common.language.e.c("button_task_firefy", new J9.j(MetricsSQLiteCacheKt.METRICS_PARAMS, jinbiXinxi.getJinbi())), new C0422u(activity, jinbiXinxi, str2, aVar, 2), lVar2, 548).q();
        } else {
            if (i9 != 2) {
                return;
            }
            new C1040E(activity, null, null, com.example.shortsky.common.language.e.a("pop_firefy_tips"), jinbiXinxi.getJinbi(), null, AdType.INFO, com.example.shortsky.common.language.e.c("button_task_firefy", new J9.j(MetricsSQLiteCacheKt.METRICS_PARAMS, jinbiXinxi.getJinbi())), new C0422u(activity, jinbiXinxi, str2, aVar, 3), lVar2, 550).q();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(java.lang.String r17, P9.c r18) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.C0404b.h(java.lang.String, P9.c):java.lang.Object");
    }
}
