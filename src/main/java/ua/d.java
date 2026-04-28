package ua;

import W9.l;
import Za.AbstractC0685y;
import a5.AbstractC0702b;
import ha.o;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;
import na.C4061Q;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f37879a = new d();

    @Override // W9.l
    public final Object invoke(Object obj) {
        AbstractC0685y type;
        InterfaceC3787B module = (InterfaceC3787B) obj;
        Object obj2 = e.f37880a;
        Intrinsics.checkNotNullParameter(module, "module");
        C4061Q c4061qP = AbstractC0702b.p(c.f37876b, module.c().i(o.f32908t));
        return (c4061qP == null || (type = c4061qP.getType()) == null) ? bb.l.c(bb.k.f11880C, new String[0]) : type;
    }
}
