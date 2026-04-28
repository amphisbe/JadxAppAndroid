package ob;

import kotlin.jvm.internal.Ref;
import o4.C4113f;
import vb.C4545e;

/* JADX INFO: renamed from: ob.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4165u {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final N9.i a(N9.i iVar, N9.i iVar2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) iVar.fold(bool, new C4113f(2))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar2.fold(bool, new C4113f(2))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return iVar.plus(iVar2);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = iVar2;
        N9.j jVar = N9.j.f5971a;
        N9.i iVar3 = (N9.i) iVar.fold(jVar, new C4113f(3));
        if (zBooleanValue2) {
            objectRef.element = ((N9.i) objectRef.element).fold(jVar, new C4113f(4));
        }
        return iVar3.plus((N9.i) objectRef.element);
    }

    public static final N9.i b(InterfaceC4131A interfaceC4131A, N9.i iVar) {
        N9.i iVarA = a(interfaceC4131A.getCoroutineContext(), iVar, true);
        C4545e c4545e = M.f35587a;
        return (iVarA == c4545e || iVarA.get(N9.e.f5970a) != null) ? iVarA : iVarA.plus(c4545e);
    }

    public static final H0 c(N9.d dVar, N9.i iVar, Object obj) {
        H0 h02 = null;
        if (!(dVar instanceof P9.d)) {
            return null;
        }
        if (iVar.get(I0.f35581a) != null) {
            P9.d callerFrame = (P9.d) dVar;
            while (true) {
                if ((callerFrame instanceof J) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                    break;
                }
                if (callerFrame instanceof H0) {
                    h02 = (H0) callerFrame;
                    break;
                }
            }
            if (h02 != null) {
                h02.d0(iVar, obj);
            }
        }
        return h02;
    }
}
