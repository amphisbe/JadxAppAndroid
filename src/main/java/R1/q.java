package R1;

import C0.AbstractC0352d;
import H0.C;
import H0.RunnableC0486g;
import H2.B;
import H2.C0489b;
import H2.C0490c;
import Ja.AbstractC0498e;
import Ja.z;
import L0.U;
import M.AbstractC0561e0;
import M.InterfaceC0560e;
import ab.C0722l;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.view.ContentInfo;
import android.view.View;
import android.view.WindowManager;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.modules.settings.AccountCancelActivity;
import com.example.shortsky.modules.settings.SettingsActivity;
import com.example.shortsky.modules.vip.BuyVipActivity;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import ja.C3722j;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import ma.C3926a;
import ma.InterfaceC3927b;
import ma.InterfaceC3929d;
import n3.C4015c;
import ob.AbstractC4133C;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import pa.C4229e;
import sa.C4418b;
import wa.C4571d;
import y0.C4663z;

/* JADX INFO: loaded from: classes.dex */
public final class q implements WebMessageListenerBoundaryInterface, OnTitleBarListener, Ba.m, Y2.a, N.t, H2.r, B, J5.a, K2.l, U, InterfaceC0560e, N3.a, P0.j, Q2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6940b;

    public /* synthetic */ q(int i7, boolean z3) {
        this.f6939a = i7;
    }

    public void A(AbstractC0498e abstractC0498e) {
        if (!abstractC0498e.j()) {
            if (!(abstractC0498e instanceof z)) {
                String strValueOf = String.valueOf(abstractC0498e.getClass());
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
            }
            z zVar = (z) abstractC0498e;
            A(zVar.f4581c);
            A(zVar.f4582d);
            return;
        }
        int size = abstractC0498e.size();
        int[] iArr = z.f4579h;
        int iBinarySearch = Arrays.binarySearch(iArr, size);
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int i7 = iArr[iBinarySearch + 1];
        Stack stack = (Stack) this.f6940b;
        if (stack.isEmpty() || ((AbstractC0498e) stack.peek()).size() >= i7) {
            stack.push(abstractC0498e);
            return;
        }
        int i9 = iArr[iBinarySearch];
        AbstractC0498e zVar2 = (AbstractC0498e) stack.pop();
        while (!stack.isEmpty() && ((AbstractC0498e) stack.peek()).size() < i9) {
            zVar2 = new z((AbstractC0498e) stack.pop(), zVar2);
        }
        z zVar3 = new z(zVar2, abstractC0498e);
        while (!stack.isEmpty()) {
            int[] iArr2 = z.f4579h;
            int iBinarySearch2 = Arrays.binarySearch(iArr2, zVar3.f4580b);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((AbstractC0498e) stack.peek()).size() >= iArr2[iBinarySearch2 + 1]) {
                break;
            } else {
                zVar3 = new z((AbstractC0498e) stack.pop(), zVar3);
            }
        }
        stack.push(zVar3);
    }

    public String B(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            K6.d dVar = (K6.d) this.f6940b;
            K6.e eVar = new K6.e(stringWriter, dVar.f4721a, dVar.f4722b, dVar.f4723c, dVar.f4724d);
            eVar.h(obj);
            eVar.j();
            eVar.f4726b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public E9.d C(int i7) {
        E9.i iVar = (E9.i) this.f6940b;
        if (i7 >= iVar.f2400d) {
            return E9.d.f2389d;
        }
        int i9 = (i7 * iVar.f2393c) + iVar.f2392b;
        E9.a aVar = iVar.f2391a;
        return new E9.d(E9.k.a(i9, iVar.f2393c, aVar), 1, aVar);
    }

    public I0.h D(C4663z c4663z) {
        c4663z.f39223b.getClass();
        c4663z.f39223b.getClass();
        return I0.h.f3887a;
    }

    public void E(Exception exc) {
        A0.b.j("MediaCodecAudioRenderer", "Audio sink error", exc);
        H0.l lVar = ((C) this.f6940b).f3536E0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new RunnableC0486g(lVar, exc, 1));
        }
    }

    @Override // P0.j
    public void a(F0.r rVar) {
        rVar.g(((WindowManager) this.f6940b).getDefaultDisplay());
    }

    @Override // K2.l
    public int c() {
        return (h() << 8) | h();
    }

    @Override // L0.U
    public boolean continueLoading(long j) {
        boolean zContinueLoading;
        boolean z3 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            zContinueLoading = false;
            for (U u10 : (U[]) this.f6940b) {
                long nextLoadPositionUs2 = u10.getNextLoadPositionUs();
                boolean z7 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= j;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z7) {
                    zContinueLoading |= u10.continueLoading(j);
                }
            }
            z3 |= zContinueLoading;
        } while (zContinueLoading);
        return z3;
    }

    @Override // Y2.a
    public Object create() {
        B6.e eVar = (B6.e) this.f6940b;
        return new D2.s((G2.b) eVar.f546a, (G2.b) eVar.f547b, (G2.b) eVar.f548c, (G2.b) eVar.f549d, (D2.o) eVar.f550e, (D2.o) eVar.f551f, (com.facebook.applinks.a) eVar.f552g);
    }

    @Override // M.InterfaceC0560e
    public ContentInfo e() {
        return (ContentInfo) this.f6940b;
    }

    @Override // N3.a
    public void f(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setZhanshi(true);
        ((N3.a) this.f6940b).f(ad);
    }

    @Override // M.InterfaceC0560e
    public ClipData g() {
        return ((ContentInfo) this.f6940b).getClip();
    }

    @Override // L0.U
    public long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (U u10 : (U[]) this.f6940b) {
            long bufferedPositionUs = u10.getBufferedPositionUs();
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // L0.U
    public long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (U u10 : (U[]) this.f6940b) {
            long nextLoadPositionUs = u10.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // M.InterfaceC0560e
    public int getSource() {
        return ((ContentInfo) this.f6940b).getSource();
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // K2.l
    public short h() throws IOException {
        int i7 = ((InputStream) this.f6940b).read();
        if (i7 != -1) {
            return (short) i7;
        }
        throw new K2.k();
    }

    @Override // Ba.m
    public void i() {
    }

    @Override // L0.U
    public boolean isLoading() {
        for (U u10 : (U[]) this.f6940b) {
            if (u10.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // Ba.m
    public Ba.n j(Ia.f fVar) {
        if ("b".equals(fVar.b())) {
            return new Ca.c(this, 2);
        }
        return null;
    }

    @Override // Ba.m
    public Ba.m k(Ia.b bVar, Ia.f fVar) {
        return null;
    }

    @Override // H2.B
    public com.bumptech.glide.load.data.e l(Uri uri) {
        return new com.bumptech.glide.load.data.a((ContentResolver) this.f6940b, uri, 0);
    }

    @Override // Ba.m
    public void m(Ia.f fVar, Na.f fVar2) {
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        com.bumptech.glide.d.i0(adInfoModel);
    }

    @Override // com.hjq.bar.OnTitleBarListener
    public void onLeftClick(TitleBar titleBar) {
        switch (this.f6939a) {
            case 1:
                ((AccountCancelActivity) this.f6940b).finish();
                break;
            case 2:
                ((SettingsActivity) this.f6940b).finish();
                break;
            default:
                ((BuyVipActivity) this.f6940b).finish();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPostMessage(android.webkit.WebView r9, java.lang.reflect.InvocationHandler r10, android.net.Uri r11, boolean r12, java.lang.reflect.InvocationHandler r13) {
        /*
            r8 = this;
            java.lang.Class<org.chromium.support_lib_boundary.WebMessageBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebMessageBoundaryInterface.class
            java.lang.Object r10 = fc.a.d(r0, r10)
            org.chromium.support_lib_boundary.WebMessageBoundaryInterface r10 = (org.chromium.support_lib_boundary.WebMessageBoundaryInterface) r10
            java.lang.reflect.InvocationHandler[] r0 = r10.getPorts()
            int r1 = r0.length
            n3.c[] r1 = new n3.C4015c[r1]
            r2 = 0
        L10:
            int r3 = r0.length
            if (r2 >= r3) goto L2b
            n3.c r3 = new n3.c
            r4 = r0[r2]
            r5 = 22
            r3.<init>(r5)
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface> r5 = org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface.class
            java.lang.Object r4 = fc.a.d(r5, r4)
            org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface r4 = (org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface) r4
            r3.f34896c = r4
            r1[r2] = r3
            int r2 = r2 + 1
            goto L10
        L2b:
            R1.b r0 = R1.u.f6947d
            boolean r0 = r0.b()
            if (r0 == 0) goto L60
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface.class
            java.lang.reflect.InvocationHandler r10 = r10.getMessagePayload()
            java.lang.Object r10 = fc.a.d(r0, r10)
            org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface r10 = (org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface) r10
            int r0 = r10.getType()
            if (r0 == 0) goto L56
            r2 = 1
            if (r0 == r2) goto L4b
            r10 = 0
            r4 = r10
            goto L6a
        L4b:
            Q1.d r0 = new Q1.d
            byte[] r10 = r10.getAsArrayBuffer()
            r0.<init>(r10, r1)
        L54:
            r4 = r0
            goto L6a
        L56:
            Q1.d r0 = new Q1.d
            java.lang.String r10 = r10.getAsString()
            r0.<init>(r10, r1)
            goto L54
        L60:
            Q1.d r0 = new Q1.d
            java.lang.String r10 = r10.getData()
            r0.<init>(r10, r1)
            goto L54
        L6a:
            if (r4 == 0) goto L8c
            java.lang.Class<org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface> r10 = org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface.class
            java.lang.Object r10 = fc.a.d(r10, r13)
            org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface r10 = (org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface) r10
            J4.j r13 = new J4.j
            r0 = 1
            r13.<init>(r10, r0)
            java.lang.Object r10 = r10.getOrCreatePeer(r13)
            r7 = r10
            R1.n r7 = (R1.n) r7
            java.lang.Object r10 = r8.f6940b
            r2 = r10
            Q1.h r2 = (Q1.h) r2
            r3 = r9
            r5 = r11
            r6 = r12
            r2.onPostMessage(r3, r4, r5, r6, r7)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.q.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override // N.t
    public boolean perform(View view, N.l lVar) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f6940b;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        boolean z3 = view.getLayoutDirection() == 1;
        int i7 = swipeDismissBehavior.f20091e;
        view.offsetLeftAndRight((!(i7 == 0 && z3) && (i7 != 1 || z3)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        Z6.a aVar = swipeDismissBehavior.f20088b;
        if (aVar != null) {
            aVar.J(view);
        }
        return true;
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        M3.b.f5631b = false;
        ((N3.a) this.f6940b).q(adInfoModel, error);
    }

    @Override // H2.r
    public H2.q q0(H2.w wVar) {
        switch (this.f6939a) {
            case 13:
                return new C0490c((H2.z) this.f6940b, 1);
            case 14:
            default:
                return new H2.m((Context) this.f6940b, 1);
            case 15:
                return new C0489b((Resources) this.f6940b, wVar.a(Uri.class, InputStream.class));
            case 16:
                return new H2.C(this);
        }
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // L0.U
    public void reevaluateBuffer(long j) {
        for (U u10 : (U[]) this.f6940b) {
            u10.reevaluateBuffer(j);
        }
    }

    @Override // Ba.m
    public void s(Ia.f fVar, Object obj) {
    }

    @Override // K2.l
    public long skip(long j) throws IOException {
        if (j < 0) {
            return 0L;
        }
        long j9 = j;
        while (j9 > 0) {
            InputStream inputStream = (InputStream) this.f6940b;
            long jSkip = inputStream.skip(j9);
            if (jSkip > 0) {
                j9 -= jSkip;
            } else {
                if (inputStream.read() == -1) {
                    break;
                }
                j9--;
            }
        }
        return j - j9;
    }

    @Override // N3.a
    public void t(AdInfoModel model) {
        Intrinsics.checkNotNullParameter(model, "ad");
        M3.b.f5631b = false;
        model.setWancheng(true);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(" ", "errMsg");
        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 4, " ", null), 3);
        ((N3.a) this.f6940b).t(model);
    }

    public String toString() {
        switch (this.f6939a) {
            case 9:
                StringBuilder sb2 = new StringBuilder();
                sb2.append('[');
                int i7 = 0;
                while (true) {
                    E9.i iVar = (E9.i) this.f6940b;
                    int i9 = iVar.f2400d;
                    if (i7 >= i9) {
                        sb2.append("]");
                        return sb2.toString();
                    }
                    iVar.b(i7).k(sb2);
                    if (i7 != i9 - 1) {
                        sb2.append(", ");
                    }
                    i7++;
                }
                break;
            case 24:
                return "ContentInfoCompat{" + ((ContentInfo) this.f6940b) + "}";
            case 28:
                return super.toString() + "{fragment=" + ((Q2.l) this.f6940b) + "}";
            default:
                return super.toString();
        }
    }

    @Override // Ba.m
    public void u(Ia.f fVar, Ia.b bVar, Ia.f fVar2) {
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.m0(adInfoModel);
    }

    @Override // N3.a
    public void w(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setClick(true);
        ((N3.a) this.f6940b).w(ad);
    }

    @Override // P0.j
    public void x() {
    }

    @Override // M.InterfaceC0560e
    public int y() {
        return ((ContentInfo) this.f6940b).getFlags();
    }

    public I0.a z(C8.a aVar) {
        new C4015c(4);
        aVar.getClass();
        new HashMap();
        throw null;
    }

    public /* synthetic */ q(Object obj, int i7) {
        this.f6939a = i7;
        this.f6940b = obj;
    }

    public q(Context context) {
        this.f6939a = 10;
        this.f6940b = new F2.d(context, 0);
    }

    public q(Ya.l storageManager, na.z moduleDescriptor, qc.c classDataFinder, Ba.d annotationAndConstantLoader, C4571d packageFragmentProvider, Y1.h notFoundClasses, C0722l kotlinTypeChecker, Fa.g typeAttributeTranslators) {
        InterfaceC3929d interfaceC3929dI;
        InterfaceC3927b interfaceC3927bI;
        this.f6939a = 3;
        Va.k configuration = Va.k.f8013c;
        C4229e errorReporter = C4229e.f36096b;
        C4418b lookupTracker = C4418b.f37286a;
        Va.k contractDeserializer = Va.i.f7994a;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(classDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(typeAttributeTranslators, "typeAttributeTranslators");
        ha.i iVar = moduleDescriptor.f35195d;
        C3722j c3722j = iVar instanceof C3722j ? (C3722j) iVar : null;
        this.f6940b = new Va.j(storageManager, moduleDescriptor, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, errorReporter, Ba.g.f604b, K9.w.f4882a, notFoundClasses, (c3722j == null || (interfaceC3927bI = c3722j.I()) == null) ? C3926a.f34517b : interfaceC3927bI, (c3722j == null || (interfaceC3929dI = c3722j.I()) == null) ? C3926a.f34519d : interfaceC3929dI, Ha.h.f3865a, kotlinTypeChecker, new Rb.c(storageManager), typeAttributeTranslators.f3075b, Va.k.f8016f);
    }

    public q(int i7) {
        this.f6939a = i7;
        switch (i7) {
            case 14:
                this.f6940b = new HashMap();
                break;
            case 17:
                this.f6940b = new Object();
                break;
            case 20:
                this.f6940b = new Stack();
                break;
            case 27:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
                Tb.m delegate = new Tb.m(Sb.c.f7393h, timeUnit);
                Intrinsics.checkNotNullParameter(delegate, "delegate");
                this.f6940b = delegate;
                break;
            default:
                this.f6940b = new H2.z(7);
                break;
        }
    }

    public q(ContentInfo contentInfo) {
        this.f6939a = 24;
        contentInfo.getClass();
        this.f6940b = AbstractC0352d.o(contentInfo);
    }
}
