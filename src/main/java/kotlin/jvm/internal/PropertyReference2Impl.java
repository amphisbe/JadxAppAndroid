package kotlin.jvm.internal;

import ba.InterfaceC0999d;
import ba.InterfaceC1001f;
import ea.r;

/* JADX INFO: loaded from: classes4.dex */
public class PropertyReference2Impl extends PropertyReference2 {
    public PropertyReference2Impl(InterfaceC1001f interfaceC1001f, String str, String str2) {
        super(((ClassBasedDeclarationContainer) interfaceC1001f).getJClass(), str, str2, !(interfaceC1001f instanceof InterfaceC0999d) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference2
    public Object get(Object obj, Object obj2) {
        return ((r) getGetter()).call(obj, obj2);
    }

    public PropertyReference2Impl(Class cls, String str, String str2, int i7) {
        super(cls, str, str2, i7);
    }
}
