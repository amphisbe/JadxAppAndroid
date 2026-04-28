package A4;

import A0.u;
import C0.AbstractC0352d;
import H2.B;
import H2.C;
import H2.C0489b;
import H2.InterfaceC0488a;
import H2.r;
import H2.w;
import J9.A;
import K9.t;
import M.AbstractC0561e0;
import M.C0562f;
import M.H;
import M.InterfaceC0556c;
import M.InterfaceC0592z;
import M.L0;
import R1.x;
import X6.G;
import Za.AbstractC0685y;
import a.AbstractC0687a;
import a5.AbstractC0702b;
import android.app.UiModeManager;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.ContentInfo;
import android.view.View;
import android.view.WindowInsetsController;
import android.webkit.WebView;
import androidx.profileinstaller.ProfileInstallReceiver;
import b1.C0835j;
import b1.InterfaceC0833h;
import com.example.shortsky.modules.settings.LanguageActivity;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3799N;
import ka.InterfaceC3800O;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import ka.InterfaceC3827v;
import ka.V;
import kotlin.jvm.internal.Intrinsics;
import l5.C3844a;
import l5.C3845b;
import n6.C4034b;
import na.AbstractC4050F;
import na.AbstractC4087y;
import na.C4051G;
import na.C4052H;
import na.C4053I;
import na.C4070h;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;
import y0.F;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements OnTitleBarListener, B1.c, Ba.m, Y2.a, InterfaceC0592z, r, InterfaceC0488a, B2.b, B, InterfaceC3819n, InterfaceC0556c, Q2.k, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f153b;

    public /* synthetic */ i(Object obj, int i7) {
        this.f152a = i7;
        this.f153b = obj;
    }

    public void A(InterfaceC3799N interfaceC3799N, StringBuilder sb2, String str) {
        Ka.i iVar = (Ka.i) this.f153b;
        Ka.m mVar = iVar.f4917d;
        int iOrdinal = ((Ka.r) mVar.H.a(mVar, Ka.m.f4937X[32])).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                z(interfaceC3799N, sb2);
                return;
            } else {
                if (iOrdinal != 2) {
                    throw new A0.f();
                }
                return;
            }
        }
        iVar.K(interfaceC3799N, sb2);
        sb2.append(str.concat(" for "));
        InterfaceC3800O interfaceC3800OF0 = ((AbstractC4050F) interfaceC3799N).F0();
        Intrinsics.checkNotNullExpressionValue(interfaceC3800OF0, "getCorrespondingProperty(...)");
        Ka.i.n(iVar, interfaceC3800OF0, sb2);
    }

    @Override // M.InterfaceC0556c
    public void a(Uri uri) {
        ((ContentInfo.Builder) this.f153b).setLinkUri(uri);
    }

    @Override // M.InterfaceC0556c
    public void b(int i7) {
        ((ContentInfo.Builder) this.f153b).setFlags(i7);
    }

    @Override // M.InterfaceC0556c
    public C0562f build() {
        return new C0562f(new R1.q(((ContentInfo.Builder) this.f153b).build()));
    }

    @Override // B1.c
    public void c(int i7, Serializable serializable) {
        String str;
        switch (i7) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i7 == 6 || i7 == 7 || i7 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f153b).setResultCode(i7);
    }

    @Override // Y2.a
    public Object create() {
        B8.d dVar = (B8.d) this.f153b;
        return new D2.k((D2.n) dVar.f577c, (com.facebook.applinks.a) dVar.f578d);
    }

    @Override // R1.x
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) fc.a.d(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f153b).createWebView(webView));
    }

    @Override // R1.x
    public String[] d() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f153b).getSupportedFeatures();
    }

    @Override // B1.c
    public void e() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public JSONObject f(View view) {
        int currentModeType;
        switch (this.f152a) {
            case 16:
                if (view == null) {
                    return L7.b.a(0, 0, 0, 0);
                }
                int width = view.getWidth();
                int height = view.getHeight();
                int[] iArr = (int[]) this.f153b;
                view.getLocationOnScreen(iArr);
                return L7.b.a(iArr[0], iArr[1], width, height);
            default:
                JSONObject jSONObjectA = V7.b.a(0, 0, 0, 0);
                UiModeManager uiModeManager = AbstractC0687a.f9041a;
                try {
                    jSONObjectA.put("noOutputDevice", V7.a.f7953a[AbstractC4428f.d((uiModeManager == null || (currentModeType = uiModeManager.getCurrentModeType()) == 1 || currentModeType != 4) ? 2 : android.support.v4.media.session.a.f9203a)] == 1);
                    break;
                } catch (JSONException e2) {
                    AbstractC0702b.b("Error with setting output device status", e2);
                }
                return jSONObjectA;
        }
    }

    @Override // ka.InterfaceC3819n
    public Object g(C4052H descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        A(descriptor, builder, "getter");
        return A.f4453a;
    }

    @Override // R1.x
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) fc.a.d(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f153b).getStatics());
    }

    @Override // R1.x
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) fc.a.d(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f153b).getWebkitToCompatConverter());
    }

    @Override // ka.InterfaceC3819n
    public /* bridge */ /* synthetic */ Object h(InterfaceC3827v interfaceC3827v, Object obj) {
        z(interfaceC3827v, (StringBuilder) obj);
        return A.f4453a;
    }

    @Override // Ba.m
    public void i() {
    }

    @Override // Ba.m
    public Ba.n j(Ia.f fVar) {
        String strB = fVar.b();
        if ("d1".equals(strB)) {
            return new Ca.c(this, 0);
        }
        if ("d2".equals(strB)) {
            return new Ca.c(this, 1);
        }
        return null;
    }

    @Override // Ba.m
    public Ba.m k(Ia.b bVar, Ia.f fVar) {
        return null;
    }

    @Override // B2.b
    public boolean k0(Object obj, File file, B2.h hVar) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        E2.f fVar = (E2.f) this.f153b;
        byte[] bArr = (byte[]) fVar.c(byte[].class, 65536);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i7 = inputStream.read(bArr);
                        if (i7 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i7);
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        fVar.g(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        fVar.g(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                fVar.g(bArr);
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e = e10;
        }
    }

    @Override // H2.B
    public com.bumptech.glide.load.data.e l(Uri uri) {
        return new com.bumptech.glide.load.data.m(1, uri, (ContentResolver) this.f153b);
    }

    @Override // Ba.m
    public void m(Ia.f fVar, Na.f fVar2) {
    }

    @Override // ka.InterfaceC3819n
    public Object n(C4053I descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        A(descriptor, builder, "setter");
        return A.f4453a;
    }

    @Override // ka.InterfaceC3819n
    public Object o(C4051G descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Ka.i.n((Ka.i) this.f153b, descriptor, builder);
        return A.f4453a;
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        Object obj = this.f153b;
        switch (this.f152a) {
            case 7:
                AppBarLayout appBarLayout = (AppBarLayout) obj;
                appBarLayout.getClass();
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                L0 l02 = appBarLayout.getFitsSystemWindows() ? l0 : null;
                if (!Objects.equals(appBarLayout.f20042g, l02)) {
                    appBarLayout.f20042g = l02;
                    appBarLayout.setWillNotDraw(!(appBarLayout.f20055v != null && appBarLayout.getTopInset() > 0));
                    appBarLayout.requestLayout();
                }
                break;
            default:
                I5.m mVar = (I5.m) obj;
                I5.l lVar = mVar.f4064m;
                if (lVar != null) {
                    mVar.f4059f.f20116W.remove(lVar);
                }
                I5.l lVar2 = new I5.l(mVar.f4062i, l0);
                mVar.f4064m = lVar2;
                lVar2.e(mVar.getWindow());
                BottomSheetBehavior bottomSheetBehavior = mVar.f4059f;
                I5.l lVar3 = mVar.f4064m;
                ArrayList arrayList = bottomSheetBehavior.f20116W;
                if (!arrayList.contains(lVar3)) {
                    arrayList.add(lVar3);
                }
                break;
        }
        return l0;
    }

    @Override // com.hjq.bar.OnTitleBarListener
    public void onLeftClick(TitleBar titleBar) {
        switch (this.f152a) {
            case 0:
                ((LanguageActivity) this.f153b).finish();
                break;
            default:
                ((WithdrawActivity) this.f153b).finish();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0052  */
    @Override // ka.InterfaceC3819n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object p(na.C4070h r21, java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: A4.i.p(na.h, java.lang.Object):java.lang.Object");
    }

    public void q(D1.a... migrations) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        for (D1.a aVar : migrations) {
            int i7 = aVar.f1228a;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f153b;
            Integer numValueOf = Integer.valueOf(i7);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            int i9 = aVar.f1229b;
            if (treeMap2.containsKey(Integer.valueOf(i9))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i9)) + " with " + aVar);
            }
            treeMap2.put(Integer.valueOf(i9), aVar);
        }
    }

    @Override // H2.r
    public H2.q q0(w wVar) {
        switch (this.f152a) {
            case 9:
                return new C0489b(0, (AssetManager) this.f153b, this);
            case 10:
            case 12:
            default:
                return new I2.a((i) this.f153b);
            case 11:
                return new C0489b((Resources) this.f153b, wVar.a(Uri.class, ParcelFileDescriptor.class));
            case 13:
                return new C(this);
        }
    }

    public void r(G sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        ((o5.n) ((l5.e) ((O6.b) this.f153b).get())).a("FIREBASE_APPQUALITY_SESSION", new C3845b("json"), new F0.r(this, 12)).y(new C3844a(sessionEvent, l5.c.f34142a), new com.facebook.appevents.l(18));
    }

    @Override // Ba.m
    public void s(Ia.f fVar, Object obj) {
        String strB = fVar.b();
        boolean zEquals = "k".equals(strB);
        Ca.e eVar = (Ca.e) this.f153b;
        if (zEquals) {
            if (obj instanceof Integer) {
                Ca.a.f1029b.getClass();
                Ca.a aVar = (Ca.a) Ca.a.f1030c.get((Integer) obj);
                if (aVar == null) {
                    aVar = Ca.a.f1031d;
                }
                eVar.f1057g = aVar;
                return;
            }
            return;
        }
        if ("mv".equals(strB)) {
            if (obj instanceof int[]) {
                eVar.f1051a = (int[]) obj;
                return;
            }
            return;
        }
        if ("xs".equals(strB)) {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.isEmpty()) {
                    return;
                }
                eVar.f1052b = str;
                return;
            }
            return;
        }
        if ("xi".equals(strB)) {
            if (obj instanceof Integer) {
                eVar.f1053c = ((Integer) obj).intValue();
            }
        } else if ("pn".equals(strB) && (obj instanceof String) && !((String) obj).isEmpty()) {
            eVar.getClass();
        }
    }

    @Override // M.InterfaceC0556c
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f153b).setExtras(bundle);
    }

    public D6.c t(JSONObject jSONObject) throws JSONException {
        D6.f cVar;
        int i7 = jSONObject.getInt("settings_version");
        if (i7 != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i7 + ". Using default settings values.", null);
            cVar = new N6.e(4);
        } else {
            cVar = new Rb.c(4);
        }
        return cVar.g((C4034b) this.f153b, jSONObject);
    }

    public String toString() {
        switch (this.f152a) {
            case 21:
                return super.toString() + "{fragment=" + ((Q2.i) this.f153b) + "}";
            default:
                return super.toString();
        }
    }

    @Override // Ba.m
    public void u(Ia.f fVar, Ia.b bVar, Ia.f fVar2) {
    }

    public F v(R0.k kVar, InterfaceC0833h interfaceC0833h) {
        u uVar = (u) this.f153b;
        F F10 = null;
        int i7 = 0;
        while (true) {
            try {
                kVar.peekFully(uVar.f70c, 0, 10, false);
                uVar.y(0);
                if (uVar.q() != 4801587) {
                    break;
                }
                uVar.z(3);
                int iN = uVar.n();
                int i9 = iN + 10;
                if (F10 == null) {
                    byte[] bArr = new byte[i9];
                    System.arraycopy(uVar.f70c, 0, bArr, 0, 10);
                    kVar.peekFully(bArr, 10, iN, false);
                    F10 = new C0835j(interfaceC0833h).F(i9, bArr);
                } else {
                    kVar.c(iN, false);
                }
                i7 += i9;
            } catch (EOFException unused) {
            }
        }
        kVar.f6871f = 0;
        kVar.c(i7, false);
        return F10;
    }

    public synchronized void w(A2.c cVar) {
        cVar.f114b = null;
        cVar.f115c = null;
        ((ArrayDeque) this.f153b).offer(cVar);
    }

    @Override // H2.InterfaceC0488a
    public com.bumptech.glide.load.data.e x(AssetManager assetManager, String str) {
        return new com.bumptech.glide.load.data.j(assetManager, str, 1);
    }

    public Object y(AbstractC4087y classifier, StringBuilder builder) {
        C4070h c4070hT;
        String str;
        Intrinsics.checkNotNullParameter(classifier, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Ka.i iVar = (Ka.i) this.f153b;
        iVar.getClass();
        boolean z3 = classifier.getKind() == EnumC3812g.f34005d;
        if (!iVar.r()) {
            iVar.y(builder, classifier, null);
            List listM = classifier.M();
            Intrinsics.checkNotNullExpressionValue(listM, "getContextReceivers(...)");
            iVar.B(builder, listM);
            if (!z3) {
                C3821p visibility = classifier.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                iVar.h0(visibility, builder);
            }
            if ((classifier.getKind() != EnumC3812g.f34003b || classifier.h() != EnumC3786A.f33965e) && (!classifier.getKind().a() || classifier.h() != EnumC3786A.f33962b)) {
                EnumC3786A enumC3786AH = classifier.h();
                Intrinsics.checkNotNullExpressionValue(enumC3786AH, "getModality(...)");
                iVar.L(enumC3786AH, builder, Ka.i.v(classifier));
            }
            iVar.K(classifier, builder);
            iVar.N(builder, iVar.q().contains(Ka.j.f4925h) && classifier.q(), "inner");
            iVar.N(builder, iVar.q().contains(Ka.j.j) && classifier.r0(), "data");
            iVar.N(builder, iVar.q().contains(Ka.j.k) && classifier.isInline(), "inline");
            iVar.N(builder, iVar.q().contains(Ka.j.f4932q) && classifier.isValue(), AppMeasurementSdk.ConditionalUserProperty.VALUE);
            iVar.N(builder, iVar.q().contains(Ka.j.f4931p) && classifier.S(), "fun");
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            if (classifier instanceof V) {
                str = "typealias";
            } else if (classifier.O()) {
                str = "companion object";
            } else {
                int iOrdinal = classifier.getKind().ordinal();
                if (iOrdinal == 0) {
                    str = "class";
                } else if (iOrdinal == 1) {
                    str = "interface";
                } else if (iOrdinal == 2) {
                    str = "enum class";
                } else if (iOrdinal == 3) {
                    str = "enum entry";
                } else if (iOrdinal == 4) {
                    str = "annotation class";
                } else {
                    if (iOrdinal != 5) {
                        throw new A0.f();
                    }
                    str = "object";
                }
            }
            builder.append(iVar.I(str));
        }
        boolean zL = La.e.l(classifier);
        Ka.m mVar = iVar.f4917d;
        if (zL) {
            if (((Boolean) mVar.f4944G.a(mVar, Ka.m.f4937X[31])).booleanValue()) {
                if (iVar.r()) {
                    builder.append("companion object");
                }
                Ka.i.X(builder);
                InterfaceC3817l interfaceC3817lD = classifier.d();
                if (interfaceC3817lD != null) {
                    builder.append("of ");
                    Ia.f name = interfaceC3817lD.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    builder.append(iVar.O(name, false));
                }
            }
            if (iVar.u() || !Intrinsics.areEqual(classifier.getName(), Ia.h.f4120b)) {
                if (!iVar.r()) {
                    Ka.i.X(builder);
                }
                Ia.f name2 = classifier.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                builder.append(iVar.O(name2, true));
            }
        } else {
            if (!iVar.r()) {
                Ka.i.X(builder);
            }
            iVar.P(classifier, builder, true);
        }
        if (!z3) {
            List listG = classifier.g();
            Intrinsics.checkNotNullExpressionValue(listG, "getDeclaredTypeParameters(...)");
            iVar.d0(listG, builder, false);
            iVar.z(classifier, builder);
            if (!classifier.getKind().a()) {
                if (((Boolean) mVar.f4968i.a(mVar, Ka.m.f4937X[7])).booleanValue() && (c4070hT = classifier.t()) != null) {
                    builder.append(" ");
                    iVar.y(builder, c4070hT, null);
                    C4070h c4070h = c4070hT;
                    C3821p visibility2 = c4070h.getVisibility();
                    Intrinsics.checkNotNullExpressionValue(visibility2, "getVisibility(...)");
                    iVar.h0(visibility2, builder);
                    builder.append(iVar.I("constructor"));
                    List listW = c4070h.w();
                    Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                    iVar.g0(listW, c4070hT.U(), builder);
                }
            }
            if (!((Boolean) mVar.f4981x.a(mVar, Ka.m.f4937X[22])).booleanValue() && !ha.i.E(classifier.f())) {
                Collection collectionE = classifier.l().e();
                Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
                if (!collectionE.isEmpty() && (collectionE.size() != 1 || !ha.i.x((AbstractC0685y) collectionE.iterator().next()))) {
                    Ka.i.X(builder);
                    builder.append(": ");
                    t.H0(collectionE, builder, ", ", (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, -1, "...", (112 & 64) != 0 ? null : new Ka.h(iVar, 1));
                }
            }
            iVar.i0(builder, listG);
        }
        return A.f4453a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(ka.InterfaceC3827v r11, java.lang.StringBuilder r12) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: A4.i.z(ka.v, java.lang.StringBuilder):void");
    }

    public i(O6.b transportFactoryProvider) {
        this.f152a = 29;
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.f153b = transportFactoryProvider;
    }

    public i(View view) {
        this.f152a = 19;
        if (Build.VERSION.SDK_INT >= 30) {
            H h9 = new H(view, 15);
            h9.f5471d = view;
            this.f153b = h9;
            return;
        }
        this.f153b = new V6.c(view, 15);
    }

    public i(WindowInsetsController windowInsetsController) {
        this.f152a = 19;
        H h9 = new H(null, 15);
        h9.f5472e = windowInsetsController;
        this.f153b = h9;
    }

    public i(Qb.b threadFactory) {
        this.f152a = 26;
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
        this.f153b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
    }

    public i(ClipData clipData, int i7) {
        this.f152a = 18;
        this.f153b = AbstractC0352d.m(clipData, i7);
    }

    public i(int i7) {
        this.f152a = i7;
        switch (i7) {
            case 10:
                this.f153b = new H2.n(500L);
                break;
            case 14:
                this.f153b = new i(10);
                break;
            case 16:
                this.f153b = new int[2];
                break;
            case 20:
                char[] cArr = X2.m.f8308a;
                this.f153b = new ArrayDeque(0);
                break;
            case 23:
                this.f153b = new u(10);
                break;
            case 28:
                this.f153b = new ConcurrentHashMap();
                break;
            default:
                this.f153b = new LinkedHashMap();
                break;
        }
    }
}
