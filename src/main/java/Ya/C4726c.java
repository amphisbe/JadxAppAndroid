package ya;

import Za.P;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import qa.p;

/* JADX INFO: renamed from: ya.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4726c implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.f f39817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W f39818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4724a f39819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P f39820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f39821e;

    public C4726c(a2.f fVar, W w9, C4724a c4724a, P p7, p pVar) {
        this.f39817a = fVar;
        this.f39818b = w9;
        this.f39819c = c4724a;
        this.f39820d = p7;
        this.f39821e = pVar;
    }

    @Override // W9.a
    public final Object invoke() {
        a2.f this$0 = this.f39817a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        W parameter = this.f39818b;
        Intrinsics.checkNotNullParameter(parameter, "$parameter");
        C4724a attr = this.f39819c;
        Intrinsics.checkNotNullParameter(attr, "$attr");
        P constructor = this.f39820d;
        Intrinsics.checkNotNullParameter(constructor, "$constructor");
        p javaType = this.f39821e;
        Intrinsics.checkNotNullParameter(javaType, "$javaType");
        com.facebook.applinks.a aVar = (com.facebook.applinks.a) this$0.f9078d;
        InterfaceC3814i interfaceC3814iD = constructor.d();
        return aVar.I(parameter, C4724a.a(C4724a.a(attr, null, false, null, interfaceC3814iD != null ? interfaceC3814iD.f() : null, 31), null, javaType.d(), null, null, 59));
    }
}
