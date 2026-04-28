package kotlin.jvm.internal;

import ba.InterfaceC0998c;
import ba.InterfaceC1004i;
import ba.InterfaceC1005j;
import ba.t;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements InterfaceC1005j {
    public MutablePropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0998c computeReflected() {
        return Reflection.mutableProperty0(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // ba.u
    public Object getDelegate() {
        return ((InterfaceC1005j) getReflected()).getDelegate();
    }

    @Override // W9.a
    public Object invoke() {
        return get();
    }

    public abstract /* synthetic */ void set(Object obj);

    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference, ba.z
    public t getGetter() {
        return ((InterfaceC1005j) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, ba.InterfaceC1010o
    public InterfaceC1004i getSetter() {
        return ((InterfaceC1005j) getReflected()).getSetter();
    }

    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }
}
