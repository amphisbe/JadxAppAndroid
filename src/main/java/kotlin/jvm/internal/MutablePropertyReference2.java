package kotlin.jvm.internal;

import ba.InterfaceC0998c;
import ba.InterfaceC1008m;
import ba.InterfaceC1009n;
import ba.x;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MutablePropertyReference2 extends MutablePropertyReference implements InterfaceC1009n {
    public MutablePropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0998c computeReflected() {
        return Reflection.mutableProperty2(this);
    }

    public abstract /* synthetic */ Object get(Object obj, Object obj2);

    @Override // ba.y
    public Object getDelegate(Object obj, Object obj2) {
        return ((InterfaceC1009n) getReflected()).getDelegate(obj, obj2);
    }

    @Override // W9.p
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    public abstract /* synthetic */ void set(Object obj, Object obj2, Object obj3);

    public MutablePropertyReference2(Class cls, String str, String str2, int i7) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i7);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference, ba.z
    public x getGetter() {
        return ((InterfaceC1009n) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, ba.InterfaceC1010o
    public InterfaceC1008m getSetter() {
        return ((InterfaceC1009n) getReflected()).getSetter();
    }
}
