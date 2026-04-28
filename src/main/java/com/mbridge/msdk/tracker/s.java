package com.mbridge.msdk.tracker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f29022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f29026e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f29030i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicInteger f29027f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f29028g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f29029h = new Object();
    private boolean j = true;
    private long k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile boolean f29031l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f29032m = false;

    public s(k kVar) {
        this.f29022a = kVar.d();
        this.f29023b = kVar.i();
        this.f29024c = kVar.l();
        this.f29025d = kVar.j();
        this.f29026e = kVar;
    }

    private void l() {
        this.f29022a.c();
    }

    public void k() {
        synchronized (this.f29029h) {
            try {
                if (!this.f29031l) {
                    this.f29031l = true;
                    l();
                }
                if (!this.f29032m) {
                    this.f29032m = true;
                    this.f29028g.addAndGet(this.f29022a.b());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private List<i> c() {
        return this.f29022a.a(this.f29023b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        return this.f29027f.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        List<i> listC = c();
        if (y.b((List<?>) listC)) {
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.d("TrackManager", this.f29026e.v() + " report: 没有可以上报的数据");
                return;
            }
            return;
        }
        a(listC);
        int size = listC.size();
        this.f29028g.addAndGet(-size);
        boolean zA = false;
        if (com.mbridge.msdk.tracker.a.f28793a) {
            StringBuilder sb2 = new StringBuilder();
            AbstractC3879d.u(size, this.f29026e.v(), " report: 上报的数量 = ", " 当前剩余事件数 = ", sb2);
            sb2.append(this.f29028g.addAndGet(0));
            sb2.append(" 数据库中剩余事件数 = ");
            sb2.append(this.f29022a.b());
            Log.d("TrackManager", sb2.toString());
        }
        try {
            zA = this.f29026e.a();
        } catch (IllegalStateException e2) {
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", this.f29026e.v() + " report environment check failed ", e2);
            }
        }
        if (!zA) {
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", this.f29026e.v() + " report 失败，请检查 TrackConfig 配置是否正确");
                return;
            }
            return;
        }
        o oVarM = this.f29026e.m();
        oVarM.a(new a(this.f29030i, this));
        Map<String, String> map = new HashMap<>();
        try {
            map = this.f29026e.f().a(this.f29026e.u(), listC, this.f29026e.o());
        } catch (Exception e10) {
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", this.f29026e.v() + " report decorate request params failed ", e10);
            }
        }
        oVarM.b(new t(listC), map, y.a(listC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f29027f.set(0);
    }

    public void b() {
        this.f29030i.removeMessages(1);
        Handler handler = this.f29030i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    public void e() {
        this.f29028g.incrementAndGet();
    }

    public boolean f() {
        return this.f29028g.addAndGet(0) >= this.f29023b;
    }

    public boolean g() {
        return this.j;
    }

    public void j() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper(), this);
        this.f29030i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), 5000L);
        Handler handler = this.f29030i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.f29024c);
        this.j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<i> list) {
        if (y.b((List<?>) list)) {
            return;
        }
        this.f29022a.c(list);
    }

    public void a(e eVar) {
        if (this.f29030i.hasMessages(6)) {
            return;
        }
        long jA = y.a(this.f29027f.get(), this.k, this.f29024c);
        if (jA > this.f29024c) {
            Handler handler = this.f29030i;
            handler.sendMessageDelayed(Message.obtain(handler, 6, eVar), (long) (jA * 0.1f));
        } else {
            Handler handler2 = this.f29030i;
            handler2.sendMessage(Message.obtain(handler2, 6, eVar));
        }
    }

    public static final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f29035a;

        public b(Looper looper, s sVar) {
            super(looper);
            this.f29035a = sVar;
        }

        private void a(String str) {
            StringBuilder sb2 = new StringBuilder();
            AbstractC3879d.v(sb2, this.f29035a.f29026e.v(), " ", str);
            sb2.append(this.f29035a.f29028g.addAndGet(0));
            sb2.append(" 数据库记录数：");
            sb2.append(this.f29035a.f29022a.b());
            Log.d("TrackManager", sb2.toString());
        }

        private void b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e2) {
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    Log.e("TrackManager", this.f29035a.f29026e.v() + " removeMessages failed ", e2);
                }
            }
            if (this.f29035a.g()) {
                return;
            }
            try {
                sendMessageDelayed(Message.obtain(this, 1), y.a(this.f29035a.f29027f.get(), this.f29035a.k, this.f29035a.f29024c));
            } catch (Exception e10) {
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    Log.e("TrackManager", this.f29035a.f29026e.v() + " sendMessageDelayed failed ", e10);
                }
            }
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int i7 = message.what;
            if (i7 == 2 || i7 == 3) {
                b();
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    a("触发上报（report result）当前 Event 数量：");
                }
                a();
                return;
            }
            if (i7 == 5) {
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    a("触发删除 当前 Event 数量：");
                }
                this.f29035a.a();
                sendMessageDelayed(Message.obtain(this, 5), UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
                return;
            }
            if (i7 != 6) {
                if (i7 != 7) {
                    b();
                    if (com.mbridge.msdk.tracker.a.f28793a) {
                        a("触发上报（timer）当前 Event 数量：");
                    }
                    a();
                    return;
                }
                this.f29035a.k();
                b();
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    a("触发上报（flush）当前 Event 数量：");
                }
                a();
                return;
            }
            Object obj = message.obj;
            e eVar = obj instanceof e ? (e) obj : null;
            if (com.mbridge.msdk.tracker.a.f28793a && !y.b(eVar)) {
                a(AbstractC4549a.g("收到 Event( ", eVar.b(), " )，当前 Event 数量："));
            }
            if (y.a(eVar) || this.f29035a.f()) {
                b();
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    a("触发上报（notice check）当前 Event 数量：");
                }
                a();
            }
        }

        private synchronized void a() {
            try {
                this.f29035a.h();
            } catch (Exception e2) {
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    Log.e("TrackManager", this.f29035a.f29026e.v() + " report failed ", e2);
                }
            }
        }
    }

    public static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f29033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s f29034b;

        public a(Handler handler, s sVar) {
            this.f29033a = handler;
            this.f29034b = sVar;
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar) {
            this.f29034b.b(tVar.a());
            this.f29034b.i();
            this.f29034b.k = 0L;
            if (this.f29034b.f()) {
                Handler handler = this.f29033a;
                handler.sendMessage(Message.obtain(handler, 2));
            }
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.d("TrackManager", this.f29034b.f29026e.v() + " report success " + tVar.a().size() + " 剩余事件数：" + this.f29034b.f29028g.addAndGet(0) + " 个，数据库记录数：" + this.f29034b.f29022a.b() + " 个");
            }
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar, int i7, String str) {
            this.f29034b.a(tVar.a(), str);
            this.f29034b.k = System.currentTimeMillis();
            int iD = this.f29034b.d();
            if (iD <= 10) {
                this.f29033a.removeMessages(3);
                Handler handler = this.f29033a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), ((long) iD) * 1000);
            }
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.d("TrackManager", this.f29034b.f29026e.v() + " report failed " + tVar.a().size() + " 剩余事件数：" + this.f29034b.f29028g.addAndGet(0) + " 个，数据库记录数：" + this.f29034b.f29022a.b() + " 个 连续失败次数： " + iD);
            }
        }
    }

    private void a(List<i> list) {
        this.f29022a.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (com.mbridge.msdk.tracker.a.f28793a) {
            return;
        }
        int iA = this.f29022a.a();
        if (com.mbridge.msdk.tracker.a.f28793a) {
            StringBuilder sb2 = new StringBuilder();
            AbstractC3879d.u(iA, this.f29026e.v(), " 删除无效数据的数量 = ", " 当前剩余事件数 = ", sb2);
            sb2.append(this.f29028g.addAndGet(0));
            sb2.append(" 数据库中剩余事件数 = ");
            sb2.append(this.f29022a.b());
            Log.d("TrackManager", sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<i> list, String str) {
        if (y.b((List<?>) list)) {
            return;
        }
        int i7 = 0;
        for (i iVar : list) {
            if (!y.b(iVar)) {
                boolean z3 = !iVar.g() && iVar.c() >= this.f29025d;
                boolean z7 = !iVar.h() && iVar.b() < System.currentTimeMillis();
                if (!z3 && !z7) {
                    iVar.a(iVar.c() + 1);
                    iVar.b(3);
                    iVar.a(str);
                    i7++;
                } else {
                    iVar.b(-1);
                }
            }
        }
        this.f29022a.a(list);
        this.f29028g.addAndGet(i7);
    }
}
