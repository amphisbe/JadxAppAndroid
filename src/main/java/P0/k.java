package P0;

import A0.A;
import F0.r;
import android.hardware.display.DisplayManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j, DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayManager f6243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f6244b;

    public k(DisplayManager displayManager) {
        this.f6243a = displayManager;
    }

    @Override // P0.j
    public final void a(r rVar) {
        this.f6244b = rVar;
        Handler handlerL = A.l(null);
        DisplayManager displayManager = this.f6243a;
        displayManager.registerDisplayListener(this, handlerL);
        rVar.g(displayManager.getDisplay(0));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i7) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i7) {
        r rVar = this.f6244b;
        if (rVar == null || i7 != 0) {
            return;
        }
        rVar.g(this.f6243a.getDisplay(0));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i7) {
    }

    @Override // P0.j
    public final void x() {
        this.f6243a.unregisterDisplayListener(this);
        this.f6244b = null;
    }
}
