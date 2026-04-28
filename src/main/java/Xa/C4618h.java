package xa;

import a5.AbstractC0702b;
import java.util.Comparator;
import ka.InterfaceC3811f;

/* JADX INFO: renamed from: xa.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4618h implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return AbstractC0702b.i(Pa.e.g((InterfaceC3811f) obj).b(), Pa.e.g((InterfaceC3811f) obj2).b());
    }
}
