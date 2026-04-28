package kotlin.jvm.internal;

import ba.InterfaceC0998c;
import ba.v;
import ba.w;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PropertyReference1 extends PropertyReference implements w {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0998c computeReflected() {
        return Reflection.property1(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // ba.w
    public Object getDelegate(Object obj) {
        return ((w) getReflected()).getDelegate(obj);
    }

    @Override // W9.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference, ba.z
    public v getGetter() {
        return ((w) getReflected()).getGetter();
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }
}
