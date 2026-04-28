package kotlin.jvm.internal;

import ba.InterfaceC0999d;
import ba.InterfaceC1001f;
import ea.r;

/* JADX INFO: loaded from: classes4.dex */
public class PropertyReference1Impl extends PropertyReference1 {
    public PropertyReference1Impl(InterfaceC1001f interfaceC1001f, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((ClassBasedDeclarationContainer) interfaceC1001f).getJClass(), str, str2, !(interfaceC1001f instanceof InterfaceC0999d) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference1
    public Object get(Object obj) {
        return ((r) getGetter()).call(obj);
    }

    public PropertyReference1Impl(Class cls, String str, String str2, int i7) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i7);
    }

    public PropertyReference1Impl(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }
}
