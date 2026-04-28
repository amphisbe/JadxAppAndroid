package n2;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f34874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34876d;

    public a(Context context) {
        this.f34873a = context;
        Bitmap.Config[] configArr = u2.g.f37762a;
        double d9 = 0.2d;
        try {
            Object systemService = C.h.getSystemService(context, ActivityManager.class);
            Intrinsics.checkNotNull(systemService);
            if (((ActivityManager) systemService).isLowRamDevice()) {
                d9 = 0.15d;
            }
        } catch (Exception unused) {
        }
        this.f34874b = d9;
        this.f34875c = true;
        this.f34876d = true;
    }
}
