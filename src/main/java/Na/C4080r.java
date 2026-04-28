package na;

import Za.AbstractC0685y;
import Za.X;
import java.util.LinkedHashMap;
import java.util.List;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3826u;
import ka.InterfaceC3827v;
import la.InterfaceC3861h;
import va.C4538e;

/* JADX INFO: renamed from: na.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4080r implements InterfaceC3826u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X f35132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC3817l f35133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC3786A f35134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3821p f35135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC3827v f35136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EnumC3808c f35137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f35138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f35139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C4082t f35140i;
    public C4082t j;
    public AbstractC0685y k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Ia.f f35141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f35142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f35146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public K9.w f35147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC3861h f35148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f35149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinkedHashMap f35150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Boolean f35151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f35152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ AbstractC4081s f35153x;

    public C4080r(AbstractC4081s abstractC4081s, X x3, InterfaceC3817l interfaceC3817l, EnumC3786A enumC3786A, C3821p c3821p, EnumC3808c enumC3808c, List list, List list2, C4082t c4082t, AbstractC0685y abstractC0685y) {
        if (x3 == null) {
            a(0);
            throw null;
        }
        if (interfaceC3817l == null) {
            a(1);
            throw null;
        }
        if (enumC3786A == null) {
            a(2);
            throw null;
        }
        if (c3821p == null) {
            a(3);
            throw null;
        }
        if (enumC3808c == null) {
            a(4);
            throw null;
        }
        if (list == null) {
            a(5);
            throw null;
        }
        if (list2 == null) {
            a(6);
            throw null;
        }
        if (abstractC0685y == null) {
            a(7);
            throw null;
        }
        this.f35153x = abstractC4081s;
        this.f35136e = null;
        this.j = abstractC4081s.j;
        this.f35142m = true;
        this.f35143n = false;
        this.f35144o = false;
        this.f35145p = false;
        this.f35146q = abstractC4081s.f35169s;
        this.f35147r = null;
        this.f35148s = null;
        this.f35149t = abstractC4081s.f35170t;
        this.f35150u = new LinkedHashMap();
        this.f35151v = null;
        this.f35152w = false;
        this.f35132a = x3;
        this.f35133b = interfaceC3817l;
        this.f35134c = enumC3786A;
        this.f35135d = c3821p;
        this.f35137f = enumC3808c;
        this.f35138g = list;
        this.f35139h = list2;
        this.f35140i = c4082t;
        this.k = abstractC0685y;
        this.f35141l = null;
    }

    public static /* synthetic */ void a(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                i9 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newContextReceiverParameters";
                break;
            case 7:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case 25:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i7) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case 15:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case 26:
                objArr[1] = "setContextReceiverParameters";
                break;
            case 27:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 28:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 29:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case 31:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 32:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 33:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 36:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case 40:
                objArr[1] = "putUserData";
                break;
            case 41:
                objArr[1] = "getSubstitution";
                break;
            case 42:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i7) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case 25:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                throw new IllegalStateException(str2);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u A(InterfaceC3811f interfaceC3811f) {
        if (interfaceC3811f != null) {
            this.f35133b = interfaceC3811f;
            return this;
        }
        a(8);
        throw null;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u B() {
        this.f35143n = true;
        return this;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3827v build() {
        return this.f35153x.I0(this);
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u c(List list) {
        if (list != null) {
            this.f35138g = list;
            return this;
        }
        a(19);
        throw null;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u d(C4082t c4082t) {
        this.j = c4082t;
        return this;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u h() {
        this.f35149t = true;
        return this;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u i() {
        this.f35142m = false;
        return this;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u j(Ia.f fVar) {
        if (fVar != null) {
            this.f35141l = fVar;
            return this;
        }
        a(17);
        throw null;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u k() {
        this.f35147r = K9.w.f4882a;
        return this;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u l(EnumC3808c enumC3808c) {
        if (enumC3808c != null) {
            this.f35137f = enumC3808c;
            return this;
        }
        a(14);
        throw null;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u m(C3821p c3821p) {
        if (c3821p != null) {
            this.f35135d = c3821p;
            return this;
        }
        a(12);
        throw null;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u n() {
        this.f35146q = true;
        return this;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u p(InterfaceC3861h interfaceC3861h) {
        if (interfaceC3861h != null) {
            this.f35148s = interfaceC3861h;
            return this;
        }
        a(35);
        throw null;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u s() {
        this.f35144o = true;
        return this;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u u() {
        this.f35150u.put(C4538e.f38349G, Boolean.TRUE);
        return this;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u y(AbstractC0685y abstractC0685y) {
        if (abstractC0685y != null) {
            this.k = abstractC0685y;
            return this;
        }
        a(23);
        throw null;
    }

    @Override // ka.InterfaceC3826u
    public final InterfaceC3826u z(EnumC3786A enumC3786A) {
        if (enumC3786A != null) {
            this.f35134c = enumC3786A;
            return this;
        }
        a(10);
        throw null;
    }
}
