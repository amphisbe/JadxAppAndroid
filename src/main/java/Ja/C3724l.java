package ja;

import java.util.List;
import ka.EnumC3808c;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.AbstractC3858e;
import la.C3860g;
import la.C3862i;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: ja.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3724l implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3728p f33480b;

    public /* synthetic */ C3724l(C3728p c3728p, int i7) {
        this.f33479a = i7;
        this.f33480b = c3728p;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        C3728p this$0 = this.f33480b;
        boolean z3 = false;
        switch (this.f33479a) {
            case 0:
                J9.j jVar = (J9.j) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(jVar, "<destruct>");
                String str = (String) jVar.f4471a;
                String str2 = (String) jVar.f4472b;
                List annotations = Yb.l.X(AbstractC3858e.a(this$0.f33491a.f35195d, AbstractC4549a.i("'", str, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str2, "()' stdlib extension instead"), AbstractC3879d.m(str2, "()"), "HIDDEN", false));
                Intrinsics.checkNotNullParameter(annotations, "annotations");
                return annotations.isEmpty() ? C3860g.f34179a : new C3862i(annotations, 0);
            default:
                InterfaceC3809d interfaceC3809d = (InterfaceC3809d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (interfaceC3809d.getKind() == EnumC3808c.f33990a) {
                    this$0.getClass();
                    InterfaceC3817l interfaceC3817lD = interfaceC3809d.d();
                    Intrinsics.checkNotNull(interfaceC3817lD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    InterfaceC3811f mutable = (InterfaceC3811f) interfaceC3817lD;
                    Intrinsics.checkNotNullParameter(mutable, "mutable");
                    String str3 = C3716d.f33449a;
                    if (C3716d.j.containsKey(La.e.g(mutable))) {
                        z3 = true;
                    }
                }
                return Boolean.valueOf(z3);
        }
    }
}
