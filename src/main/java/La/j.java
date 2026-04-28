package La;

import a5.AbstractC0702b;
import java.util.Comparator;
import ka.InterfaceC3800O;
import ka.InterfaceC3811f;
import ka.InterfaceC3816k;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import ka.V;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f5420b = new j(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5421a;

    public /* synthetic */ j(int i7) {
        this.f5421a = i7;
    }

    public static int a(InterfaceC3817l interfaceC3817l) {
        if (e.m(interfaceC3817l)) {
            return 8;
        }
        if (interfaceC3817l instanceof InterfaceC3816k) {
            return 7;
        }
        if (interfaceC3817l instanceof InterfaceC3800O) {
            return ((InterfaceC3800O) interfaceC3817l).C() == null ? 6 : 5;
        }
        if (interfaceC3817l instanceof InterfaceC3827v) {
            return ((InterfaceC3827v) interfaceC3817l).C() == null ? 4 : 3;
        }
        if (interfaceC3817l instanceof InterfaceC3811f) {
            return 2;
        }
        return interfaceC3817l instanceof V ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numValueOf;
        switch (this.f5421a) {
            case 0:
                InterfaceC3817l interfaceC3817l = (InterfaceC3817l) obj;
                InterfaceC3817l interfaceC3817l2 = (InterfaceC3817l) obj2;
                int iA = a(interfaceC3817l2) - a(interfaceC3817l);
                if (iA != 0) {
                    numValueOf = Integer.valueOf(iA);
                } else if (e.m(interfaceC3817l) && e.m(interfaceC3817l2)) {
                    numValueOf = 0;
                } else {
                    int iCompareTo = interfaceC3817l.getName().f4115a.compareTo(interfaceC3817l2.getName().f4115a);
                    numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                return 0;
            default:
                return AbstractC0702b.i(Pa.e.g((InterfaceC3811f) obj).b(), Pa.e.g((InterfaceC3811f) obj2).b());
        }
    }
}
