package P1;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.appevents.n;

/* JADX INFO: loaded from: classes.dex */
public final class b extends n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Fragment f6274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f6275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f6276h;

    public b(j jVar, Fragment fragment, FrameLayout frameLayout) {
        this.f6276h = jVar;
        this.f6274f = fragment;
        this.f6275g = frameLayout;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        ((java.util.concurrent.CopyOnWriteArrayList) r4.f9963b).remove(r1);
     */
    @Override // com.facebook.appevents.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(androidx.fragment.app.AbstractC0766i0 r4, androidx.fragment.app.Fragment r5, android.view.View r6) {
        /*
            r3 = this;
            androidx.fragment.app.Fragment r0 = r3.f6274f
            if (r5 != r0) goto L47
            androidx.fragment.app.O r4 = r4.f10059o
            r4.getClass()
            java.lang.String r5 = "cb"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r5)
            java.lang.Cloneable r5 = r4.f9963b
            java.util.concurrent.CopyOnWriteArrayList r5 = (java.util.concurrent.CopyOnWriteArrayList) r5
            monitor-enter(r5)
            java.lang.Cloneable r0 = r4.f9963b     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0     // Catch: java.lang.Throwable -> L34
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L34
            r1 = 0
        L1c:
            if (r1 >= r0) goto L39
            java.lang.Cloneable r2 = r4.f9963b     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.CopyOnWriteArrayList r2 = (java.util.concurrent.CopyOnWriteArrayList) r2     // Catch: java.lang.Throwable -> L34
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.W r2 = (androidx.fragment.app.W) r2     // Catch: java.lang.Throwable -> L34
            com.facebook.appevents.n r2 = r2.f9977a     // Catch: java.lang.Throwable -> L34
            if (r2 != r3) goto L36
            java.lang.Cloneable r4 = r4.f9963b     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.CopyOnWriteArrayList r4 = (java.util.concurrent.CopyOnWriteArrayList) r4     // Catch: java.lang.Throwable -> L34
            r4.remove(r1)     // Catch: java.lang.Throwable -> L34
            goto L39
        L34:
            r4 = move-exception
            goto L45
        L36:
            int r1 = r1 + 1
            goto L1c
        L39:
            monitor-exit(r5)
            P1.j r4 = r3.f6276h
            android.widget.FrameLayout r5 = r3.f6275g
            r4.getClass()
            P1.j.a(r6, r5)
            goto L47
        L45:
            monitor-exit(r5)
            throw r4
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.b.u(androidx.fragment.app.i0, androidx.fragment.app.Fragment, android.view.View):void");
    }
}
