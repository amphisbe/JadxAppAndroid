package w8;

import C1.p;
import android.view.ViewTreeObserver;
import android.view.Window;
import pa.C4227c;
import t8.RunnableC4445a;
import t8.f;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Window f38590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f38591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4227c f38592c;

    public b(Window window, int[] iArr, C4227c c4227c) {
        this.f38590a = window;
        this.f38591b = iArr;
        this.f38592c = c4227c;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws Throwable {
        int iA = c.a(this.f38590a);
        int[] iArr = this.f38591b;
        if (iArr[0] != iA) {
            C4227c c4227c = this.f38592c;
            f fVar = (f) c4227c.f36094b;
            fVar.getClass();
            if (iA == 0) {
                fVar.post(new p(c4227c, 28));
                fVar.f37483i = false;
            } else {
                a.f38589w = iA;
                fVar.post(new RunnableC4445a(fVar, 3));
                fVar.f37483i = true;
            }
            iArr[0] = iA;
        }
    }
}
