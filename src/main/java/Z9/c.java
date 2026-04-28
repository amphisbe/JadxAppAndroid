package z9;

import android.graphics.Canvas;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AbstractC4747a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f39946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f39947h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(A9.a indicatorOptions, int i7) {
        super(indicatorOptions);
        this.f39947h = i7;
        Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
        this.f39946g = new RectF();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024d  */
    @Override // z9.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instruction units count: 811
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z9.c.a(android.graphics.Canvas):void");
    }

    public final void c(Canvas canvas, float f5, float f10) {
        switch (this.f39947h) {
            case 0:
                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                canvas.drawRect(this.f39946g, this.f39942d);
                break;
            default:
                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                canvas.drawRoundRect(this.f39946g, f5, f10, this.f39942d);
                break;
        }
    }
}
