package gb;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.G;
import Za.K;
import Za.c0;
import Za.e0;
import a5.AbstractC0702b;
import java.util.Collection;
import java.util.List;
import ka.InterfaceC3787B;
import ka.InterfaceC3811f;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import na.C4061Q;
import va.C4538e;

/* JADX INFO: renamed from: gb.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3548l implements InterfaceC3541e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3548l f32433b = new C3548l(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3548l f32434c = new C3548l(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32435a;

    public /* synthetic */ C3548l(int i7) {
        this.f32435a = i7;
    }

    @Override // gb.InterfaceC3541e
    public final boolean a(C4538e functionDescriptor) {
        B bT;
        switch (this.f32435a) {
            case 0:
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                C4061Q c4061q = (C4061Q) functionDescriptor.w().get(1);
                ha.m mVar = ha.n.f32857d;
                Intrinsics.checkNotNull(c4061q);
                InterfaceC3787B module = Pa.e.j(c4061q);
                mVar.getClass();
                Intrinsics.checkNotNullParameter(module, "module");
                InterfaceC3811f interfaceC3811fR = Yb.l.R(module, ha.o.f32878R);
                if (interfaceC3811fR == null) {
                    bT = null;
                } else {
                    K.f8938b.getClass();
                    K k = K.f8939c;
                    List parameters = interfaceC3811fR.l().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                    Object objT0 = K9.t.T0(parameters);
                    Intrinsics.checkNotNullExpressionValue(objT0, "single(...)");
                    bT = AbstractC0664c.t(k, interfaceC3811fR, Yb.l.X(new G((W) objT0)));
                }
                if (bT == null) {
                    return false;
                }
                AbstractC0685y type = c4061q.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                Intrinsics.checkNotNullParameter(type, "<this>");
                if (type == null) {
                    c0.a(2);
                    throw null;
                }
                e0 e0VarG = c0.g(type, false);
                Intrinsics.checkNotNullExpressionValue(e0VarG, "makeNotNullable(...)");
                return com.bumptech.glide.e.w(bT, e0VarG);
            default:
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                List listW = functionDescriptor.w();
                Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                List<C4061Q> list = listW;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return true;
                }
                for (C4061Q c4061q2 : list) {
                    Intrinsics.checkNotNull(c4061q2);
                    if (Pa.e.a(c4061q2) || c4061q2.j != null) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // gb.InterfaceC3541e
    public final String b(C4538e c4538e) {
        switch (this.f32435a) {
        }
        return AbstractC0702b.v(this, c4538e);
    }

    @Override // gb.InterfaceC3541e
    public final String getDescription() {
        switch (this.f32435a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }
}
