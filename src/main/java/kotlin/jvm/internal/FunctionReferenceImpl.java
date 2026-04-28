package kotlin.jvm.internal;

import ba.InterfaceC0999d;
import ba.InterfaceC1001f;

/* JADX INFO: loaded from: classes4.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i7, InterfaceC1001f interfaceC1001f, String str, String str2) {
        super(i7, CallableReference.NO_RECEIVER, ((ClassBasedDeclarationContainer) interfaceC1001f).getJClass(), str, str2, !(interfaceC1001f instanceof InterfaceC0999d) ? 1 : 0);
    }

    public FunctionReferenceImpl(int i7, Class cls, String str, String str2, int i9) {
        super(i7, CallableReference.NO_RECEIVER, cls, str, str2, i9);
    }

    public FunctionReferenceImpl(int i7, Object obj, Class cls, String str, String str2, int i9) {
        super(i7, obj, cls, str, str2, i9);
    }
}
