package O0;

import L0.H;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Handler implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f6031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IOException f6033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Thread f6035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f6037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j f6038i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, Looper looper, H h9, f fVar, int i7, long j) {
        super(looper);
        this.f6038i = jVar;
        this.f6031b = h9;
        this.f6032c = fVar;
        this.f6030a = i7;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [O0.f, java.lang.Object] */
    public final void b(boolean z3) {
        this.f6037h = z3;
        this.f6033d = null;
        if (hasMessages(0)) {
            this.f6036g = true;
            removeMessages(0);
            if (!z3) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                try {
                    this.f6036g = true;
                    this.f6031b.f5033g = true;
                    Thread thread = this.f6035f;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z3) {
            this.f6038i.f6042b = null;
            SystemClock.elapsedRealtime();
            ?? r52 = this.f6032c;
            r52.getClass();
            r52.e(this.f6031b, true);
            this.f6032c = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [O0.f, java.lang.Object] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f6037h) {
            return;
        }
        int i7 = message.what;
        if (i7 == 0) {
            this.f6033d = null;
            j jVar = this.f6038i;
            ExecutorService executorService = jVar.f6041a;
            h hVar = jVar.f6042b;
            hVar.getClass();
            executorService.execute(hVar);
            return;
        }
        if (i7 == 3) {
            throw ((Error) message.obj);
        }
        this.f6038i.f6042b = null;
        SystemClock.elapsedRealtime();
        ?? r02 = this.f6032c;
        r02.getClass();
        if (this.f6036g) {
            r02.e(this.f6031b, false);
            return;
        }
        int i9 = message.what;
        if (i9 == 1) {
            try {
                r02.c(this.f6031b);
                return;
            } catch (RuntimeException e2) {
                A0.b.j("LoadTask", "Unexpected exception handling load completed", e2);
                this.f6038i.f6043c = new i(e2);
                return;
            }
        }
        if (i9 != 2) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f6033d = iOException;
        int i10 = this.f6034e + 1;
        this.f6034e = i10;
        g gVarA = r02.a(this.f6031b, iOException, i10);
        int i11 = gVarA.f6028a;
        if (i11 == 3) {
            this.f6038i.f6043c = this.f6033d;
            return;
        }
        if (i11 != 2) {
            if (i11 == 1) {
                this.f6034e = 1;
            }
            long jMin = gVarA.f6029b;
            if (jMin == -9223372036854775807L) {
                jMin = Math.min((this.f6034e - 1) * 1000, 5000);
            }
            j jVar2 = this.f6038i;
            A0.b.g(jVar2.f6042b == null);
            jVar2.f6042b = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(0, jMin);
            } else {
                this.f6033d = null;
                jVar2.f6041a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        try {
            synchronized (this) {
                z3 = this.f6036g;
                this.f6035f = Thread.currentThread();
            }
            if (!z3) {
                String simpleName = this.f6031b.getClass().getSimpleName();
                A0.b.b(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                try {
                    this.f6031b.b();
                    A0.b.k();
                } catch (Throwable th) {
                    A0.b.k();
                    throw th;
                }
            }
            synchronized (this) {
                this.f6035f = null;
                Thread.interrupted();
            }
            if (this.f6037h) {
                return;
            }
            sendEmptyMessage(1);
        } catch (IOException e2) {
            if (this.f6037h) {
                return;
            }
            obtainMessage(2, e2).sendToTarget();
        } catch (Exception e10) {
            if (this.f6037h) {
                return;
            }
            A0.b.j("LoadTask", "Unexpected exception loading stream", e10);
            obtainMessage(2, new i(e10)).sendToTarget();
        } catch (OutOfMemoryError e11) {
            if (this.f6037h) {
                return;
            }
            A0.b.j("LoadTask", "OutOfMemory error loading stream", e11);
            obtainMessage(2, new i(e11)).sendToTarget();
        } catch (Error e12) {
            if (!this.f6037h) {
                A0.b.j("LoadTask", "Unexpected error loading stream", e12);
                obtainMessage(3, e12).sendToTarget();
            }
            throw e12;
        }
    }
}
