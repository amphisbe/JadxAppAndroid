package ea;

import Za.AbstractC0685y;
import a.AbstractC0687a;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import ka.InterfaceC3800O;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import na.C4061Q;
import qa.AbstractC4285c;

/* JADX INFO: renamed from: ea.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3383b implements W9.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3383b f31523b = new C3383b(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3383b f31524c = new C3383b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3383b f31525d = new C3383b(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3383b f31526e = new C3383b(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3383b f31527f = new C3383b(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3383b f31528g = new C3383b(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C3383b f31529h = new C3383b(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C3383b f31530i = new C3383b(7);
    public static final C3383b j = new C3383b(8);
    public static final C3383b k = new C3383b(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C3383b f31531l = new C3383b(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C3383b f31532m = new C3383b(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31533a;

    public /* synthetic */ C3383b(int i7) {
        this.f31533a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        K9.w wVar = K9.w.f4882a;
        switch (this.f31533a) {
            case 0:
                Class it = (Class) obj;
                Za.J j9 = AbstractC3385c.f31536a;
                Intrinsics.checkNotNullParameter(it, "it");
                return new C3379A(it);
            case 1:
                Class it2 = (Class) obj;
                Za.J j10 = AbstractC3385c.f31536a;
                Intrinsics.checkNotNullParameter(it2, "it");
                return new V(it2);
            case 2:
                Class it3 = (Class) obj;
                Za.J j11 = AbstractC3385c.f31536a;
                Intrinsics.checkNotNullParameter(it3, "it");
                return AbstractC0687a.g(AbstractC3385c.a(it3), wVar, false, wVar);
            case 3:
                Class it4 = (Class) obj;
                Za.J j12 = AbstractC3385c.f31536a;
                Intrinsics.checkNotNullParameter(it4, "it");
                return AbstractC0687a.g(AbstractC3385c.a(it4), wVar, true, wVar);
            case 4:
                Za.J j13 = AbstractC3385c.f31536a;
                Intrinsics.checkNotNullParameter((Class) obj, "it");
                return new ConcurrentHashMap();
            case 5:
                Class<?> returnType = ((Method) obj).getReturnType();
                Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                return AbstractC4285c.b(returnType);
            case 6:
                Class cls = (Class) obj;
                Intrinsics.checkNotNull(cls);
                return AbstractC4285c.b(cls);
            case 7:
                InterfaceC3800O descriptor = (InterfaceC3800O) obj;
                mb.j jVar = G.f31485a;
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                return Ka.f.f4911c.w(descriptor) + " | " + z0.b(descriptor).d();
            case 8:
                InterfaceC3827v descriptor2 = (InterfaceC3827v) obj;
                mb.j jVar2 = G.f31485a;
                Intrinsics.checkNotNullParameter(descriptor2, "descriptor");
                return Ka.f.f4911c.w(descriptor2) + " | " + z0.c(descriptor2).e();
            case 9:
                Ka.i iVar = y0.f31636a;
                AbstractC0685y type = ((C4061Q) obj).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                return y0.d(type);
            case 10:
                Ka.i iVar2 = y0.f31636a;
                AbstractC0685y type2 = ((C4061Q) obj).getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                return y0.d(type2);
            default:
                Class cls2 = (Class) obj;
                Intrinsics.checkNotNull(cls2);
                return AbstractC4285c.b(cls2);
        }
    }
}
