package fa;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fa.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3477A implements InterfaceC3487g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f31933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f31934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f31935c;

    public AbstractC3477A(Method method, List list) {
        this.f31933a = method;
        this.f31934b = list;
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        this.f31935c = returnType;
    }

    @Override // fa.InterfaceC3487g
    public final List a() {
        return this.f31934b;
    }

    @Override // fa.InterfaceC3487g
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // fa.InterfaceC3487g
    public final Type getReturnType() {
        return this.f31935c;
    }
}
