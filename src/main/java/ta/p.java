package ta;

import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.util.HashMap;
import ka.AbstractC3822q;
import ka.C3804T;
import ka.C3821p;
import ka.InterfaceC3792G;
import ka.InterfaceC3809d;
import ka.InterfaceC3817l;
import ka.InterfaceC3820o;
import na.AbstractC4046B;
import oa.C4128a;
import oa.C4129b;
import oa.C4130c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3821p f37587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3821p f37588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3821p f37589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f37590d;

    static {
        C4128a c4128a = C4128a.f35547c;
        C3821p c3821p = new C3821p(c4128a, 9);
        f37587a = c3821p;
        C4130c c4130c = C4130c.f35549c;
        C3821p c3821p2 = new C3821p(c4130c, 10);
        f37588b = c3821p2;
        C4129b c4129b = C4129b.f35548c;
        C3821p c3821p3 = new C3821p(c4129b, 11);
        f37589c = c3821p3;
        HashMap map = new HashMap();
        f37590d = map;
        map.put(c4128a, c3821p);
        map.put(c4130c, c3821p2);
        map.put(c4129b, c3821p3);
    }

    public static /* synthetic */ void a(int i7) {
        String str = (i7 == 5 || i7 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 5 || i7 == 6) ? 2 : 3];
        switch (i7) {
            case 1:
                objArr[0] = IPortraitService.FROM;
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i7 == 5 || i7 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i7 == 2 || i7 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i7 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i7 != 5 && i7 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 5 && i7 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(C3804T c3804t, InterfaceC3820o interfaceC3820o, InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l == null) {
            a(1);
            throw null;
        }
        int i7 = La.e.f5410a;
        if (c(interfaceC3820o instanceof InterfaceC3809d ? La.e.t((InterfaceC3809d) interfaceC3820o) : interfaceC3820o, interfaceC3817l)) {
            return true;
        }
        return AbstractC3822q.f34019c.a(c3804t, interfaceC3820o, interfaceC3817l);
    }

    public static boolean c(InterfaceC3820o interfaceC3820o, InterfaceC3817l interfaceC3817l) {
        if (interfaceC3820o == null) {
            a(2);
            throw null;
        }
        if (interfaceC3817l == null) {
            a(3);
            throw null;
        }
        InterfaceC3792G interfaceC3792G = (InterfaceC3792G) La.e.i(interfaceC3820o, InterfaceC3792G.class, false);
        InterfaceC3792G interfaceC3792G2 = (InterfaceC3792G) La.e.i(interfaceC3817l, InterfaceC3792G.class, false);
        return (interfaceC3792G2 == null || interfaceC3792G == null || !((AbstractC4046B) interfaceC3792G).f35045e.equals(((AbstractC4046B) interfaceC3792G2).f35045e)) ? false : true;
    }
}
