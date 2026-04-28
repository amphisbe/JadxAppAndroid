package androidx.transition;

import androidx.fragment.app.RunnableC0755d;

/* JADX INFO: renamed from: androidx.transition.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0815t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0816u f10311a;

    public /* synthetic */ C0815t(C0816u c0816u) {
        this.f10311a = c0816u;
    }

    public final void a(float f5) {
        B4.b bVar = InterfaceC0818w.b8;
        C0816u c0816u = this.f10311a;
        x xVar = c0816u.f10318g;
        if (f5 >= 1.0f) {
            xVar.notifyListeners(bVar, false);
            return;
        }
        long totalDurationMillis = xVar.getTotalDurationMillis();
        x xVarG = ((F) xVar).g(0);
        x xVar2 = xVarG.mCloneParent;
        xVarG.mCloneParent = null;
        xVar.setCurrentPlayTimeMillis(-1L, c0816u.f10312a);
        xVar.setCurrentPlayTimeMillis(totalDurationMillis, -1L);
        c0816u.f10312a = totalDurationMillis;
        RunnableC0755d runnableC0755d = c0816u.f10317f;
        if (runnableC0755d != null) {
            runnableC0755d.run();
        }
        xVar.mAnimators.clear();
        if (xVar2 != null) {
            xVar2.notifyListeners(bVar, true);
        }
    }
}
