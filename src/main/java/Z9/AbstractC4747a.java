package z9;

import M.C0591y;
import android.animation.ArgbEvaluator;
import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4747a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0591y f39939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f39940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f39941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f39942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArgbEvaluator f39943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A9.a f39944f;

    public AbstractC4747a(A9.a mIndicatorOptions) {
        Intrinsics.checkParameterIsNotNull(mIndicatorOptions, "mIndicatorOptions");
        this.f39944f = mIndicatorOptions;
        Paint paint = new Paint();
        this.f39942d = paint;
        paint.setAntiAlias(true);
        this.f39939a = new C0591y();
        int i7 = mIndicatorOptions.f255c;
        if (i7 == 4 || i7 == 5) {
            this.f39943e = new ArgbEvaluator();
        }
    }

    public int b() {
        return ((int) this.f39944f.a()) + 3;
    }
}
