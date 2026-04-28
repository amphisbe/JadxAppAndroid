package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.ZAy;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static volatile Handler ed;
    private static final Object ZAy = new Object();
    private static final LinkedList<Runnable> JXf = new LinkedList<>();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static Object f18234pc = new Object();

    public static class ZAy extends Handler {
        public ZAy(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    ed.JXf();
                } catch (OutOfMemoryError unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void JXf() {
        LinkedList linkedList;
        synchronized (f18234pc) {
            try {
                synchronized (ZAy) {
                    LinkedList<Runnable> linkedList2 = JXf;
                    linkedList = (LinkedList) linkedList2.clone();
                    linkedList2.clear();
                    ed().removeMessages(1);
                }
                if (linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Handler ed() {
        Handler handler;
        if (ed != null) {
            return ed;
        }
        synchronized (ZAy) {
            try {
                if (ed == null) {
                    ZAy.InterfaceC0076ZAy interfaceC0076ZAy = com.bytedance.sdk.component.ZAy.ZAy;
                    HandlerThread safeHandlerThread = interfaceC0076ZAy != null ? interfaceC0076ZAy.getSafeHandlerThread("queued-work-looper", -2) : null;
                    if (safeHandlerThread == null) {
                        safeHandlerThread = new HandlerThread("queued-work-looper", -2);
                        safeHandlerThread.start();
                    }
                    ed = new ZAy(safeHandlerThread.getLooper());
                }
                handler = ed;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static void ZAy(Runnable runnable, boolean z3) {
        try {
            Handler handlerEd = ed();
            synchronized (ZAy) {
                try {
                    JXf.add(runnable);
                    if (z3) {
                        handlerEd.sendEmptyMessageDelayed(1, 100L);
                    } else {
                        handlerEd.sendEmptyMessage(1);
                    }
                } finally {
                }
            }
        } catch (OutOfMemoryError unused) {
        }
    }
}
