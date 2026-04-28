package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class yn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f23854a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public b f23856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f23857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23859f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23855b = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    public final Handler f23860g = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            synchronized (yn.this) {
                try {
                    if (yn.this.f23855b) {
                        gc.a("ADBrowserLogger", "IntervalTimeController 本时间控制器已被取消，handler不需要往下执行interval逻辑");
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    yn ynVar = yn.this;
                    ynVar.f23856c.a(ynVar.f23858e, ynVar.f23854a, jElapsedRealtime - ynVar.f23857d);
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    yn ynVar2 = yn.this;
                    long j = ynVar2.f23854a;
                    long j9 = 0;
                    if (jElapsedRealtime < j) {
                        long j10 = jElapsedRealtime - jElapsedRealtime3;
                        if (j10 >= 0) {
                            j9 = j10;
                        }
                    } else {
                        ynVar2.f23858e++;
                        long j11 = j - jElapsedRealtime3;
                        while (j11 < 0) {
                            j11 += yn.this.f23854a;
                        }
                        j9 = j11;
                    }
                    yn ynVar3 = yn.this;
                    int i7 = ynVar3.f23859f;
                    if (i7 == 0 || ynVar3.f23858e <= i7) {
                        sendMessageDelayed(obtainMessage(1), j9);
                    } else {
                        ynVar3.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface b {
        void a(long j, long j9, long j10);
    }

    public final synchronized yn a(long j, int i7, b bVar) {
        this.f23858e = 0L;
        this.f23854a = j;
        this.f23859f = i7;
        this.f23855b = false;
        this.f23856c = bVar;
        this.f23857d = SystemClock.elapsedRealtime();
        if (this.f23854a > 0) {
            Handler handler = this.f23860g;
            handler.sendMessage(handler.obtainMessage(1));
        }
        return this;
    }

    public final synchronized yn a(long j, b bVar) {
        return a(j, 0, bVar);
    }

    public synchronized void a() {
        this.f23855b = true;
        this.f23860g.removeMessages(1);
    }
}
