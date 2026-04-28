package gb;

import a.AbstractC0687a;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gb.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3554r extends AbstractC0687a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f32446b;

    static {
        Ia.f fVar = AbstractC3555s.f32455i;
        C3549m c3549m = C3549m.f32437e;
        C3545i c3545i = new C3545i(fVar, new InterfaceC3541e[]{c3549m, new C3560x(1)});
        C3545i c3545i2 = new C3545i(AbstractC3555s.j, new InterfaceC3541e[]{c3549m, new C3560x(2)}, C3544h.f32421e);
        Ia.f fVar2 = AbstractC3555s.f32447a;
        C3548l c3548l = C3548l.f32434c;
        C3560x c3560x = new C3560x(2);
        C3548l c3548l2 = C3548l.f32433b;
        C3545i c3545i3 = new C3545i(fVar2, new InterfaceC3541e[]{c3549m, c3548l, c3560x, c3548l2});
        C3545i c3545i4 = new C3545i(AbstractC3555s.f32448b, new InterfaceC3541e[]{c3549m, c3548l, new C3560x(3), c3548l2});
        C3545i c3545i5 = new C3545i(AbstractC3555s.f32449c, new InterfaceC3541e[]{c3549m, c3548l, new C3560x(), c3548l2});
        C3545i c3545i6 = new C3545i(AbstractC3555s.f32453g, new InterfaceC3541e[]{c3549m});
        Ia.f fVar3 = AbstractC3555s.f32452f;
        C3561y c3561y = C3561y.f32473e;
        C3556t c3556t = C3556t.f32465c;
        C3545i c3545i7 = new C3545i(fVar3, new InterfaceC3541e[]{c3549m, c3561y, c3548l, c3556t});
        Ia.f fVar4 = AbstractC3555s.f32454h;
        C3561y c3561y2 = C3561y.f32472d;
        C3545i c3545i8 = new C3545i(fVar4, new InterfaceC3541e[]{c3549m, c3561y2});
        C3545i c3545i9 = new C3545i(AbstractC3555s.k, new InterfaceC3541e[]{c3549m, c3561y2});
        C3545i c3545i10 = new C3545i(AbstractC3555s.f32456l, new InterfaceC3541e[]{c3549m, c3561y2, c3556t});
        C3545i c3545i11 = new C3545i(AbstractC3555s.f32460p, new InterfaceC3541e[]{c3549m, c3561y, c3548l});
        C3545i c3545i12 = new C3545i(AbstractC3555s.f32461q, new InterfaceC3541e[]{c3549m, c3561y, c3548l});
        C3545i c3545i13 = new C3545i(AbstractC3555s.f32450d, new InterfaceC3541e[]{C3549m.f32436d}, C3544h.f32422f);
        C3545i c3545i14 = new C3545i(AbstractC3555s.f32451e, new InterfaceC3541e[]{c3549m, C3557u.f32466c, c3561y, c3548l});
        C3545i c3545i15 = new C3545i(AbstractC3555s.f32463s, new InterfaceC3541e[]{c3549m, c3561y, c3548l});
        C3545i c3545i16 = new C3545i(AbstractC3555s.f32462r, new InterfaceC3541e[]{c3549m, c3561y2});
        C3545i c3545i17 = new C3545i(K9.p.f0(AbstractC3555s.f32458n, AbstractC3555s.f32459o), new InterfaceC3541e[]{c3549m}, C3544h.f32423g);
        C3545i c3545i18 = new C3545i(AbstractC3555s.f32464t, new InterfaceC3541e[]{c3549m, C3558v.f32467c, c3561y, c3548l});
        mb.j regex = AbstractC3555s.f32457m;
        InterfaceC3541e[] checks = {c3549m, c3561y2};
        C3544h additionalChecks = C3544h.f32419c;
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
        f32446b = K9.p.f0(c3545i, c3545i2, c3545i3, c3545i4, c3545i5, c3545i6, c3545i7, c3545i8, c3545i9, c3545i10, c3545i11, c3545i12, c3545i13, c3545i14, c3545i15, c3545i16, c3545i17, c3545i18, new C3545i(null, regex, null, additionalChecks, (InterfaceC3541e[]) Arrays.copyOf(checks, 2)));
    }
}
