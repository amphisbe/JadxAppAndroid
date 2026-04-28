package P0;

import A0.A;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Choreographer.FrameCallback, Handler.Callback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f6245e = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f6246a = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f6247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Choreographer f6248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6249d;

    public l() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i7 = A.f7a;
        Handler handler = new Handler(looper, this);
        this.f6247b = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f6246a = j;
        Choreographer choreographer = this.f6248c;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i7 = message.what;
        if (i7 == 0) {
            this.f6248c = Choreographer.getInstance();
            return true;
        }
        if (i7 == 1) {
            int i9 = this.f6249d + 1;
            this.f6249d = i9;
            if (i9 == 1) {
                Choreographer choreographer = this.f6248c;
                choreographer.getClass();
                choreographer.postFrameCallback(this);
            }
            return true;
        }
        if (i7 != 2) {
            return false;
        }
        int i10 = this.f6249d - 1;
        this.f6249d = i10;
        if (i10 == 0) {
            Choreographer choreographer2 = this.f6248c;
            choreographer2.getClass();
            choreographer2.removeFrameCallback(this);
            this.f6246a = -9223372036854775807L;
        }
        return true;
    }
}
