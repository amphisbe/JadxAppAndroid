package kotlin.jvm.internal;

import H0.o;
import ba.InterfaceC0999d;
import ba.InterfaceC1001f;
import ea.r;

/* JADX INFO: loaded from: classes4.dex */
public class MutablePropertyReference0Impl extends MutablePropertyReference0 {
    public MutablePropertyReference0Impl(InterfaceC1001f interfaceC1001f, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((ClassBasedDeclarationContainer) interfaceC1001f).getJClass(), str, str2, !(interfaceC1001f instanceof InterfaceC0999d) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    public Object get() {
        return ((r) getGetter()).call(new Object[0]);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0, ba.InterfaceC1005j
    public void set(Object obj) throws o {
        ((r) getSetter()).call(obj);
    }

    public MutablePropertyReference0Impl(Class cls, String str, String str2, int i7) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i7);
    }

    public MutablePropertyReference0Impl(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }
}
