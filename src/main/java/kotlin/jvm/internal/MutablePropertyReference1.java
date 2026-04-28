package kotlin.jvm.internal;

import ba.InterfaceC0998c;
import ba.InterfaceC1006k;
import ba.InterfaceC1007l;
import ba.v;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements InterfaceC1007l {
    public MutablePropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0998c computeReflected() {
        return Reflection.mutableProperty1(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // ba.w
    public Object getDelegate(Object obj) {
        return ((InterfaceC1007l) getReflected()).getDelegate(obj);
    }

    @Override // W9.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public abstract /* synthetic */ void set(Object obj, Object obj2);

    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference, ba.z
    public v getGetter() {
        return ((InterfaceC1007l) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, ba.InterfaceC1010o
    public InterfaceC1006k getSetter() {
        return ((InterfaceC1007l) getReflected()).getSetter();
    }

    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }
}
