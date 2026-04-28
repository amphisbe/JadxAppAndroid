package J0;

import A0.A;
import android.media.MediaCodec;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayDeque f4202g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f4203h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f4204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f4205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f4206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f4207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0.e f4208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4209f;

    public f(MediaCodec mediaCodec, HandlerThread handlerThread) {
        A0.e eVar = new A0.e();
        this.f4204a = mediaCodec;
        this.f4205b = handlerThread;
        this.f4208e = eVar;
        this.f4207d = new AtomicReference();
    }

    public static e b() {
        ArrayDeque arrayDeque = f4202g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new e();
                }
                return (e) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        if (this.f4209f) {
            try {
                d dVar = this.f4206c;
                int i7 = A.f7a;
                dVar.removeCallbacksAndMessages(null);
                A0.e eVar = this.f4208e;
                synchronized (eVar) {
                    eVar.f27a = false;
                }
                this.f4206c.obtainMessage(2).sendToTarget();
                synchronized (eVar) {
                    while (!eVar.f27a) {
                        eVar.wait();
                    }
                }
                RuntimeException runtimeException = (RuntimeException) this.f4207d.getAndSet(null);
                if (runtimeException != null) {
                    throw runtimeException;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e2);
            }
        }
    }
}
