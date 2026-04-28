package Fb;

import Eb.C0430b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Cb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f3085b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f3086c = "kotlinx.serialization.json.JsonArray";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0430b f3087a;

    public d() {
        m element = m.f3119a;
        Intrinsics.checkNotNullParameter(element, "elementSerializer");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(element, "element");
        Cb.g elementDesc = element.getDescriptor();
        Intrinsics.checkNotNullParameter(elementDesc, "elementDesc");
        this.f3087a = new C0430b(elementDesc, 1);
    }

    @Override // Cb.g
    public final boolean b() {
        this.f3087a.getClass();
        return false;
    }

    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f3087a.c(name);
    }

    @Override // Cb.g
    public final int d() {
        this.f3087a.getClass();
        return 1;
    }

    @Override // Cb.g
    public final String e(int i7) {
        this.f3087a.getClass();
        return String.valueOf(i7);
    }

    @Override // Cb.g
    public final List f(int i7) {
        this.f3087a.f(i7);
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public final Cb.g g(int i7) {
        return this.f3087a.g(i7);
    }

    @Override // Cb.g
    public final List getAnnotations() {
        this.f3087a.getClass();
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public final U8.b getKind() {
        this.f3087a.getClass();
        return Cb.m.f1096d;
    }

    @Override // Cb.g
    public final String h() {
        return f3086c;
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        this.f3087a.i(i7);
        return false;
    }

    @Override // Cb.g
    public final boolean isInline() {
        this.f3087a.getClass();
        return false;
    }
}
