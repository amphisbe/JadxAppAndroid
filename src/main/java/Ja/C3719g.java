package ja;

import K9.y;
import Va.A;
import a5.AbstractC0702b;
import java.util.Collection;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import ma.InterfaceC3928c;
import na.C4072j;
import na.z;

/* JADX INFO: renamed from: ja.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3719g implements InterfaceC3928c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ia.f f33466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ia.b f33467h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f33468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.l f33469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.i f33470c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f33464e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C3719g.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3717e f33463d = new C3717e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ia.c f33465f = ha.p.f32924l;

    static {
        Ia.e eVar = ha.o.f32891c;
        Ia.f fVarF = eVar.f();
        Intrinsics.checkNotNullExpressionValue(fVarF, "shortName(...)");
        f33466g = fVarF;
        Ia.c topLevelFqName = eVar.g();
        Intrinsics.checkNotNullExpressionValue(topLevelFqName, "toSafe(...)");
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c cVarE = topLevelFqName.e();
        f33467h = new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
    }

    public C3719g(Ya.l storageManager, z moduleDescriptor) {
        C3718f computeContainingDeclaration = C3718f.f33462a;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(computeContainingDeclaration, "computeContainingDeclaration");
        this.f33468a = moduleDescriptor;
        this.f33469b = computeContainingDeclaration;
        this.f33470c = new Ya.i(storageManager, new A(7, this, storageManager));
    }

    @Override // ma.InterfaceC3928c
    public final Collection a(Ia.c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return Intrinsics.areEqual(packageFqName, f33465f) ? AbstractC0702b.A((C4072j) U8.b.v(this.f33470c, f33464e[0])) : y.f4884a;
    }

    @Override // ma.InterfaceC3928c
    public final InterfaceC3811f b(Ia.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (Intrinsics.areEqual(classId, f33467h)) {
            return (C4072j) U8.b.v(this.f33470c, f33464e[0]);
        }
        return null;
    }

    @Override // ma.InterfaceC3928c
    public final boolean c(Ia.c packageFqName, Ia.f name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.areEqual(name, f33466g) && Intrinsics.areEqual(packageFqName, f33465f);
    }
}
