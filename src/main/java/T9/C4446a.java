package t9;

import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import d4.C3303a;
import v9.C4533a;

/* JADX INFO: renamed from: t9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4446a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f37495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3303a f37496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CompositePageTransformer f37497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MarginPageTransformer f37498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewPager2.PageTransformer f37499e;

    public C4446a() {
        b bVar = new b();
        this.f37495a = bVar;
        this.f37496b = new C3303a(bVar, 25);
        this.f37497c = new CompositePageTransformer();
    }

    public final b a() {
        if (this.f37495a == null) {
            this.f37495a = new b();
        }
        return this.f37495a;
    }

    public final void b(float f5, boolean z3) {
        ViewPager2.PageTransformer pageTransformer = this.f37499e;
        CompositePageTransformer compositePageTransformer = this.f37497c;
        if (pageTransformer != null) {
            compositePageTransformer.removeTransformer(pageTransformer);
        }
        if (z3) {
            this.f37495a.getClass();
            this.f37499e = new C4533a(f5);
        } else {
            this.f37495a.getClass();
            this.f37499e = new v9.b(f5);
        }
        compositePageTransformer.addTransformer(this.f37499e);
    }
}
