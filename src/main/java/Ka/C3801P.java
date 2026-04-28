package ka;

import ab.C0716f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.AbstractC4064b;

/* JADX INFO: renamed from: ka.P, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3801P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4064b f33981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.l f33982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.i f33983c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f33980e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C3801P.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3804T f33979d = new C3804T(6);

    public C3801P(AbstractC4064b abstractC4064b, Ya.o oVar, W9.l lVar) {
        this.f33981a = abstractC4064b;
        this.f33982b = lVar;
        Ka.g gVar = new Ka.g(this, 21);
        Ya.l lVar2 = (Ya.l) oVar;
        lVar2.getClass();
        this.f33983c = new Ya.i(lVar2, gVar);
    }

    public final Sa.o a(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC3787B moduleDescriptor = Pa.e.j(this.f33981a);
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        return (Sa.o) U8.b.v(this.f33983c, f33980e[0]);
    }
}
