package kotlin.jvm.internal;

import ba.InterfaceC1003h;
import ba.InterfaceC1010o;
import ba.InterfaceC1014s;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MutablePropertyReference extends PropertyReference implements InterfaceC1010o {
    public MutablePropertyReference() {
    }

    @Override // kotlin.jvm.internal.PropertyReference, ba.z
    public abstract /* synthetic */ InterfaceC1014s getGetter();

    @Override // ba.InterfaceC1010o
    public abstract /* synthetic */ InterfaceC1003h getSetter();

    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }
}
