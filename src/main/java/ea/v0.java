package ea;

import java.lang.ref.SoftReference;
import ka.InterfaceC3809d;

/* JADX INFO: loaded from: classes4.dex */
public final class v0 implements W9.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w0 f31621c = new w0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W9.a f31622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile SoftReference f31623b;

    public v0(InterfaceC3809d interfaceC3809d, W9.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
        }
        this.f31623b = null;
        this.f31622a = aVar;
        if (interfaceC3809d != null) {
            this.f31623b = new SoftReference(interfaceC3809d);
        }
    }

    @Override // W9.a
    public final Object invoke() {
        Object obj;
        SoftReference softReference = this.f31623b;
        Object obj2 = f31621c;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object objInvoke = this.f31622a.invoke();
        if (objInvoke != null) {
            obj2 = objInvoke;
        }
        this.f31623b = new SoftReference(obj2);
        return objInvoke;
    }
}
