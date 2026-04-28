package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.e1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class b1 extends e1 implements c1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f30595b;

    public b1(HandlerThread handlerThread, e1.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.f30595b = handlerThread;
    }

    public void a(e1.a aVar) {
        this.f30644a = new WeakReference<>(aVar);
    }

    public void a(String str) {
        HandlerThread handlerThread = this.f30595b;
        if (handlerThread != null) {
            handlerThread.setName(str);
        }
    }
}
