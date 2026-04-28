package T3;

import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W9.p f7539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.q f7540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7541c;

    public l(W9.p get, W9.q put) {
        Intrinsics.checkNotNullParameter(get, "get");
        Intrinsics.checkNotNullParameter(put, "put");
        this.f7539a = get;
        this.f7540b = put;
    }

    public final Object a(Object thisRef, ba.z property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Object obj = this.f7541c;
        if (obj != null) {
            return obj;
        }
        J9.n nVar = y.f7574a;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Object objInvoke = this.f7539a.invoke((MMKV) y.f7574a.getValue(), property.getName());
        this.f7541c = objInvoke;
        return objInvoke;
    }

    public final void b(Object thisRef, ba.z property, Object obj) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        J9.n nVar = y.f7574a;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        if (((Boolean) this.f7540b.invoke((MMKV) y.f7574a.getValue(), property.getName(), obj)).booleanValue()) {
            this.f7541c = obj;
        }
    }
}
