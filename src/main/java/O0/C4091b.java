package o0;

import U5.k;
import android.view.View;

/* JADX INFO: renamed from: o0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4091b extends U8.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f35271c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4091b(int i7) {
        super(14);
        this.f35271c = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // U8.b
    public final void J(k kVar, float f5) {
        switch (this.f35271c) {
            case 0:
                ((View) kVar).setAlpha(f5);
                break;
            case 1:
                ((View) kVar).setScaleX(f5);
                break;
            case 2:
                ((View) kVar).setScaleY(f5);
                break;
            case 3:
                ((View) kVar).setRotation(f5);
                break;
            case 4:
                ((View) kVar).setRotationX(f5);
                break;
            default:
                ((View) kVar).setRotationY(f5);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // U8.b
    public final float u(k kVar) {
        switch (this.f35271c) {
            case 0:
                return ((View) kVar).getAlpha();
            case 1:
                return ((View) kVar).getScaleX();
            case 2:
                return ((View) kVar).getScaleY();
            case 3:
                return ((View) kVar).getRotation();
            case 4:
                return ((View) kVar).getRotationX();
            default:
                return ((View) kVar).getRotationY();
        }
    }
}
