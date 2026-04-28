package com.kwai.network.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.ss.texturerender.TextureRenderKeys;
import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u0019\u0010\u0011\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00062\b\b\u0001\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0019\u0010\u0018\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001b\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0019J!\u0010\u001d\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R'\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010.R-\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0004000/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b7\u00108R'\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020:0/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b<\u00103R'\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020>0/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010*\u001a\u0004\b@\u00103R\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010C¨\u0006E"}, d2 = {"Lcom/kwai/network/library/adnet/idc/NetIdcEntranceManager;", "", "<init>", "()V", "", "hostType", "", "canBack2MainHost", "(Ljava/lang/String;)Z", "enableNetIdc", "()Z", "Landroid/content/Context;", "context", "LJ9/A;", "initNetIdcConfig", "(Landroid/content/Context;)V", "initSuccess", "mainHost", "(Ljava/lang/String;)Ljava/lang/String;", "originalUrl", "newHost", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, "pingHost", "saveBack2MainHostInfo", "(Ljava/lang/String;)V", "tryBack2MainHost", "tryReset2MainHostByChangeModel", "originalHost", "trySwitchHost", "(Ljava/lang/String;Ljava/lang/String;)V", "updateHost", "", "BACK_2_MAIN_HOST_INTERVAL", "I", "DEFAULT_TIMEOUT_PING", "TAG", "Ljava/lang/String;", "applicationContext", "Landroid/content/Context;", "Ljava/util/concurrent/ConcurrentHashMap;", "currentUsingHostMap$delegate", "LJ9/g;", "getCurrentUsingHostMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "currentUsingHostMap", "Ljava/lang/Boolean;", "", "", "hostConfigMap$delegate", "getHostConfigMap", "()Ljava/util/Map;", "hostConfigMap", "LY9/e;", "hostIndexRandom$delegate", "getHostIndexRandom", "()LY9/e;", "hostIndexRandom", "Lcom/kwai/network/library/adnet/idc/model/HostChangeModel;", "hostSwitchInfoMap$delegate", "getHostSwitchInfoMap", "hostSwitchInfoMap", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hostSwitchingMap$delegate", "getHostSwitchingMap", "hostSwitchingMap", "initializeCompleted", "Z", "isInitializing", "adNet_release"}, k = 1, mv = {1, 4, 1})
public final class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f21779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f21780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J9.g f21781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J9.g f21782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final J9.g f21783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final J9.g f21784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final J9.g f21785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Context f21786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f21787i;
    public static final b6 j;

    public static final class a extends Lambda implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f21788a = new a();

        public a() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return new ConcurrentHashMap();
        }
    }

    public static final class b extends Lambda implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21789a = new b();

        public b() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return new LinkedHashMap();
        }
    }

    public static final class c extends Lambda implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f21790a = new c();

        public c() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return T8.a.a(System.currentTimeMillis());
        }
    }

    public static final class d extends Lambda implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f21791a = new d();

        public d() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return new LinkedHashMap();
        }
    }

    public static final class e extends Lambda implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f21792a = new e();

        public e() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return new LinkedHashMap();
        }
    }

    public static final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f21793a = new f();

        @Override // java.lang.Runnable
        public final void run() {
            Context context = b6.f21786h;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
            }
            ConcurrentHashMap<String, String> currentUsingHostMap = b6.j.b();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(currentUsingHostMap, "currentUsingHostMap");
            if (currentUsingHostMap.isEmpty()) {
                return;
            }
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("net_idc_file_name", 0).edit();
            editorEdit.putString("net_idc_key_current_using", new JSONObject(currentUsingHostMap).toString());
            editorEdit.apply();
        }
    }

    static {
        b6 b6Var = new b6();
        j = b6Var;
        f21781c = C8.a.l(d.f21791a);
        f21782d = C8.a.l(e.f21792a);
        f21783e = C8.a.l(a.f21788a);
        f21784f = C8.a.l(b.f21789a);
        f21785g = C8.a.l(c.f21790a);
        b6Var.e().put("api", new AtomicBoolean(false));
    }

    public final String a(String str) {
        List<String> list = c().get(str);
        return (list == null || list.isEmpty()) ? "" : list.get(0);
    }

    public final ConcurrentHashMap<String, String> b() {
        return (ConcurrentHashMap) f21783e.getValue();
    }

    public final Map<String, List<String>> c() {
        return (Map) f21784f.getValue();
    }

    public final Map<String, d6> d() {
        return (Map) f21781c.getValue();
    }

    public final Map<String, AtomicBoolean> e() {
        return (Map) f21782d.getValue();
    }

    public final boolean f() {
        return (!f21779a || f21786h == null || c().isEmpty() || b().isEmpty()) ? false : true;
    }

    public final String a(String hostType, String originalUrl) {
        Intrinsics.checkNotNullParameter(hostType, "hostType");
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        try {
            String str = b().get(hostType);
            if (str != null && str.length() != 0) {
                return str;
            }
            Uri uri = Uri.parse(originalUrl);
            Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(originalUrl)");
            return uri.getHost();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final synchronized void b(String str, String str2) {
        b().put(str, str2);
        C3139f.a(f.f21793a);
    }

    public final boolean a() {
        if (f21787i == null) {
            e0 e0Var = (e0) ServiceManager.get(e0.class);
            f21787i = Boolean.valueOf(e0Var != null ? e0Var.a((h0) d5.SWITCH_ENABLE_FEATURE_NET_IDC, true) : true);
        }
        Boolean bool = f21787i;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final boolean b(String str) {
        boolean zIsReachable;
        String strA = a(str);
        String str2 = b().get(str);
        if (str2 == null) {
            str2 = "";
        }
        Intrinsics.checkNotNullExpressionValue(str2, "currentUsingHostMap[hostType] ?: \"\"");
        boolean zEquals = TextUtils.equals(str2, strA);
        if (strA.length() <= 0 || zEquals) {
            zIsReachable = false;
        } else {
            try {
                zIsReachable = InetAddress.getByName(strA).isReachable(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
            } catch (Exception e2) {
                e2.printStackTrace();
                zIsReachable = false;
            }
            if (zIsReachable) {
                b(str, strA);
            }
        }
        StringBuilder sbQ = Z1.a.q("tryBack2MainHost hostType = ", str, " usingHost = ", str2, " mainHost = ");
        sbQ.append(strA);
        sbQ.append(" pingSuccess = ");
        sbQ.append(zIsReachable);
        gc.a("NetIdcManager", sbQ.toString());
        return zIsReachable || zEquals;
    }
}
