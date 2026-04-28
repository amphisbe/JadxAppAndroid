package kotlin.jvm.internal;

import ba.InterfaceC0998c;
import ba.t;
import ba.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PropertyReference0 extends PropertyReference implements u {
    public PropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0998c computeReflected() {
        return Reflection.property0(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // ba.u
    public Object getDelegate() {
        return ((u) getReflected()).getDelegate();
    }

    @Override // W9.a
    public Object invoke() {
        return get();
    }

    public PropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference, ba.z
    public t getGetter() {
        return ((u) getReflected()).getGetter();
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }
}
