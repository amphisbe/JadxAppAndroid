package Fb;

import Eb.F;
import Eb.l0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements Cb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f3131b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f3132c = "kotlinx.serialization.json.JsonObject";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f3133a;

    public x() {
        AbstractC4550a.z(StringCompanionObject.INSTANCE);
        l0 l0Var = l0.f2514a;
        this.f3133a = AbstractC4550a.b(m.f3119a).f2443d;
    }

    @Override // Cb.g
    public final boolean b() {
        this.f3133a.getClass();
        return false;
    }

    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f3133a.c(name);
    }

    @Override // Cb.g
    public final int d() {
        this.f3133a.getClass();
        return 2;
    }

    @Override // Cb.g
    public final String e(int i7) {
        this.f3133a.getClass();
        return String.valueOf(i7);
    }

    @Override // Cb.g
    public final List f(int i7) {
        this.f3133a.f(i7);
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public final Cb.g g(int i7) {
        return this.f3133a.g(i7);
    }

    @Override // Cb.g
    public final List getAnnotations() {
        this.f3133a.getClass();
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public final U8.b getKind() {
        this.f3133a.getClass();
        return Cb.m.f1097e;
    }

    @Override // Cb.g
    public final String h() {
        return f3132c;
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        this.f3133a.i(i7);
        return false;
    }

    @Override // Cb.g
    public final boolean isInline() {
        this.f3133a.getClass();
        return false;
    }
}
