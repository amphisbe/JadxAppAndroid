package E4;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import androidx.view.MutableLiveData;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.example.shortsky.Config;
import com.example.shortsky.data.LoginGuestData;
import com.example.shortsky.data.UserData;
import com.example.shortsky.data.Yue;
import com.example.shortsky.modules.login.LoginActivity;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import vb.C4545e;
import vb.ExecutorC4544d;
import w2.AbstractC4550a;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f2232a = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static UserData f2233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MutableLiveData f2234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MutableLiveData f2235d;

    static {
        UserData userData = new UserData(0, null, null, null, null, 0, null, 0, false, null, null, null, 0, 0, null, 0, 0, null, false, false, null, null, null, null, 0, 0, 0, 0, 0, 536870911, null);
        f2233b = userData;
        MutableLiveData mutableLiveData = new MutableLiveData(userData);
        f2234c = mutableLiveData;
        f2235d = mutableLiveData;
    }

    public static Object e(P9.c cVar) {
        C4545e c4545e = ob.M.f35587a;
        return AbstractC4133C.G(ExecutorC4544d.f38378a, new U(2, null), cVar);
    }

    public static String f() {
        return String.valueOf(f2233b.getId());
    }

    public static Yue g() {
        Yue yue = f2233b.getYue();
        return yue == null ? new Yue(null, null, null, null, null, 31, null) : yue;
    }

    public static boolean j() {
        return f2233b.isGuest() == 1;
    }

    public static boolean k() {
        if (f2233b.isWhite() != 1) {
            Config config = Config.INSTANCE;
            if (config.getVpnEmulatorRule().getEmulator() && com.facebook.appevents.n.p(com.example.shortsky.b.a())) {
                return true;
            }
            if (config.getVpnEmulatorRule().getVpn() && AbstractC4550a.x(com.example.shortsky.b.a())) {
                return true;
            }
        }
        return false;
    }

    public static boolean l() {
        return Config.INSTANCE.getAuthToken().length() > 0;
    }

    public static boolean m() {
        return n() && f2233b.getVip().isSub() == 1;
    }

    public static boolean n() {
        return f2233b.getVip().getExpireTime() > System.currentTimeMillis() / ((long) 1000) && f2233b.getVip().isVip() == 1;
    }

    public static void p(W9.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Activity context = AbstractC4667b.i();
        if (context != null) {
            if (!j()) {
                block.invoke();
                return;
            }
            LoginActivity.f19343d.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("checkNewcomerReward", true)}, 1);
            Intent intent = new Intent(context, (Class<?>) LoginActivity.class);
            if (jVarArr.length != 0) {
                com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
            }
            context.startActivity(intent);
        }
    }

    public static void q(UserData newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Config.INSTANCE.setUserData(newUser);
        f2233b = newUser;
        f2234c.setValue(newUser);
        y2.g.a("保存用户信息 " + newUser);
    }

    public static void r(LoginGuestData loginGuestData) {
        UserData userData = f2233b;
        q(userData.copy((536870879 & 1) != 0 ? userData.channelId : 0, (536870879 & 2) != 0 ? userData.client : null, (536870879 & 4) != 0 ? userData.country : null, (536870879 & 8) != 0 ? userData.createDate : null, (536870879 & 16) != 0 ? userData.createTime : null, (536870879 & 32) != 0 ? userData.id : loginGuestData.getYonghuId(), (536870879 & 64) != 0 ? userData.img : null, (536870879 & 128) != 0 ? userData.isGuest : 0, (536870879 & 256) != 0 ? userData.isNew : false, (536870879 & 512) != 0 ? userData.lang : null, (536870879 & 1024) != 0 ? userData.loginType : null, (536870879 & 2048) != 0 ? userData.name : null, (536870879 & 4096) != 0 ? userData.parentId : 0, (536870879 & 8192) != 0 ? userData.status : 0, (536870879 & 16384) != 0 ? userData.tz : null, (536870879 & 32768) != 0 ? userData.inviteQuality : 0, (536870879 & 65536) != 0 ? userData.tzoffset : 0, (536870879 & 131072) != 0 ? userData.createLocalDate : null, (536870879 & 262144) != 0 ? userData.facebookState : false, (536870879 & 524288) != 0 ? userData.googleState : false, (536870879 & 1048576) != 0 ? userData.email : null, (536870879 & 2097152) != 0 ? userData.yue : null, (536870879 & 4194304) != 0 ? userData.vip : null, (536870879 & 8388608) != 0 ? userData.signData : null, (536870879 & 16777216) != 0 ? userData.reReg : 0, (536870879 & 33554432) != 0 ? userData.isWhite : 0, (536870879 & 67108864) != 0 ? userData.isKol : 0, (536870879 & 134217728) != 0 ? userData.channelBindType : 0, (536870879 & com.ss.ttm.player.C.ENCODING_PCM_MU_LAW) != 0 ? userData.showTx : 0));
        String token = loginGuestData.getPingju();
        Intrinsics.checkNotNullParameter(token, "token");
        Config.INSTANCE.setAuthToken(token);
        Application context = com.example.shortsky.b.a();
        String uid = String.valueOf(loginGuestData.getYonghuId());
        String pinju = loginGuestData.getPingju();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(pinju, "pinju");
        AppLovinSdkSettings settings = AppLovinSdk.getInstance(context).getSettings();
        settings.setUserIdentifier(uid);
        settings.setExtraParameter("pinju", pinju);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r10, java.lang.String r11, P9.c r12) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b0.a(java.lang.String, java.lang.String, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r10, P9.c r11) {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r11 instanceof E4.P
            if (r2 == 0) goto L15
            r2 = r11
            E4.P r2 = (E4.P) r2
            int r3 = r2.f2200d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f2200d = r3
            goto L1a
        L15:
            E4.P r2 = new E4.P
            r2.<init>(r9, r11)
        L1a:
            java.lang.Object r11 = r2.f2198b
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f2200d
            r5 = 2
            if (r4 == 0) goto L3a
            if (r4 == r1) goto L36
            if (r4 != r5) goto L2e
            java.lang.Object r10 = r2.f2197a
            I4.d.u(r11)
            goto La9
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            I4.d.u(r11)
            goto L9b
        L3a:
            I4.d.u(r11)
            J9.j r11 = new J9.j
            java.lang.String r4 = "invite_id"
            r11.<init>(r4, r10)
            java.util.Map r10 = K9.F.B(r11)
            K9.w r11 = K9.w.f4882a
            nc.a r4 = V3.b.b()
            W3.c r6 = W3.c.f8090a
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.String r8 = "/mobile.user/bind_invite"
            tc.f r10 = w1.AbstractC4549a.l(r8, r7, r1, r4, r10)
            java.lang.String r4 = ""
            java.lang.Class<java.lang.Object> r7 = java.lang.Object.class
            java.lang.String r8 = "type"
            java.lang.reflect.Type r11 = com.applovin.impl.N.p(r10, r4, r11, r7, r8)
            java.lang.reflect.Type r4 = wc.d.c(r11)
            if (r4 != 0) goto L69
            r4 = r11
        L69:
            V3.a r7 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r8)
            java.lang.reflect.Type[] r8 = new java.lang.reflect.Type[r1]
            r8[r0] = r4
            r7.<init>(r8)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r11)
            if (r11 == 0) goto L7c
            goto L83
        L7c:
            pa.c r11 = new pa.c
            r4 = 6
            r11.<init>(r7, r4)
            r7 = r11
        L83:
            Za.J r10 = P4.f.J(r10, r7)
            r7 = 2
            h1.c r10 = M4.l.z(r10, r7)
            W3.b r11 = new W3.b
            r11.<init>(r1, r6)
            r2.f2200d = r1
            java.lang.Object r11 = M4.l.J(r10, r11, r2)
            if (r11 != r3) goto L9b
            return r3
        L9b:
            E4.b0 r10 = E4.b0.f2232a
            r2.f2197a = r11
            r2.f2200d = r5
            java.lang.Object r10 = r10.s(r2)
            if (r10 != r3) goto La8
            return r3
        La8:
            r10 = r11
        La9:
            if (r10 == 0) goto Lac
            r0 = r1
        Lac:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b0.b(java.lang.String, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(P9.c r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r11 instanceof E4.Q
            if (r2 == 0) goto L15
            r2 = r11
            E4.Q r2 = (E4.Q) r2
            int r3 = r2.f2203c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f2203c = r3
            goto L1a
        L15:
            E4.Q r2 = new E4.Q
            r2.<init>(r10, r11)
        L1a:
            java.lang.Object r11 = r2.f2201a
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f2203c
            if (r4 == 0) goto L30
            if (r4 != r1) goto L28
            I4.d.u(r11)
            goto L8b
        L28:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L30:
            I4.d.u(r11)
            K9.F.x()
            K9.x r11 = K9.x.f4883a
            K9.w r4 = K9.w.f4882a
            nc.a r5 = V3.b.b()
            W3.c r6 = W3.c.f8090a
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.String r8 = "/mobile.user/close_account"
            tc.f r11 = w1.AbstractC4549a.k(r8, r7, r1, r5, r11)
            java.lang.String r5 = ""
            java.lang.Class<java.lang.Object> r7 = java.lang.Object.class
            java.lang.String r8 = "type"
            java.lang.reflect.Type r4 = com.applovin.impl.N.p(r11, r5, r4, r7, r8)
            java.lang.reflect.Type r5 = wc.d.c(r4)
            if (r5 != 0) goto L59
            r5 = r4
        L59:
            V3.a r7 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r8)
            java.lang.reflect.Type[] r8 = new java.lang.reflect.Type[r1]
            r8[r0] = r5
            r7.<init>(r8)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r4 == 0) goto L6c
            goto L73
        L6c:
            pa.c r4 = new pa.c
            r5 = 6
            r4.<init>(r7, r5)
            r7 = r4
        L73:
            Za.J r11 = P4.f.J(r11, r7)
            r4 = 2
            h1.c r11 = M4.l.z(r11, r4)
            W3.b r4 = new W3.b
            r4.<init>(r1, r6)
            r2.f2203c = r1
            java.lang.Object r11 = M4.l.J(r11, r4, r2)
            if (r11 != r3) goto L8b
            return r3
        L8b:
            if (r11 == 0) goto Lae
            java.lang.String r2 = "account_delete_success"
            java.lang.String r2 = com.example.shortsky.common.language.e.a(r2)
            com.hjq.toast.Toaster.show(r2)
            com.tencent.mmkv.MMKV r2 = E4.AbstractC0416n.f2299a
            r2.clearAll()
            int r2 = f4.S.f31842b
            com.example.shortsky.Config r2 = com.example.shortsky.Config.INSTANCE
            com.example.shortsky.model.VideoRewardRecordModel r9 = new com.example.shortsky.model.VideoRewardRecordModel
            r7 = 7
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            r2.setVideoRewardRecordData(r9)
            goto Laf
        Lae:
            r11 = 0
        Laf:
            if (r11 == 0) goto Lb2
            r0 = r1
        Lb2:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b0.c(P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.String r13, P9.c r14) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b0.d(java.lang.String, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r13, P9.c r14) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b0.h(java.lang.String, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(P9.c r13) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b0.i(P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(P9.c r13) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b0.o(P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(P9.c r10) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b0.s(P9.c):java.lang.Object");
    }
}
