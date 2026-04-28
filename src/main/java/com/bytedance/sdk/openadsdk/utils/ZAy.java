package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy implements Application.ActivityLifecycleCallbacks {
    public static long JXf = 0;
    public static boolean ZAy = false;
    public static long ed;
    private final pc CjQ;
    private final pc JEb;
    private volatile WeakReference<Activity> bzE;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AtomicBoolean f18686pc = new AtomicBoolean(false);
    private final RunnableC0153ZAy ys = new RunnableC0153ZAy();
    private final HFI HFI = new HFI();
    private final ys qQ = new ys();
    private int cMH = 0;
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.ZAy>> par = new CopyOnWriteArrayList<>();
    private HandlerThread QgL = null;
    private Handler TH = null;
    private final LinkedList<Activity> GEA = new LinkedList<>();

    public class HFI implements Runnable {
        public HFI() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.bzE.ed().removeMessages(1001);
            com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        }
    }

    public static class JXf extends pc {
        private JXf() {
            super();
        }

        @Override // com.bytedance.sdk.openadsdk.utils.ZAy.pc, java.lang.Runnable
        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.utils.ys.ZAy();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.ZAy$ZAy, reason: collision with other inner class name */
    public static class RunnableC0153ZAy implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.ZAy.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    public static class ed extends pc {
        private ed() {
            super();
        }

        @Override // com.bytedance.sdk.openadsdk.utils.ZAy.pc, java.lang.Runnable
        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ed();
            com.bytedance.sdk.openadsdk.utils.ys.ed();
        }
    }

    public static class pc implements Runnable {
        private pc() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.pc.ZAy.bzE bzeYh = com.bytedance.sdk.openadsdk.core.settings.TH.JA().Yh();
            if (bzeYh == null || bzeYh.ZAy() || !com.bytedance.sdk.component.utils.YF.CjQ(com.bytedance.sdk.openadsdk.core.uLe.ZAy())) {
                return;
            }
            com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(com.bytedance.sdk.openadsdk.core.QgL.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy()));
        }
    }

    public class qQ implements Runnable {
        private long JXf;
        private long ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private boolean f18687pc;

        public qQ(long j, long j9, boolean z3) {
            this.ed = j;
            this.JXf = j9;
            this.f18687pc = z3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f18687pc) {
                com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy(this.ed / 1000, this.JXf / 1000);
            }
            ZAy.this.pc();
        }
    }

    public class ys implements Runnable {
        public ys() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler handlerEd = com.bytedance.sdk.openadsdk.core.bzE.ed();
                Message messageObtain = Message.obtain(handlerEd, ZAy.this.ys);
                messageObtain.what = 1001;
                handlerEd.sendMessageDelayed(messageObtain, 30000L);
            }
        }
    }

    public ZAy() {
        this.CjQ = new ed();
        this.JEb = new JXf();
        JXf();
    }

    private void JXf() {
        this.QgL = com.bytedance.sdk.component.utils.CjQ.ZAy("lifecycle", 10);
        this.TH = new Handler(this.QgL.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc() {
        com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.ZAy();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.GEA.addFirst(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.par != null && this.par.size() > 0) {
            for (WeakReference<com.bytedance.sdk.component.adexpress.ZAy> weakReference : this.par) {
                if (weakReference != null && weakReference.get() != null) {
                    try {
                        weakReference.get().ZAy(activity);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (this.bzE != null && this.bzE.get() == activity) {
            this.bzE = null;
        }
        this.GEA.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i7 = this.cMH - 1;
        this.cMH = i7;
        if (i7 < 0) {
            this.cMH = 0;
        }
        if (ApmHelper.isIsInit()) {
            ZAy(this.qQ);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        ZAy(this.HFI);
        if (!ZAy) {
            ed = System.currentTimeMillis();
            ZAy = true;
        }
        this.bzE = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        Window window;
        try {
            if (DZJ.ed() && (window = activity.getWindow()) != null) {
                final View decorView = window.getDecorView();
                decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.ZAy.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(@NonNull View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                        if (DZJ.pc(activity)) {
                            DZJ.ZAy(true);
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(@NonNull View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                    }
                });
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ActivityLifecycle", th);
        }
        this.cMH++;
        if (this.f18686pc.get()) {
            this.TH.removeCallbacks(this.JEb);
            this.TH.removeCallbacks(this.CjQ);
            ZAy(this.JEb);
        }
        this.f18686pc.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.cMH <= 0) {
            this.f18686pc.set(true);
        }
        if (ZAy()) {
            ZAy = false;
            com.bytedance.sdk.openadsdk.core.bzE.ed.set(false);
            JXf = System.currentTimeMillis();
            this.TH.removeCallbacks(this.JEb);
            this.TH.removeCallbacks(this.CjQ);
            ZAy(this.CjQ);
        }
        ZAy(new qQ(ed, JXf, ZAy()));
    }

    private void ZAy(Runnable runnable) {
        if (!this.QgL.isAlive()) {
            JXf();
        }
        this.TH.postDelayed(runnable, 1000L);
    }

    public boolean ed(com.bytedance.sdk.component.adexpress.ZAy zAy) {
        return this.par.remove(new WeakReference(zAy));
    }

    public Activity ed() {
        if (this.GEA.isEmpty()) {
            return null;
        }
        return this.GEA.getFirst();
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.ZAy zAy) {
        this.par.add(new WeakReference<>(zAy));
    }

    public boolean ZAy() {
        return this.f18686pc.get();
    }

    public boolean ZAy(boolean z3) {
        Activity activity;
        Window window;
        return (this.bzE == null || (activity = this.bzE.get()) == null || (window = activity.getWindow()) == null) ? z3 : window.getDecorView().hasWindowFocus();
    }
}
