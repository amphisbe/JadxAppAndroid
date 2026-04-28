package ja;

import K9.t;
import Va.A;
import ba.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import ma.InterfaceC3927b;
import ma.InterfaceC3929d;

/* JADX INFO: renamed from: ja.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3722j extends ha.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ z[] f33474h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C3722j.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ha.l f33475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ya.i f33476g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3722j(Ya.l storageManager) {
        super(storageManager);
        EnumC3720h kind = EnumC3720h.f33471a;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f33476g = new Ya.i(storageManager, new A(8, this, storageManager));
    }

    public final C3728p I() {
        return (C3728p) U8.b.v(this.f33476g, f33474h[0]);
    }

    @Override // ha.i
    public final InterfaceC3927b d() {
        return I();
    }

    @Override // ha.i
    public final Iterable l() {
        Iterable iterableL = super.l();
        Intrinsics.checkNotNullExpressionValue(iterableL, "getClassDescriptorFactories(...)");
        Ya.l lVar = this.f32840d;
        Intrinsics.checkNotNullExpressionValue(lVar, "getStorageManager(...)");
        na.z zVarK = k();
        Intrinsics.checkNotNullExpressionValue(zVarK, "getBuiltInsModule(...)");
        return t.P0(iterableL, new C3719g(lVar, zVarK));
    }

    @Override // ha.i
    public final InterfaceC3929d p() {
        return I();
    }
}
