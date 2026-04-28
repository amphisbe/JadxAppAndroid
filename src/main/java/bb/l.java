package bb;

import K9.w;
import Za.P;
import a5.AbstractC0702b;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f11908a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f11909b = e.f11855a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f11910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f11911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f11912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f11913f;

    static {
        b[] bVarArr = b.f11853a;
        String str = String.format("<Error class: %s>", Arrays.copyOf(new Object[]{"unknown class"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Ia.f fVarG = Ia.f.g(str);
        Intrinsics.checkNotNullExpressionValue(fVarG, "special(...)");
        f11910c = new a(fVarG);
        f11911d = c(k.f11889h, new String[0]);
        f11912e = c(k.f11900u, new String[0]);
        f11913f = AbstractC0702b.A(new f());
    }

    public static final g a(h kind, boolean z3, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        if (!z3) {
            return new g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        }
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams2, "formatParams");
        return new m(kind, (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    public static final g b(h kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final i c(k kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        w arguments = w.f4882a;
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams2, "formatParams");
        return e(kind, arguments, d(kind, (String[]) Arrays.copyOf(formatParams2, formatParams2.length)), (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    public static j d(k kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new j(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static i e(k kind, List arguments, P typeConstructor, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new i(typeConstructor, b(h.f11864e, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final boolean f(InterfaceC3817l interfaceC3817l) {
        return interfaceC3817l != null && ((interfaceC3817l instanceof a) || (interfaceC3817l.d() instanceof a) || interfaceC3817l == f11909b);
    }
}
