package ta;

import java.util.LinkedHashMap;
import k6.AbstractC3777b;
import ka.InterfaceC3809d;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import na.C4054J;
import na.C4061Q;

/* JADX INFO: renamed from: ta.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4452a implements W9.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4452a f37544b = new C4452a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4452a f37545c = new C4452a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4452a f37546d = new C4452a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4452a f37547e = new C4452a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4452a f37548f = new C4452a(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4452a f37549g = new C4452a(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C4452a f37550h = new C4452a(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C4452a f37551i = new C4452a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37552a;

    public /* synthetic */ C4452a(int i7) {
        this.f37552a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object extractNullability) {
        InterfaceC3809d interfaceC3809dB;
        String builtinSignature;
        boolean z3 = false;
        switch (this.f37552a) {
            case 0:
                LinkedHashMap linkedHashMap = C4455d.f37568c;
                Intrinsics.checkNotNullParameter(extractNullability, "$this$extractNullability");
                return Boolean.FALSE;
            case 1:
                InterfaceC3809d it = (InterfaceC3809d) extractNullability;
                int i7 = AbstractC4457f.f37572l;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(K9.t.v0(H.f37540f, fc.a.g(it)));
            case 2:
                InterfaceC3809d it2 = (InterfaceC3809d) extractNullability;
                int i9 = AbstractC4457f.f37572l;
                Intrinsics.checkNotNullParameter(it2, "it");
                if ((it2 instanceof InterfaceC3827v) && K9.t.v0(H.f37540f, fc.a.g(it2))) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 3:
                InterfaceC3809d it3 = (InterfaceC3809d) extractNullability;
                Intrinsics.checkNotNullParameter(it3, "it");
                return Boolean.valueOf(AbstractC3777b.o(it3));
            case 4:
                return ((C4061Q) extractNullability).getType();
            case 5:
                InterfaceC3809d it4 = (InterfaceC3809d) extractNullability;
                Intrinsics.checkNotNullParameter(it4, "it");
                return Boolean.valueOf(AbstractC3777b.o(Pa.e.k(it4)));
            case 6:
                InterfaceC3809d it5 = (InterfaceC3809d) extractNullability;
                Intrinsics.checkNotNullParameter(it5, "it");
                int i10 = AbstractC4456e.f37571l;
                C4054J functionDescriptor = (C4054J) it5;
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                if (ha.i.z(functionDescriptor) && Pa.e.b(functionDescriptor, new Aa.b(functionDescriptor, 21)) != null) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            default:
                InterfaceC3809d it6 = (InterfaceC3809d) extractNullability;
                Intrinsics.checkNotNullParameter(it6, "it");
                if (ha.i.z(it6)) {
                    int i11 = AbstractC4457f.f37572l;
                    Intrinsics.checkNotNullParameter(it6, "<this>");
                    EnumC4451E enumC4451E = null;
                    if (H.f37539e.contains(it6.getName()) && (interfaceC3809dB = Pa.e.b(it6, f37546d)) != null && (builtinSignature = fc.a.g(interfaceC3809dB)) != null) {
                        Intrinsics.checkNotNullParameter(builtinSignature, "builtinSignature");
                        enumC4451E = H.f37536b.contains(builtinSignature) ? EnumC4451E.f37525a : ((G) K9.F.y(H.f37538d, builtinSignature)) == G.f37529b ? EnumC4451E.f37527c : EnumC4451E.f37526b;
                    }
                    if (enumC4451E != null) {
                        z3 = true;
                    }
                }
                return Boolean.valueOf(z3);
        }
    }
}
