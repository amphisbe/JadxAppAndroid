package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes3.dex */
public interface HandlerWrapper {
    Looper getLooper();

    Message obtainMessage(int i7);

    Message obtainMessage(int i7, int i9, int i10);

    Message obtainMessage(int i7, int i9, int i10, Object obj);

    Message obtainMessage(int i7, Object obj);

    boolean post(Runnable runnable);

    boolean postDelayed(Runnable runnable, long j);

    void removeCallbacksAndMessages(Object obj);

    void removeMessages(int i7);

    boolean sendEmptyMessage(int i7);

    boolean sendEmptyMessageAtTime(int i7, long j);
}
