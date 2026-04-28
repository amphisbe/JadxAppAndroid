package d;

import android.window.BackEvent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3281b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f30896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f30897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f30898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30899d;

    public C3281b(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        C3280a c3280a = C3280a.f30895a;
        float fD = c3280a.d(backEvent);
        float fE = c3280a.e(backEvent);
        float fB = c3280a.b(backEvent);
        int iC = c3280a.c(backEvent);
        this.f30896a = fD;
        this.f30897b = fE;
        this.f30898c = fB;
        this.f30899d = iC;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat{touchX=");
        sb2.append(this.f30896a);
        sb2.append(", touchY=");
        sb2.append(this.f30897b);
        sb2.append(", progress=");
        sb2.append(this.f30898c);
        sb2.append(", swipeEdge=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f30899d, '}');
    }
}
