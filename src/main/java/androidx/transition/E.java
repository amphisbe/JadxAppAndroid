package androidx.transition;

/* JADX INFO: loaded from: classes.dex */
public final class E extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f10239b;

    public /* synthetic */ E() {
        this.f10238a = 1;
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public void d(x xVar) {
        switch (this.f10238a) {
            case 1:
                F f5 = (F) this.f10239b;
                if (!f5.f10243d) {
                    f5.start();
                    f5.f10243d = true;
                }
                break;
        }
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public void e(x xVar) {
        switch (this.f10238a) {
            case 1:
                F f5 = (F) this.f10239b;
                int i7 = f5.f10242c - 1;
                f5.f10242c = i7;
                if (i7 == 0) {
                    f5.f10243d = false;
                    f5.end();
                }
                xVar.removeListener(this);
                break;
            case 2:
                this.f10239b.runAnimators();
                xVar.removeListener(this);
                break;
        }
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public void f(x xVar) {
        switch (this.f10238a) {
            case 0:
                F f5 = (F) this.f10239b;
                f5.f10240a.remove(xVar);
                if (!f5.hasAnimators()) {
                    f5.notifyListeners(InterfaceC0818w.c8, false);
                    f5.mEnded = true;
                    f5.notifyListeners(InterfaceC0818w.b8, false);
                }
                break;
        }
    }

    public /* synthetic */ E(x xVar, int i7) {
        this.f10238a = i7;
        this.f10239b = xVar;
    }
}
