package ea;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import ka.InterfaceC3787B;
import ka.InterfaceC3811f;
import ka.InterfaceC3816k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import na.C4072j;
import pa.C4226b;

/* JADX INFO: renamed from: ea.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3401s implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3379A f31609b;

    public /* synthetic */ C3401s(C3379A c3379a, int i7) {
        this.f31608a = i7;
        this.f31609b = c3379a;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [J9.g, java.lang.Object] */
    @Override // W9.a
    public final Object invoke() {
        C4072j c4072jO;
        C3379A this$0 = this.f31609b;
        switch (this.f31608a) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return new C3405w(this$0);
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                int i7 = C3379A.f31472d;
                Ia.b bVarP = this$0.p();
                C3405w c3405w = (C3405w) this$0.f31474c.getValue();
                c3405w.getClass();
                ba.z zVar = D.f31480b[0];
                Object objInvoke = c3405w.f31481a.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
                pa.f fVar = (pa.f) objInvoke;
                InterfaceC3787B interfaceC3787B = fVar.f36098a.f7996b;
                boolean z3 = bVarP.f4104c;
                Class cls = this$0.f31473b;
                InterfaceC3811f interfaceC3811fB = (z3 && cls.isAnnotationPresent(Metadata.class)) ? fVar.f36098a.b(bVarP) : Yb.l.R(interfaceC3787B, bVarP);
                if (interfaceC3811fB != null) {
                    return interfaceC3811fB;
                }
                if (cls.isSynthetic()) {
                    c4072jO = C3379A.o(bVarP, fVar);
                } else {
                    C4226b c4226bG = C8.a.g(cls);
                    Ca.a aVar = c4226bG != null ? (Ca.a) c4226bG.f36092b.f1041d : null;
                    switch (aVar == null ? -1 : AbstractC3406x.f31635a[aVar.ordinal()]) {
                        case -1:
                        case 6:
                            throw new V9.a("Unresolved class: " + cls + " (kind = " + aVar + ')');
                        case 0:
                        default:
                            throw new A0.f();
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            c4072jO = C3379A.o(bVarP, fVar);
                            break;
                        case 5:
                            throw new V9.a("Unknown class: " + cls + " (kind = " + aVar + ')');
                    }
                }
                return c4072jO;
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.g(this$0.getDescriptor().f().v(), E.f31482a);
            case 3:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Sa.o oVarX = this$0.getDescriptor().X();
                Intrinsics.checkNotNullExpressionValue(oVarX, "getStaticScope(...)");
                return this$0.g(oVarX, E.f31482a);
            case 4:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.g(this$0.getDescriptor().f().v(), E.f31483b);
            case 5:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Sa.o oVarX2 = this$0.getDescriptor().X();
                Intrinsics.checkNotNullExpressionValue(oVarX2, "getStaticScope(...)");
                return this$0.g(oVarX2, E.f31483b);
            case 6:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.f31473b.isAnonymousClass()) {
                    return null;
                }
                Ia.b bVarP2 = this$0.p();
                if (bVarP2.f4104c) {
                    return null;
                }
                return bVarP2.a().b();
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Collection collectionD = this$0.d();
                ArrayList arrayList = new ArrayList(K9.q.k0(collectionD, 10));
                Iterator it = collectionD.iterator();
                while (it.hasNext()) {
                    arrayList.add(new I(this$0, (InterfaceC3816k) it.next()));
                }
                return arrayList;
        }
    }
}
