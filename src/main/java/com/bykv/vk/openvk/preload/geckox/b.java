package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static IThreadPoolCallback f16951r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static ThreadPoolExecutor f16952s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.geckox.a.a.c f16954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IStatisticMonitor f16955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final INetWork f16956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f16957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f16958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.geckox.a.a.a f16959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Long f16960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f16961i;
    private final String j;
    private final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f16962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f16963m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final File f16964n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f16965o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f16966p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private JSONObject f16967q;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private INetWork f16968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f16969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<String> f16970c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Context f16971d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.geckox.a.a.c f16972e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IStatisticMonitor f16973f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f16974g = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.geckox.a.a.a f16975h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Long f16976i;
        private String j;
        private String k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f16977l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private File f16978m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f16979n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f16980o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f16981p;

        public a(Context context) {
            this.f16971d = context.getApplicationContext();
        }

        public final a a(String... strArr) {
            this.f16970c = Arrays.asList(strArr);
            return this;
        }

        public final a b(String... strArr) {
            this.f16969b = Arrays.asList(strArr);
            return this;
        }

        public final a c(String str) {
            this.f16977l = str;
            return this;
        }

        public final a a(INetWork iNetWork) {
            this.f16968a = iNetWork;
            return this;
        }

        public final a b() {
            this.f16976i = 38L;
            return this;
        }

        public final a a(long j) {
            this.f16981p = j;
            return this;
        }

        public final a b(String str) {
            this.k = str;
            return this;
        }

        public final a a(IStatisticMonitor iStatisticMonitor) {
            this.f16973f = iStatisticMonitor;
            return this;
        }

        public final a a() {
            this.f16974g = false;
            return this;
        }

        public final a a(com.bykv.vk.openvk.preload.geckox.a.a.a aVar) {
            this.f16975h = aVar;
            return this;
        }

        public final a a(String str) {
            this.j = str;
            return this;
        }

        public final a a(File file) {
            this.f16978m = file;
            return this;
        }
    }

    public /* synthetic */ b(a aVar, byte b8) {
        this(aVar);
    }

    public static Executor g() {
        return t();
    }

    public static Executor h() {
        return t();
    }

    public static ExecutorService t() {
        IThreadPoolCallback iThreadPoolCallback = f16951r;
        ExecutorService threadPool = iThreadPoolCallback != null ? iThreadPoolCallback.getThreadPool() : null;
        if (threadPool != null) {
            return threadPool;
        }
        if (f16952s == null) {
            synchronized (b.class) {
                try {
                    if (f16952s == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        f16952s = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16952s;
    }

    public final Context a() {
        return this.f16953a;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.a b() {
        return this.f16959g;
    }

    public final boolean c() {
        return this.f16965o;
    }

    public final List<String> d() {
        return this.f16958f;
    }

    public final List<String> e() {
        return this.f16957e;
    }

    public final JSONObject f() {
        return this.f16967q;
    }

    public final INetWork i() {
        return this.f16956d;
    }

    public final String j() {
        return this.k;
    }

    public final long k() {
        return this.f16960h.longValue();
    }

    public final String l() {
        return this.f16963m;
    }

    public final String m() {
        return this.f16962l;
    }

    public final File n() {
        return this.f16964n;
    }

    public final String o() {
        return this.f16961i;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.c p() {
        return this.f16954b;
    }

    public final IStatisticMonitor q() {
        return this.f16955c;
    }

    public final String r() {
        return this.j;
    }

    public final long s() {
        return this.f16966p;
    }

    private b(a aVar) {
        Context context = aVar.f16971d;
        this.f16953a = context;
        if (context == null) {
            throw new IllegalArgumentException("context == null");
        }
        List<String> list = aVar.f16969b;
        this.f16957e = list;
        this.f16958f = aVar.f16970c;
        this.f16954b = aVar.f16972e;
        this.f16959g = aVar.f16975h;
        Long l9 = aVar.f16976i;
        this.f16960h = l9;
        if (TextUtils.isEmpty(aVar.j)) {
            this.f16961i = com.bykv.vk.openvk.preload.geckox.utils.a.a(context);
        } else {
            this.f16961i = aVar.j;
        }
        String str = aVar.k;
        this.j = str;
        this.f16962l = aVar.f16979n;
        this.f16963m = aVar.f16980o;
        this.f16966p = aVar.f16981p;
        if (aVar.f16978m == null) {
            this.f16964n = new File(context.getFilesDir(), "gecko_offline_res_x");
        } else {
            this.f16964n = aVar.f16978m;
        }
        String str2 = aVar.f16977l;
        this.k = str2;
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("host == null");
        }
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        if (l9 == null) {
            throw new IllegalArgumentException("appId == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("deviceId key empty");
        }
        this.f16956d = aVar.f16968a;
        this.f16955c = aVar.f16973f;
        this.f16965o = aVar.f16974g;
    }

    public final void a(JSONObject jSONObject) {
        this.f16967q = jSONObject;
    }

    public static void a(IThreadPoolCallback iThreadPoolCallback) {
        f16951r = iThreadPoolCallback;
    }
}
