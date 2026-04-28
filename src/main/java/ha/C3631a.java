package ha;

import java.util.ServiceLoader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ha.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3631a implements W9.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3631a f32821b = new C3631a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3631a f32822c = new C3631a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32823a;

    public /* synthetic */ C3631a(int i7) {
        this.f32823a = i7;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f32823a) {
            case 0:
                C3632b c3632b = C3632b.f32824a;
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(InterfaceC3633c.class, InterfaceC3633c.class.getClassLoader());
                Intrinsics.checkNotNull(serviceLoaderLoad);
                InterfaceC3633c interfaceC3633c = (InterfaceC3633c) K9.t.D0(serviceLoaderLoad);
                if (interfaceC3633c != null) {
                    return interfaceC3633c;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            default:
                C3635e c3635e = new C3635e(new Ya.l("DefaultBuiltIns"));
                c3635e.c(false);
                return c3635e;
        }
    }
}
