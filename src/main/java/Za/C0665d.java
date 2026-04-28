package Za;

import ab.C0716f;
import ab.InterfaceC0712b;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import ya.C4724a;
import ya.C4729f;

/* JADX INFO: renamed from: Za.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0665d implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8977e;

    public /* synthetic */ C0665d(int i7, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f8973a = i7;
        this.f8974b = obj;
        this.f8975c = obj2;
        this.f8976d = obj3;
        this.f8977e = obj4;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f8973a) {
            case 0:
                L runForkingPoint = (L) obj;
                AbstractCollection supertypesWithSameConstructor = (AbstractCollection) this.f8974b;
                Intrinsics.checkNotNullParameter(supertypesWithSameConstructor, "$supertypesWithSameConstructor");
                O state = (O) this.f8975c;
                Intrinsics.checkNotNullParameter(state, "$state");
                InterfaceC0712b this_with = (InterfaceC0712b) this.f8976d;
                Intrinsics.checkNotNullParameter(this_with, "$this_with");
                db.e superType = (db.e) this.f8977e;
                Intrinsics.checkNotNullParameter(superType, "$superType");
                Intrinsics.checkNotNullParameter(runForkingPoint, "$this$runForkingPoint");
                Iterator it = supertypesWithSameConstructor.iterator();
                while (it.hasNext()) {
                    C0666e block = new C0666e(state, this_with, (db.e) it.next(), superType);
                    runForkingPoint.getClass();
                    Intrinsics.checkNotNullParameter(block, "block");
                    if (!runForkingPoint.f8940a) {
                        runForkingPoint.f8940a = ((Boolean) block.invoke()).booleanValue();
                    }
                }
                break;
            case 1:
                C0716f kotlinTypeRefiner = (C0716f) obj;
                P constructor = (P) this.f8974b;
                Intrinsics.checkNotNullParameter(constructor, "$constructor");
                List arguments = (List) this.f8975c;
                Intrinsics.checkNotNullParameter(arguments, "$arguments");
                K attributes = (K) this.f8976d;
                Intrinsics.checkNotNullParameter(attributes, "$attributes");
                Sa.o memberScope = (Sa.o) this.f8977e;
                Intrinsics.checkNotNullParameter(memberScope, "$memberScope");
                Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
                InterfaceC3814i descriptor = constructor.d();
                if (descriptor != null) {
                    kotlinTypeRefiner.getClass();
                    Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                }
                break;
            default:
                C0716f kotlinTypeRefiner2 = (C0716f) obj;
                InterfaceC3811f declaration = (InterfaceC3811f) this.f8974b;
                Intrinsics.checkNotNullParameter(declaration, "$declaration");
                C4729f this$0 = (C4729f) this.f8975c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                B type = (B) this.f8976d;
                Intrinsics.checkNotNullParameter(type, "$type");
                C4724a attr = (C4724a) this.f8977e;
                Intrinsics.checkNotNullParameter(attr, "$attr");
                Intrinsics.checkNotNullParameter(kotlinTypeRefiner2, "kotlinTypeRefiner");
                Ia.b classId = Pa.e.f(declaration);
                if (classId != null) {
                    kotlinTypeRefiner2.getClass();
                    Intrinsics.checkNotNullParameter(classId, "classId");
                    break;
                }
                break;
        }
        return null;
    }

    public C0665d(Sa.o oVar, K k, P p7, List list, boolean z3) {
        this.f8973a = 1;
        this.f8974b = p7;
        this.f8975c = list;
        this.f8976d = k;
        this.f8977e = oVar;
    }
}
