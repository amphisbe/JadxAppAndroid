package kotlin.jvm.internal;

import ba.InterfaceC0999d;
import ba.InterfaceC1001f;
import ea.r;

/* JADX INFO: loaded from: classes4.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(InterfaceC1001f interfaceC1001f, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((ClassBasedDeclarationContainer) interfaceC1001f).getJClass(), str, str2, !(interfaceC1001f instanceof InterfaceC0999d) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference0
    public Object get() {
        return ((r) getGetter()).call(new Object[0]);
    }

    public PropertyReference0Impl(Class cls, String str, String str2, int i7) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i7);
    }

    public PropertyReference0Impl(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }
}
