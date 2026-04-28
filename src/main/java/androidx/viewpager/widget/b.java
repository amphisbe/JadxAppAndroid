package androidx.viewpager.widget;

import A0.A;
import A0.t;
import A0.u;
import Gb.y;
import M.AbstractC0561e0;
import M.InterfaceC0592z;
import M.L0;
import R0.p;
import W9.q;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.example.shortsky.ad.model.AdInfoModel;
import com.facebook.internal.N;
import com.facebook.login.G;
import d4.C3303a;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import l7.C3849a;
import l7.C3850b;
import m.AbstractC3879d;
import m4.C3917h;
import n4.C4019d;
import n7.C4039a;
import n7.C4040b;
import p0.C4174c;
import p0.C4182k;
import p0.r;
import pa.C4227c;
import q0.C4234a;
import r1.C4309A;
import r1.C4311C;
import r1.C4313E;
import r1.z;
import rb.InterfaceC4368e;
import rb.S;
import ta.InterfaceC4448B;
import v5.C4525a;
import z.C4733a;
import z0.C4737b;

/* JADX INFO: loaded from: classes.dex */
public class b implements InterfaceC0592z, N, N3.a, i1.b, q5.b, R0.h, z, InterfaceC4368e, S, InterfaceC4448B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10327c;

    public b() {
        this.f10325a = 26;
        C4733a c4733a = new C4733a();
        this.f10326b = c4733a;
        this.f10327c = new C4227c(c4733a, 10);
    }

    public static b i(v7.d dVar, v7.g gVar) {
        if (dVar != v7.d.DEFINED_BY_JAVASCRIPT) {
            return new b(dVar, gVar, 24);
        }
        throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
    }

    public static boolean k(Editable editable, KeyEvent keyEvent, boolean z3) {
        r[] rVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (rVarArr = (r[]) editable.getSpans(selectionStart, selectionEnd, r.class)) != null && rVarArr.length > 0) {
            for (r rVar : rVarArr) {
                int spanStart = editable.getSpanStart(rVar);
                int spanEnd = editable.getSpanEnd(rVar);
                if ((z3 && spanStart == selectionStart) || ((!z3 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // r1.z
    public void a(u uVar) {
        C4311C c4311c;
        if (uVar.o() == 0 && (uVar.o() & 128) != 0) {
            uVar.z(6);
            int iA = uVar.a() / 4;
            int i7 = 0;
            while (true) {
                c4311c = (C4311C) this.f10327c;
                if (i7 >= iA) {
                    break;
                }
                t tVar = (t) this.f10326b;
                uVar.c(tVar.f64b, 0, 4);
                tVar.n(0);
                int iH = tVar.h(16);
                tVar.q(3);
                if (iH == 0) {
                    tVar.q(13);
                } else {
                    int iH2 = tVar.h(13);
                    if (c4311c.f36613g.get(iH2) == null) {
                        c4311c.f36613g.put(iH2, new C4309A(new y(c4311c, iH2)));
                        c4311c.f36617m++;
                    }
                }
                i7++;
            }
            if (c4311c.f36607a != 2) {
                c4311c.f36613g.remove(0);
            }
        }
    }

    @Override // r1.z
    public void b(A0.y yVar, p pVar, C4313E c4313e) {
    }

    @Override // com.facebook.internal.N
    public void c(Bundle bundle, com.facebook.p pVar) {
        G g10 = (G) this.f10326b;
        g10.getClass();
        com.facebook.login.r request = (com.facebook.login.r) this.f10327c;
        Intrinsics.checkNotNullParameter(request, "request");
        g10.A(request, bundle, pVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Type inference failed for: r2v4, types: [P9.j, W9.q] */
    /* JADX WARN: Type inference failed for: r2v9, types: [P9.j, W9.p] */
    @Override // rb.InterfaceC4368e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object collect(rb.InterfaceC4369f r6, N9.d r7) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.b.collect(rb.f, N9.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011c A[EDGE_INSN: B:64:0x011c->B:50:0x011c BREAK  A[LOOP:1: B:36:0x00e3->B:49:0x010b], SYNTHETIC] */
    @Override // R0.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public R0.C0624g d(R0.k r17, long r18) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.b.d(R0.k, long):R0.g");
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.n0(adInfoModel);
    }

    @Override // R0.h
    public void g() {
        byte[] bArr = A.f12f;
        u uVar = (u) this.f10327c;
        uVar.getClass();
        uVar.w(bArr, bArr.length);
    }

    @Override // I9.a
    public Object get() {
        switch (this.f10325a) {
            case 11:
                return new p5.f((Context) ((C3303a) this.f10326b).f31009b, (p5.d) ((p5.e) this.f10327c).get());
            default:
                return new v5.h(new C4040b(), new C4039a(), C4525a.f38184f, (v5.j) ((o7.h) this.f10326b).get(), (I9.a) this.f10327c);
        }
    }

    @Override // i1.b
    public List getCues(long j) {
        C4737b c4737b;
        int iF = A.f((long[]) this.f10327c, j, false);
        return (iF == -1 || (c4737b = ((C4737b[]) this.f10326b)[iF]) == C4737b.f39862r) ? Collections.emptyList() : Collections.singletonList(c4737b);
    }

    @Override // i1.b
    public long getEventTime(int i7) {
        A0.b.e(i7 >= 0);
        long[] jArr = (long[]) this.f10327c;
        A0.b.e(i7 < jArr.length);
        return jArr[i7];
    }

    @Override // i1.b
    public int getEventTimeCount() {
        return ((long[]) this.f10327c).length;
    }

    @Override // i1.b
    public int getNextEventTimeIndex(long j) {
        long[] jArr = (long[]) this.f10327c;
        int iB = A.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public void h() {
        String str = (String) this.f10326b;
        try {
            B6.e eVar = (B6.e) this.f10327c;
            eVar.getClass();
            new File((File) eVar.f548c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    public void l(int i7, int[] iArr) {
        C3850b c3850b;
        C3850b c3850b2;
        C3850b c3850b3;
        if (i7 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i7;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        ArrayList arrayList = (ArrayList) this.f10327c;
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 1;
        C3849a c3849a = (C3849a) this.f10326b;
        if (i7 >= size) {
            C3850b c3850b4 = (C3850b) AbstractC3879d.j(1, arrayList);
            int size2 = arrayList.size();
            while (size2 <= i7) {
                int[] iArr2 = {i10, c3849a.f34153a[(size2 - 1) + c3849a.f34158f]};
                if (iArr2[i9] == 0) {
                    int i11 = i10;
                    while (i11 < 2 && iArr2[i11] == 0) {
                        i11++;
                    }
                    if (i11 == 2) {
                        iArr2 = new int[]{i9};
                    } else {
                        int i12 = 2 - i11;
                        int[] iArr3 = new int[i12];
                        System.arraycopy(iArr2, i11, iArr3, i9, i12);
                        iArr2 = iArr3;
                    }
                }
                c3850b4.getClass();
                C3849a c3849a2 = c3850b4.f34159a;
                if (!c3849a2.equals(c3849a)) {
                    throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                }
                int[] iArr4 = c3850b4.f34160b;
                if (iArr4[i9] == 0 || iArr2[i9] == 0) {
                    c3850b4 = c3849a2.f34155c;
                } else {
                    int length2 = iArr4.length;
                    int length3 = iArr2.length;
                    int[] iArr5 = new int[(length2 + length3) - i10];
                    for (int i13 = i9; i13 < length2; i13++) {
                        int i14 = iArr4[i13];
                        int i15 = 0;
                        while (i15 < length3) {
                            int i16 = i13 + i15;
                            iArr5[i16] = iArr5[i16] ^ c3849a2.a(i14, iArr2[i15]);
                            i15++;
                            iArr4 = iArr4;
                        }
                    }
                    c3850b4 = new C3850b(c3849a2, iArr5);
                }
                arrayList.add(c3850b4);
                size2++;
                i9 = 0;
                i10 = 1;
            }
        }
        C3850b c3850b5 = (C3850b) arrayList.get(i7);
        int[] iArr6 = new int[length];
        System.arraycopy(iArr, 0, iArr6, 0, length);
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        if (length > 1 && iArr6[0] == 0) {
            int i17 = 1;
            while (i17 < length && iArr6[i17] == 0) {
                i17++;
            }
            if (i17 == length) {
                iArr6 = new int[]{0};
            } else {
                int i18 = length - i17;
                int[] iArr7 = new int[i18];
                System.arraycopy(iArr6, i17, iArr7, 0, i18);
                iArr6 = iArr7;
            }
        }
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        int length4 = iArr6.length;
        int[] iArr8 = new int[length4 + i7];
        for (int i19 = 0; i19 < length4; i19++) {
            iArr8[i19] = c3849a.a(iArr6[i19], 1);
        }
        C3850b c3850b6 = new C3850b(c3849a, iArr8);
        if (!c3849a.equals(c3850b5.f34159a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        int[] iArr9 = c3850b5.f34160b;
        if (iArr9[0] == 0) {
            throw new IllegalArgumentException("Divide by 0");
        }
        int i20 = iArr9[(iArr9.length - 1) - c3850b5.b()];
        if (i20 == 0) {
            throw new ArithmeticException();
        }
        int i21 = c3849a.f34153a[(c3849a.f34156d - c3849a.f34154b[i20]) - 1];
        C3850b c3850b7 = c3849a.f34155c;
        C3850b c3850bA = c3850b7;
        while (c3850b6.b() >= c3850b5.b()) {
            int[] iArr10 = c3850b6.f34160b;
            if (iArr10[0] == 0) {
                break;
            }
            int iB = c3850b6.b() - c3850b5.b();
            int iA = c3849a.a(iArr10[(iArr10.length - 1) - c3850b6.b()], i21);
            if (iB < 0) {
                throw new IllegalArgumentException();
            }
            C3849a c3849a3 = c3850b5.f34159a;
            if (iA == 0) {
                c3850b2 = c3849a3.f34155c;
                c3850b = c3850b5;
            } else {
                int length5 = iArr9.length;
                int[] iArr11 = new int[length5 + iB];
                int i22 = 0;
                while (i22 < length5) {
                    iArr11[i22] = c3849a3.a(iArr9[i22], iA);
                    i22++;
                    c3850b5 = c3850b5;
                }
                c3850b = c3850b5;
                c3850b2 = new C3850b(c3849a3, iArr11);
            }
            if (iB < 0) {
                throw new IllegalArgumentException();
            }
            if (iA == 0) {
                c3850b3 = c3850b7;
            } else {
                int[] iArr12 = new int[iB + 1];
                iArr12[0] = iA;
                c3850b3 = new C3850b(c3849a, iArr12);
            }
            c3850bA = c3850bA.a(c3850b3);
            c3850b6 = c3850b6.a(c3850b2);
            c3850b5 = c3850b;
        }
        int[] iArr13 = new C3850b[]{c3850bA, c3850b6}[1].f34160b;
        int length6 = i7 - iArr13.length;
        for (int i23 = 0; i23 < length6; i23++) {
            iArr[length + i23] = 0;
        }
        System.arraycopy(iArr13, 0, iArr, length + length6, iArr13.length);
    }

    public boolean m(CharSequence charSequence, int i7, int i9, C4182k c4182k) {
        if (c4182k.f35786c == 0) {
            C4174c c4174c = (C4174c) this.f10327c;
            C4234a c4234aC = c4182k.c();
            int iA = c4234aC.a(8);
            if (iA != 0) {
                ((ByteBuffer) c4234aC.f5383d).getShort(iA + c4234aC.f5380a);
            }
            c4174c.getClass();
            ThreadLocal threadLocal = C4174c.f35764b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = (StringBuilder) threadLocal.get();
            sb2.setLength(0);
            while (i7 < i9) {
                sb2.append(charSequence.charAt(i7));
                i7++;
            }
            TextPaint textPaint = c4174c.f35765a;
            String string = sb2.toString();
            int i10 = E.f.f2034a;
            c4182k.f35786c = E.e.a(textPaint, string) ? 2 : 1;
        }
        return c4182k.f35786c == 2;
    }

    public void n(int i7, Bundle bundle) {
        Locale locale = Locale.US;
        String str = "Analytics listener received message. ID: " + i7 + ", Extras: " + bundle;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle(MetricsSQLiteCacheKt.METRICS_PARAMS);
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            t6.b bVar = "clx".equals(bundle2.getString("_o")) ? (Y1.h) this.f10326b : (C3303a) this.f10327c;
            if (bVar == null) {
                return;
            }
            bVar.onEvent(string, bundle2);
        }
    }

    @Override // N3.a
    public void o(AdInfoModel ad, boolean z3) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ((C3917h) this.f10326b).a(null, (String) this.f10327c);
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        L0 l0J = AbstractC0561e0.j(view, l0);
        if (l0J.f5489a.n()) {
            return l0J;
        }
        int iB = l0J.b();
        Rect rect = (Rect) this.f10326b;
        rect.left = iB;
        rect.top = l0J.d();
        rect.right = l0J.c();
        rect.bottom = l0J.a();
        ViewPager viewPager = (ViewPager) this.f10327c;
        int childCount = viewPager.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            L0 l0B = AbstractC0561e0.b(viewPager.getChildAt(i7), l0J);
            rect.left = Math.min(l0B.b(), rect.left);
            rect.top = Math.min(l0B.d(), rect.top);
            rect.right = Math.min(l0B.c(), rect.right);
            rect.bottom = Math.min(l0B.a(), rect.bottom);
        }
        return l0J.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void p(int i7, int i9, int i10, int i11) {
        CardView cardView = (CardView) this.f10327c;
        cardView.f9426d.set(i7, i9, i10, i11);
        Rect rect = cardView.f9425c;
        super/*android.view.View*/.setPadding(i7 + rect.left, i9 + rect.top, i10 + rect.right, i11 + rect.bottom);
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String str) {
        com.bumptech.glide.d.k0(adInfoModel, str);
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // N3.a
    public void t(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.h0(adInfoModel);
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.m0(adInfoModel);
    }

    @Override // N3.a
    public void w(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.g0(adInfoModel);
    }

    public /* synthetic */ b(int i7) {
        this.f10325a = i7;
    }

    public /* synthetic */ b(int i7, Object obj, Object obj2) {
        this.f10325a = i7;
        this.f10326b = obj;
        this.f10327c = obj2;
    }

    public /* synthetic */ b(Object obj, Serializable serializable, int i7) {
        this.f10325a = i7;
        this.f10326b = serializable;
        this.f10327c = obj;
    }

    public b(C3849a c3849a) {
        this.f10325a = 7;
        this.f10326b = c3849a;
        ArrayList arrayList = new ArrayList();
        this.f10327c = arrayList;
        arrayList.add(new C3850b(c3849a, new int[]{1}));
    }

    public b(Context context) {
        this.f10325a = 19;
        this.f10326b = context;
        this.f10327c = null;
    }

    public b(A0.y yVar) {
        this.f10325a = 14;
        this.f10326b = yVar;
        this.f10327c = new u();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(InterfaceC4368e interfaceC4368e, q qVar) {
        this.f10325a = 17;
        this.f10326b = interfaceC4368e;
        this.f10327c = (P9.j) qVar;
    }

    public b(Map states) {
        this.f10325a = 20;
        Intrinsics.checkNotNullParameter(states, "states");
        this.f10326b = states;
        Ya.j jVarC = new Ya.l("Java nullability annotation states").c(new Aa.b(this, 22));
        Intrinsics.checkNotNullExpressionValue(jVarC, "createMemoizedFunctionWithNullableValues(...)");
        this.f10327c = jVarC;
    }

    public b(Y1.h hVar, C4019d c4019d, C4174c c4174c) {
        this.f10325a = 10;
        this.f10326b = hVar;
        this.f10327c = c4174c;
    }

    public b(Class cls, ArrayList parameters) {
        this.f10325a = 4;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f10326b = parameters;
        this.f10327c = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(S s3, W9.p pVar) {
        this.f10325a = 18;
        this.f10326b = s3;
        this.f10327c = (P9.j) pVar;
    }

    public b(ViewPager viewPager) {
        this.f10325a = 0;
        this.f10327c = viewPager;
        this.f10326b = new Rect();
    }

    public b(CardView cardView) {
        this.f10325a = 12;
        this.f10327c = cardView;
    }

    public b(C4311C c4311c) {
        this.f10325a = 15;
        this.f10327c = c4311c;
        this.f10326b = new t(new byte[4], 4);
    }
}
