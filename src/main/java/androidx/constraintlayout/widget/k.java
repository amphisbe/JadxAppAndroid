package androidx.constraintlayout.widget;

import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f9544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f9545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f9546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f9547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f9548f;

    public k() {
        n nVar = new n();
        nVar.f9622a = 0;
        nVar.f9623b = 0;
        nVar.f9624c = 1.0f;
        nVar.f9625d = Float.NaN;
        this.f9544b = nVar;
        m mVar = new m();
        mVar.f9613a = -1;
        mVar.f9614b = 0;
        mVar.f9615c = -1;
        mVar.f9616d = Float.NaN;
        mVar.f9617e = Float.NaN;
        mVar.f9618f = Float.NaN;
        mVar.f9619g = -1;
        mVar.f9620h = null;
        mVar.f9621i = -1;
        this.f9545c = mVar;
        l lVar = new l();
        lVar.f9575a = false;
        lVar.f9581d = -1;
        lVar.f9583e = -1;
        lVar.f9585f = -1.0f;
        lVar.f9587g = true;
        lVar.f9589h = -1;
        lVar.f9591i = -1;
        lVar.j = -1;
        lVar.k = -1;
        lVar.f9595l = -1;
        lVar.f9596m = -1;
        lVar.f9598n = -1;
        lVar.f9600o = -1;
        lVar.f9602p = -1;
        lVar.f9603q = -1;
        lVar.f9604r = -1;
        lVar.f9605s = -1;
        lVar.f9606t = -1;
        lVar.f9607u = -1;
        lVar.f9608v = -1;
        lVar.f9609w = 0.5f;
        lVar.f9610x = 0.5f;
        lVar.f9611y = null;
        lVar.f9612z = -1;
        lVar.f9550A = 0;
        lVar.f9551B = 0.0f;
        lVar.f9552C = -1;
        lVar.f9553D = -1;
        lVar.f9554E = -1;
        lVar.f9555F = 0;
        lVar.f9556G = 0;
        lVar.H = 0;
        lVar.f9557I = 0;
        lVar.f9558J = 0;
        lVar.f9559K = 0;
        lVar.f9560L = 0;
        lVar.f9561M = Integer.MIN_VALUE;
        lVar.f9562N = Integer.MIN_VALUE;
        lVar.f9563O = Integer.MIN_VALUE;
        lVar.f9564P = Integer.MIN_VALUE;
        lVar.f9565Q = Integer.MIN_VALUE;
        lVar.f9566R = Integer.MIN_VALUE;
        lVar.f9567S = Integer.MIN_VALUE;
        lVar.f9568T = -1.0f;
        lVar.f9569U = -1.0f;
        lVar.f9570V = 0;
        lVar.f9571W = 0;
        lVar.f9572X = 0;
        lVar.f9573Y = 0;
        lVar.f9574Z = 0;
        lVar.f9576a0 = 0;
        lVar.f9578b0 = 0;
        lVar.f9580c0 = 0;
        lVar.f9582d0 = 1.0f;
        lVar.f9584e0 = 1.0f;
        lVar.f9586f0 = -1;
        lVar.f9588g0 = 0;
        lVar.f9590h0 = -1;
        lVar.l0 = false;
        lVar.f9597m0 = false;
        lVar.f9599n0 = true;
        lVar.f9601o0 = 0;
        this.f9546d = lVar;
        o oVar = new o();
        oVar.f9627a = 0.0f;
        oVar.f9628b = 0.0f;
        oVar.f9629c = 0.0f;
        oVar.f9630d = 1.0f;
        oVar.f9631e = 1.0f;
        oVar.f9632f = Float.NaN;
        oVar.f9633g = Float.NaN;
        oVar.f9634h = -1;
        oVar.f9635i = 0.0f;
        oVar.j = 0.0f;
        oVar.k = 0.0f;
        oVar.f9636l = false;
        oVar.f9637m = 0.0f;
        this.f9547e = oVar;
        this.f9548f = new HashMap();
    }

    public final void a(d dVar) {
        l lVar = this.f9546d;
        dVar.f9479e = lVar.f9589h;
        dVar.f9481f = lVar.f9591i;
        dVar.f9483g = lVar.j;
        dVar.f9485h = lVar.k;
        dVar.f9487i = lVar.f9595l;
        dVar.j = lVar.f9596m;
        dVar.k = lVar.f9598n;
        dVar.f9491l = lVar.f9600o;
        dVar.f9492m = lVar.f9602p;
        dVar.f9494n = lVar.f9603q;
        dVar.f9496o = lVar.f9604r;
        dVar.f9502s = lVar.f9605s;
        dVar.f9503t = lVar.f9606t;
        dVar.f9504u = lVar.f9607u;
        dVar.f9505v = lVar.f9608v;
        ((ViewGroup.MarginLayoutParams) dVar).leftMargin = lVar.f9555F;
        ((ViewGroup.MarginLayoutParams) dVar).rightMargin = lVar.f9556G;
        ((ViewGroup.MarginLayoutParams) dVar).topMargin = lVar.H;
        ((ViewGroup.MarginLayoutParams) dVar).bottomMargin = lVar.f9557I;
        dVar.f9446A = lVar.f9566R;
        dVar.f9447B = lVar.f9565Q;
        dVar.f9507x = lVar.f9562N;
        dVar.f9509z = lVar.f9564P;
        dVar.f9450E = lVar.f9609w;
        dVar.f9451F = lVar.f9610x;
        dVar.f9498p = lVar.f9612z;
        dVar.f9500q = lVar.f9550A;
        dVar.f9501r = lVar.f9551B;
        dVar.f9452G = lVar.f9611y;
        dVar.f9464T = lVar.f9552C;
        dVar.f9465U = lVar.f9553D;
        dVar.f9453I = lVar.f9568T;
        dVar.H = lVar.f9569U;
        dVar.f9455K = lVar.f9571W;
        dVar.f9454J = lVar.f9570V;
        dVar.f9467W = lVar.l0;
        dVar.f9468X = lVar.f9597m0;
        dVar.f9456L = lVar.f9572X;
        dVar.f9457M = lVar.f9573Y;
        dVar.f9460P = lVar.f9574Z;
        dVar.f9461Q = lVar.f9576a0;
        dVar.f9458N = lVar.f9578b0;
        dVar.f9459O = lVar.f9580c0;
        dVar.f9462R = lVar.f9582d0;
        dVar.f9463S = lVar.f9584e0;
        dVar.f9466V = lVar.f9554E;
        dVar.f9475c = lVar.f9585f;
        dVar.f9471a = lVar.f9581d;
        dVar.f9473b = lVar.f9583e;
        ((ViewGroup.MarginLayoutParams) dVar).width = lVar.f9577b;
        ((ViewGroup.MarginLayoutParams) dVar).height = lVar.f9579c;
        String str = lVar.f9594k0;
        if (str != null) {
            dVar.f9469Y = str;
        }
        dVar.f9470Z = lVar.f9601o0;
        dVar.setMarginStart(lVar.f9559K);
        dVar.setMarginEnd(lVar.f9558J);
        dVar.a();
    }

    public final Object clone() {
        k kVar = new k();
        l lVar = kVar.f9546d;
        lVar.getClass();
        l lVar2 = this.f9546d;
        lVar.f9575a = lVar2.f9575a;
        lVar.f9577b = lVar2.f9577b;
        lVar.f9579c = lVar2.f9579c;
        lVar.f9581d = lVar2.f9581d;
        lVar.f9583e = lVar2.f9583e;
        lVar.f9585f = lVar2.f9585f;
        lVar.f9587g = lVar2.f9587g;
        lVar.f9589h = lVar2.f9589h;
        lVar.f9591i = lVar2.f9591i;
        lVar.j = lVar2.j;
        lVar.k = lVar2.k;
        lVar.f9595l = lVar2.f9595l;
        lVar.f9596m = lVar2.f9596m;
        lVar.f9598n = lVar2.f9598n;
        lVar.f9600o = lVar2.f9600o;
        lVar.f9602p = lVar2.f9602p;
        lVar.f9603q = lVar2.f9603q;
        lVar.f9604r = lVar2.f9604r;
        lVar.f9605s = lVar2.f9605s;
        lVar.f9606t = lVar2.f9606t;
        lVar.f9607u = lVar2.f9607u;
        lVar.f9608v = lVar2.f9608v;
        lVar.f9609w = lVar2.f9609w;
        lVar.f9610x = lVar2.f9610x;
        lVar.f9611y = lVar2.f9611y;
        lVar.f9612z = lVar2.f9612z;
        lVar.f9550A = lVar2.f9550A;
        lVar.f9551B = lVar2.f9551B;
        lVar.f9552C = lVar2.f9552C;
        lVar.f9553D = lVar2.f9553D;
        lVar.f9554E = lVar2.f9554E;
        lVar.f9555F = lVar2.f9555F;
        lVar.f9556G = lVar2.f9556G;
        lVar.H = lVar2.H;
        lVar.f9557I = lVar2.f9557I;
        lVar.f9558J = lVar2.f9558J;
        lVar.f9559K = lVar2.f9559K;
        lVar.f9560L = lVar2.f9560L;
        lVar.f9561M = lVar2.f9561M;
        lVar.f9562N = lVar2.f9562N;
        lVar.f9563O = lVar2.f9563O;
        lVar.f9564P = lVar2.f9564P;
        lVar.f9565Q = lVar2.f9565Q;
        lVar.f9566R = lVar2.f9566R;
        lVar.f9567S = lVar2.f9567S;
        lVar.f9568T = lVar2.f9568T;
        lVar.f9569U = lVar2.f9569U;
        lVar.f9570V = lVar2.f9570V;
        lVar.f9571W = lVar2.f9571W;
        lVar.f9572X = lVar2.f9572X;
        lVar.f9573Y = lVar2.f9573Y;
        lVar.f9574Z = lVar2.f9574Z;
        lVar.f9576a0 = lVar2.f9576a0;
        lVar.f9578b0 = lVar2.f9578b0;
        lVar.f9580c0 = lVar2.f9580c0;
        lVar.f9582d0 = lVar2.f9582d0;
        lVar.f9584e0 = lVar2.f9584e0;
        lVar.f9586f0 = lVar2.f9586f0;
        lVar.f9588g0 = lVar2.f9588g0;
        lVar.f9590h0 = lVar2.f9590h0;
        lVar.f9594k0 = lVar2.f9594k0;
        int[] iArr = lVar2.f9592i0;
        if (iArr == null || lVar2.f9593j0 != null) {
            lVar.f9592i0 = null;
        } else {
            lVar.f9592i0 = Arrays.copyOf(iArr, iArr.length);
        }
        lVar.f9593j0 = lVar2.f9593j0;
        lVar.l0 = lVar2.l0;
        lVar.f9597m0 = lVar2.f9597m0;
        lVar.f9599n0 = lVar2.f9599n0;
        lVar.f9601o0 = lVar2.f9601o0;
        m mVar = kVar.f9545c;
        mVar.getClass();
        m mVar2 = this.f9545c;
        mVar2.getClass();
        mVar.f9613a = mVar2.f9613a;
        mVar.f9615c = mVar2.f9615c;
        mVar.f9617e = mVar2.f9617e;
        mVar.f9616d = mVar2.f9616d;
        n nVar = kVar.f9544b;
        n nVar2 = this.f9544b;
        nVar.f9622a = nVar2.f9622a;
        nVar.f9624c = nVar2.f9624c;
        nVar.f9625d = nVar2.f9625d;
        nVar.f9623b = nVar2.f9623b;
        o oVar = kVar.f9547e;
        oVar.getClass();
        o oVar2 = this.f9547e;
        oVar2.getClass();
        oVar.f9627a = oVar2.f9627a;
        oVar.f9628b = oVar2.f9628b;
        oVar.f9629c = oVar2.f9629c;
        oVar.f9630d = oVar2.f9630d;
        oVar.f9631e = oVar2.f9631e;
        oVar.f9632f = oVar2.f9632f;
        oVar.f9633g = oVar2.f9633g;
        oVar.f9634h = oVar2.f9634h;
        oVar.f9635i = oVar2.f9635i;
        oVar.j = oVar2.j;
        oVar.k = oVar2.k;
        oVar.f9636l = oVar2.f9636l;
        oVar.f9637m = oVar2.f9637m;
        kVar.f9543a = this.f9543a;
        return kVar;
    }
}
