package ea;

import a5.AbstractC0702b;
import java.util.ArrayList;
import java.util.Collection;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3402t implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3405w f31615b;

    public /* synthetic */ C3402t(C3405w c3405w, int i7) {
        this.f31614a = i7;
        this.f31615b = c3405w;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31614a) {
            case 0:
                C3405w this$0 = this.f31615b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.getClass();
                ba.z[] zVarArr = C3405w.f31624o;
                ba.z zVar = zVarArr[9];
                Object objInvoke = this$0.f31630h.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
                ba.z zVar2 = zVarArr[11];
                Object objInvoke2 = this$0.j.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke2, "getValue(...)");
                return K9.t.Q0((Collection) objInvoke2, (Collection) objInvoke);
            case 1:
                C3405w this$02 = this.f31615b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.getClass();
                ba.z[] zVarArr2 = C3405w.f31624o;
                ba.z zVar3 = zVarArr2[10];
                Object objInvoke3 = this$02.f31631i.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke3, "getValue(...)");
                ba.z zVar4 = zVarArr2[12];
                Object objInvoke4 = this$02.k.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke4, "getValue(...)");
                return K9.t.Q0((Collection) objInvoke4, (Collection) objInvoke3);
            case 2:
                C3405w this$03 = this.f31615b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.getClass();
                ba.z[] zVarArr3 = C3405w.f31624o;
                ba.z zVar5 = zVarArr3[9];
                Object objInvoke5 = this$03.f31630h.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke5, "getValue(...)");
                ba.z zVar6 = zVarArr3[10];
                Object objInvoke6 = this$03.f31631i.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke6, "getValue(...)");
                return K9.t.Q0((Collection) objInvoke6, (Collection) objInvoke5);
            case 3:
                C3405w this$04 = this.f31615b;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                this$04.getClass();
                ba.z[] zVarArr4 = C3405w.f31624o;
                ba.z zVar7 = zVarArr4[13];
                Object objInvoke7 = this$04.f31632l.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke7, "getValue(...)");
                ba.z zVar8 = zVarArr4[14];
                Object objInvoke8 = this$04.f31633m.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke8, "getValue(...)");
                return K9.t.Q0((Collection) objInvoke8, (Collection) objInvoke7);
            case 4:
                C3405w this$05 = this.f31615b;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                return B0.d(this$05.a());
            case 5:
                C3405w this$06 = this.f31615b;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                Collection collectionR = AbstractC0702b.r(this$06.a().H(), null, 3);
                ArrayList<InterfaceC3817l> arrayList = new ArrayList();
                for (Object obj : collectionR) {
                    if (!La.e.m((InterfaceC3817l) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (InterfaceC3817l interfaceC3817l : arrayList) {
                    InterfaceC3811f interfaceC3811f = interfaceC3817l instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3817l : null;
                    Class clsK = interfaceC3811f != null ? B0.k(interfaceC3811f) : null;
                    C3379A c3379a = clsK != null ? new C3379A(clsK) : null;
                    if (c3379a != null) {
                        arrayList2.add(c3379a);
                    }
                }
                return arrayList2;
            default:
                C3405w this$07 = this.f31615b;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                Collection<InterfaceC3811f> collectionP = this$07.a().p();
                Intrinsics.checkNotNullExpressionValue(collectionP, "getSealedSubclasses(...)");
                ArrayList arrayList3 = new ArrayList();
                for (InterfaceC3811f interfaceC3811f2 : collectionP) {
                    Intrinsics.checkNotNull(interfaceC3811f2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class clsK2 = B0.k(interfaceC3811f2);
                    C3379A c3379a2 = clsK2 != null ? new C3379A(clsK2) : null;
                    if (c3379a2 != null) {
                        arrayList3.add(c3379a2);
                    }
                }
                return arrayList3;
        }
    }
}
