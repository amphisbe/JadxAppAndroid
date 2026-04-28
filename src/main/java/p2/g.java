package p2;

import K9.F;
import K9.w;
import Pb.C;
import Pb.D;
import R0.G;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import java.util.LinkedHashMap;
import java.util.List;
import ob.AbstractC4167w;
import q2.C4246c;
import q2.C4247d;
import q2.C4248e;
import q2.C4249f;
import q2.InterfaceC4250g;
import t2.InterfaceC4437d;
import u2.AbstractC4493e;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4190b f35849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f35850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r2.b f35851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B8.c f35852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f35853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC4437d f35854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C f35855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f35856i;
    public final boolean j;
    public Boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f35857l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final G f35858m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f35859n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f35860o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Lifecycle f35861p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Lifecycle f35862q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public InterfaceC4250g f35863r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f35864s;

    public g(Context context) {
        this.f35848a = context;
        this.f35849b = AbstractC4493e.f37760a;
        this.f35850c = null;
        this.f35851d = null;
        this.f35852e = null;
        this.f35853f = w.f4882a;
        this.f35854g = null;
        this.f35855h = null;
        this.f35856i = null;
        this.j = true;
        this.k = null;
        this.f35857l = true;
        this.f35858m = null;
        this.f35859n = null;
        this.f35860o = null;
        this.f35861p = null;
        this.f35862q = null;
        this.f35863r = null;
        this.f35864s = 0;
    }

    public final h a() {
        int i7;
        int i9;
        int i10;
        ImageView.ScaleType scaleType;
        Object obj = this.f35850c;
        if (obj == null) {
            obj = j.f35892b;
        }
        Object obj2 = obj;
        r2.b bVar = this.f35851d;
        B8.c cVar = this.f35852e;
        C4190b c4190b = this.f35849b;
        Bitmap.Config config = c4190b.f35833g;
        int i11 = c4190b.f35832f;
        List list = this.f35853f;
        InterfaceC4437d interfaceC4437d = this.f35854g;
        InterfaceC4437d interfaceC4437d2 = interfaceC4437d == null ? c4190b.f35831e : interfaceC4437d;
        C c5 = this.f35855h;
        D dE = c5 != null ? c5.e() : null;
        if (dE == null) {
            dE = u2.g.f37764c;
        } else {
            Bitmap.Config[] configArr = u2.g.f37762a;
        }
        D d9 = dE;
        LinkedHashMap linkedHashMap = this.f35856i;
        p pVar = linkedHashMap != null ? new p(U8.b.U(linkedHashMap)) : null;
        p pVar2 = pVar == null ? p.f35916b : pVar;
        Boolean bool = this.k;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.f35849b.f35834h;
        C4190b c4190b2 = this.f35849b;
        boolean z3 = c4190b2.f35835i;
        int i12 = c4190b2.f35837m;
        int i13 = c4190b2.f35838n;
        int i14 = c4190b2.f35839o;
        AbstractC4167w abstractC4167w = c4190b2.f35827a;
        AbstractC4167w abstractC4167w2 = c4190b2.f35828b;
        AbstractC4167w abstractC4167w3 = c4190b2.f35829c;
        AbstractC4167w abstractC4167w4 = c4190b2.f35830d;
        Lifecycle lifecycle = this.f35861p;
        Context context = this.f35848a;
        if (lifecycle == null && (lifecycle = this.f35862q) == null) {
            r2.b bVar2 = this.f35851d;
            i7 = i13;
            Object context2 = bVar2 instanceof r2.a ? ((r2.a) bVar2).f36874b.getContext() : context;
            while (true) {
                if (context2 instanceof LifecycleOwner) {
                    lifecycle = ((LifecycleOwner) context2).getLifecycle();
                    break;
                }
                if (!(context2 instanceof ContextWrapper)) {
                    lifecycle = null;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
            }
            if (lifecycle == null) {
                lifecycle = f.f35846a;
            }
        } else {
            i7 = i13;
        }
        Lifecycle lifecycle2 = lifecycle;
        InterfaceC4250g c4246c = this.f35863r;
        if (c4246c == null) {
            r2.b bVar3 = this.f35851d;
            if (bVar3 instanceof r2.a) {
                ImageView imageView = ((r2.a) bVar3).f36874b;
                if (imageView == null || !((scaleType = imageView.getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) {
                    c4246c = new C4248e(imageView, true);
                } else {
                    C4249f c4249f = C4249f.f36172c;
                    c4246c = new C4247d();
                }
            } else {
                c4246c = new C4246c(context);
            }
        }
        InterfaceC4250g interfaceC4250g = c4246c;
        int i15 = this.f35864s;
        if (i15 == 0) {
            r2.b bVar4 = this.f35851d;
            r2.a aVar = bVar4 instanceof r2.a ? (r2.a) bVar4 : null;
            ImageView imageView2 = aVar != null ? aVar.f36874b : null;
            if (imageView2 != null) {
                Bitmap.Config[] configArr2 = u2.g.f37762a;
                ImageView.ScaleType scaleType2 = imageView2.getScaleType();
                int i16 = scaleType2 == null ? -1 : u2.f.f37761a[scaleType2.ordinal()];
                i10 = (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4) ? 2 : 1;
            } else {
                i10 = 2;
            }
            i9 = i10;
        } else {
            i9 = i15;
        }
        G g10 = this.f35858m;
        m mVar = g10 != null ? new m(U8.b.U((LinkedHashMap) g10.f6803b)) : null;
        if (mVar == null) {
            mVar = m.f35907b;
        }
        return new h(this.f35848a, obj2, bVar, cVar, config, i11, list, interfaceC4437d2, d9, pVar2, this.j, zBooleanValue, z3, this.f35857l, i12, i7, i14, abstractC4167w, abstractC4167w2, abstractC4167w3, abstractC4167w4, lifecycle2, interfaceC4250g, i9, mVar, this.f35859n, this.f35860o, new C4191c(this.f35861p, this.f35854g, this.k), this.f35849b);
    }

    public g(h hVar, Context context) {
        this.f35848a = context;
        this.f35849b = hVar.f35889x;
        this.f35850c = hVar.f35869b;
        this.f35851d = hVar.f35870c;
        this.f35852e = hVar.f35871d;
        C4191c c4191c = hVar.f35888w;
        this.f35853f = hVar.f35873f;
        this.f35854g = c4191c.f35841b;
        this.f35855h = hVar.f35875h.h();
        this.f35856i = F.K(hVar.f35876i.f35917a);
        this.j = hVar.j;
        this.k = c4191c.f35842c;
        this.f35857l = hVar.f35878m;
        m mVar = hVar.f35885t;
        mVar.getClass();
        this.f35858m = new G(mVar);
        this.f35859n = hVar.f35886u;
        this.f35860o = hVar.f35887v;
        this.f35861p = c4191c.f35840a;
        if (hVar.f35868a == context) {
            this.f35862q = hVar.f35883r;
            this.f35863r = hVar.f35884s;
            this.f35864s = hVar.f35867C;
        } else {
            this.f35862q = null;
            this.f35863r = null;
            this.f35864s = 0;
        }
    }
}
