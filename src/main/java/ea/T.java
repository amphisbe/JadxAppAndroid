package ea;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final class T extends D {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f31503h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(T.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(T.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(T.class), "members", "getMembers()Ljava/util/Collection;"))};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v0 f31504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v0 f31505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f31506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f31507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f31508g;

    public T(V v10) {
        super(v10);
        this.f31504c = com.bumptech.glide.c.r(null, new P(v10, 1));
        this.f31505d = com.bumptech.glide.c.r(null, new Q(this, 0));
        J9.h hVar = J9.h.f4468b;
        this.f31506e = C8.a.k(hVar, new S(this, v10));
        this.f31507f = C8.a.k(hVar, new Q(this, 1));
        this.f31508g = com.bumptech.glide.c.r(null, new S(v10, this));
    }
}
