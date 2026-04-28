package Za;

import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: loaded from: classes4.dex */
public abstract class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f8960a = new V();

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public final Z c() {
        Z zE = Z.e(this);
        Intrinsics.checkNotNullExpressionValue(zE, "create(...)");
        return zE;
    }

    public InterfaceC3861h d(InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return annotations;
    }

    public abstract U e(AbstractC0685y abstractC0685y);

    public boolean f() {
        return this instanceof V;
    }

    public AbstractC0685y g(AbstractC0685y topLevelType, f0 position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return topLevelType;
    }
}
