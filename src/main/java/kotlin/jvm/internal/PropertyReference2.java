package kotlin.jvm.internal;

import ba.InterfaceC0998c;
import ba.x;
import ba.y;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PropertyReference2 extends PropertyReference implements y {
    public PropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0998c computeReflected() {
        return Reflection.property2(this);
    }

    public abstract /* synthetic */ Object get(Object obj, Object obj2);

    @Override // ba.y
    public Object getDelegate(Object obj, Object obj2) {
        return ((y) getReflected()).getDelegate(obj, obj2);
    }

    @Override // W9.p
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    public PropertyReference2(Class cls, String str, String str2, int i7) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i7);
    }

    @Override // kotlin.jvm.internal.PropertyReference, ba.z
    public x getGetter() {
        return ((y) getReflected()).getGetter();
    }
}
