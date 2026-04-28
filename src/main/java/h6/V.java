package h6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class V implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f32685a;

    public V(Object[] objArr) {
        this.f32685a = objArr;
    }

    public Object readResolve() {
        Object[] objArr = this.f32685a;
        int length = objArr.length;
        return length != 0 ? length != 1 ? W.m(objArr.length, (Object[]) objArr.clone()) : new z0(objArr[0]) : r0.j;
    }
}
