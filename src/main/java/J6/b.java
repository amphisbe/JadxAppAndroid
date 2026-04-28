package j6;

import B.AbstractC0331h;
import B.C0330g;
import I4.d;
import J9.A;
import R1.q;
import a2.f;
import a2.j;
import android.app.Activity;
import android.app.Application;
import android.graphics.Typeface;
import android.util.Log;
import android.view.Window;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.o;
import androidx.work.r;
import b2.ExecutorC0844i;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import n3.C4015c;
import ob.AbstractC4133C;
import ob.AbstractC4167w;
import ob.C4155k;
import ob.Z;
import org.json.JSONObject;
import pb.C4231b;
import tb.C4471i;
import wb.C4574b;
import wb.C4577e;
import wb.InterfaceC4578f;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f33425c;

    public /* synthetic */ b(int i7, Object obj, Object obj2) {
        this.f33423a = i7;
        this.f33424b = obj;
        this.f33425c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        ((java.lang.Runnable) r10.f33424b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        q6.j.f36377f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f33424b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        r10.f33424b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f33425c     // Catch: java.lang.Throwable -> L5e
            q6.j r2 = (q6.j) r2     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayDeque r2 = r2.f36379b     // Catch: java.lang.Throwable -> L5e
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L5e
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f33425c     // Catch: java.lang.Throwable -> L20
            q6.j r0 = (q6.j) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f36380c     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L1f
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L1f:
            return
        L20:
            r0 = move-exception
            goto L83
        L22:
            long r6 = r0.f36381d     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f36381d = r6     // Catch: java.lang.Throwable -> L20
            r0.f36380c = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f33425c     // Catch: java.lang.Throwable -> L20
            q6.j r4 = (q6.j) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f36379b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f33424b = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L4d
            java.lang.Object r0 = r10.f33425c     // Catch: java.lang.Throwable -> L20
            q6.j r0 = (q6.j) r0     // Catch: java.lang.Throwable -> L20
            r0.f36380c = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L4c
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L4c:
            return
        L4d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L5e
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f33424b     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
            r3.run()     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
        L5b:
            r10.f33424b = r2     // Catch: java.lang.Throwable -> L5e
            goto L2
        L5e:
            r0 = move-exception
            goto L85
        L60:
            r0 = move-exception
            goto L80
        L62:
            r3 = move-exception
            java.util.logging.Logger r4 = q6.j.f36377f     // Catch: java.lang.Throwable -> L60
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r6.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r7 = r10.f33424b     // Catch: java.lang.Throwable -> L60
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L60
            r6.append(r7)     // Catch: java.lang.Throwable -> L60
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L60
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L60
            goto L5b
        L80:
            r10.f33424b = r2     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L83:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L5e
        L85:
            if (r1 == 0) goto L8e
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L8e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j6.b.a():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33423a) {
            case 0:
                InterfaceC3709a interfaceC3709a = (InterfaceC3709a) this.f33425c;
                try {
                    interfaceC3709a.onSuccess(d.f((c) this.f33424b));
                    return;
                } catch (Error e2) {
                    e = e2;
                    interfaceC3709a.onFailure(e);
                    return;
                } catch (RuntimeException e10) {
                    e = e10;
                    interfaceC3709a.onFailure(e);
                    return;
                } catch (ExecutionException e11) {
                    interfaceC3709a.onFailure(e11.getCause());
                    return;
                }
            case 1:
                ((C0330g) this.f33424b).f388a = this.f33425c;
                return;
            case 2:
                ((Application) this.f33424b).unregisterActivityLifecycleCallbacks((C0330g) this.f33425c);
                return;
            case 3:
                try {
                    Method method = AbstractC0331h.f397d;
                    Object obj = this.f33425c;
                    Object obj2 = this.f33424b;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        AbstractC0331h.f398e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e12) {
                    if (e12.getClass() == RuntimeException.class && e12.getMessage() != null && e12.getMessage().startsWith("Unable to stop")) {
                        throw e12;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 4:
                D.b bVar = (D.b) ((q) this.f33424b).f6940b;
                if (bVar != null) {
                    bVar.h((Typeface) this.f33425c);
                    return;
                }
                return;
            case 5:
                ((J.d) this.f33424b).accept(this.f33425c);
                return;
            case 6:
                r rVarC = r.c();
                String str = T1.a.f7425d;
                j jVar = (j) this.f33424b;
                rVarC.a(str, Z1.a.l("Scheduling work ", jVar.f9084a), new Throwable[0]);
                ((T1.a) this.f33425c).f7426a.c(jVar);
                return;
            case 7:
                for (X1.b bVar2 : (ArrayList) this.f33424b) {
                    Object obj3 = ((Y1.d) this.f33425c).f8608e;
                    bVar2.f8282b = obj3;
                    bVar2.d(bVar2.f8284d, obj3);
                }
                return;
            case 8:
                C4015c c4015c = (C4015c) this.f33425c;
                HashMap map = (HashMap) c4015c.f34895b;
                int size = map.size();
                Y8.a aVar = (Y8.a) this.f33424b;
                if (size > 0) {
                    aVar.onSignalsCollected(new JSONObject(map).toString());
                    return;
                }
                String str2 = (String) c4015c.f34896c;
                if (str2 == null) {
                    aVar.onSignalsCollected("");
                    return;
                } else {
                    aVar.onSignalsCollectionFailed(str2);
                    return;
                }
            case 9:
                C4155k c4155k = (C4155k) this.f33425c;
                try {
                    c4155k.resumeWith(((c) this.f33424b).get());
                    return;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        cause = th2;
                    }
                    if (th2 instanceof CancellationException) {
                        c4155k.l(cause);
                        return;
                    } else {
                        c4155k.resumeWith(d.e(cause));
                        return;
                    }
                }
            case 10:
                ExecutorC0844i executorC0844i = (ExecutorC0844i) this.f33424b;
                try {
                    ((Runnable) this.f33425c).run();
                    return;
                } finally {
                    executorC0844i.a();
                }
            case 11:
                ((Z8.a) this.f33425c).f8917c.show((Activity) this.f33424b);
                return;
            case 12:
                synchronized (((ConstraintTrackingWorker) this.f33425c).f10414b) {
                    if (((ConstraintTrackingWorker) this.f33425c).f10415c) {
                        ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f33425c;
                        constraintTrackingWorker.f10416d.i(new o());
                    } else {
                        ((ConstraintTrackingWorker) this.f33425c).f10416d.k((c) this.f33424b);
                    }
                    break;
                }
                return;
            case 13:
                ((C4155k) this.f33425c).B((Z) this.f33424b);
                return;
            case 14:
                ((C4155k) this.f33424b).B((C4231b) this.f33425c);
                return;
            case 15:
                try {
                    a();
                    return;
                } catch (Error e13) {
                    synchronized (((q6.j) this.f33425c).f36379b) {
                        ((q6.j) this.f33425c).f36380c = 1;
                        throw e13;
                    }
                }
            case 16:
                int i7 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f33424b).run();
                    } catch (Throwable th3) {
                        AbstractC4133C.s(N9.j.f5971a, th3);
                    }
                    C4471i c4471i = (C4471i) this.f33425c;
                    Runnable runnableL = c4471i.l();
                    if (runnableL == null) {
                        return;
                    }
                    this.f33424b = runnableL;
                    i7++;
                    if (i7 >= 16) {
                        AbstractC4167w abstractC4167w = c4471i.f37665b;
                        if (abstractC4167w.isDispatchNeeded(c4471i)) {
                            abstractC4167w.dispatch(c4471i, this);
                            return;
                        }
                    }
                    break;
                }
                break;
            case 17:
                ((C4577e) ((InterfaceC4578f) this.f33424b)).g((C4574b) this.f33425c, A.f4453a);
                return;
            default:
                try {
                    Window window = ((Activity) this.f33424b).getWindow();
                    if (window != null) {
                        window.setSoftInputMode(((Integer) this.f33425c).intValue());
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }

    public String toString() {
        switch (this.f33423a) {
            case 0:
                f fVar = new f(b.class.getSimpleName(), 8);
                androidx.viewpager.widget.b bVar = new androidx.viewpager.widget.b(5);
                ((androidx.viewpager.widget.b) fVar.f9078d).f10327c = bVar;
                fVar.f9078d = bVar;
                bVar.f10326b = (InterfaceC3709a) this.f33425c;
                return fVar.toString();
            case 15:
                Runnable runnable = (Runnable) this.f33424b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb2 = new StringBuilder("SequentialExecutorWorker{state=");
                int i7 = ((q6.j) this.f33425c).f36380c;
                sb2.append(i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ b(int i7, Object obj, Object obj2, boolean z3) {
        this.f33423a = i7;
        this.f33425c = obj;
        this.f33424b = obj2;
    }

    public b(q6.j jVar) {
        this.f33423a = 15;
        this.f33425c = jVar;
    }
}
