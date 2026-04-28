package bb;

import K9.w;
import Za.P;
import com.applovin.impl.N;
import ha.C3635e;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f11875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f11876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11877c;

    public j(k kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f11875a = kind;
        this.f11876b = formatParams;
        b[] bVarArr = b.f11853a;
        String str = kind.f11906a;
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f11877c = N.m("[Error type: %s]", "format(...)", 1, new Object[]{N.m(str, "format(...)", objArrCopyOf.length, objArrCopyOf)});
    }

    @Override // Za.P
    public final ha.i c() {
        return (C3635e) C3635e.f32829f.getValue();
    }

    @Override // Za.P
    public final InterfaceC3814i d() {
        l.f11908a.getClass();
        return l.f11910c;
    }

    @Override // Za.P
    public final Collection e() {
        return w.f4882a;
    }

    @Override // Za.P
    public final boolean f() {
        return false;
    }

    @Override // Za.P
    public final List getParameters() {
        return w.f4882a;
    }

    public final String toString() {
        return this.f11877c;
    }
}
