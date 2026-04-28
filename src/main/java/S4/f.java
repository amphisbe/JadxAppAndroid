package S4;

import G0.m;
import W9.p;
import Za.J;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.view.MediatorLiveData;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.impl.C1096g0;
import com.applovin.impl.C1099i;
import com.applovin.impl.EnumC1097h;
import com.applovin.impl.a1;
import com.applovin.impl.h2;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.y1;
import com.applovin.impl.z1;
import com.applovin.sdk.AppLovinAd;
import com.facebook.internal.L;
import com.facebook.v;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.ump.FormError;
import com.kwai.network.a.c0;
import com.kwai.network.a.e6;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.load.BaseAdLoader$assetDownloadListener$1;
import com.vungle.ads.internal.load.MraidJsLoader$downloadJs$1$2;
import com.vungle.ads.internal.model.AdPayload;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import m5.C3922c;
import o3.n;
import o5.h;
import o5.i;
import org.json.JSONObject;
import t5.C4442a;
import x6.C4597f;
import x6.C4598g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7305e;

    public /* synthetic */ f(int i7, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f7301a = i7;
        this.f7303c = obj;
        this.f7302b = obj2;
        this.f7304d = obj3;
        this.f7305e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20, types: [W9.p] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BufferedWriter bufferedWriter;
        Throwable th;
        Exception e2;
        String strE;
        Throwable th2;
        BufferedWriter bufferedWriter2;
        String string;
        boolean z3 = false;
        ?? r22 = this.f7305e;
        ?? r32 = this.f7304d;
        Object obj = this.f7302b;
        Object obj2 = this.f7303c;
        switch (this.f7301a) {
            case 0:
                JSONObject viewData = (JSONObject) obj2;
                String buttonText = (String) obj;
                g this$0 = (g) r22;
                String pathID = (String) r32;
                if (Y4.a.b(g.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(viewData, "$viewData");
                    Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(pathID, "$pathID");
                    try {
                        String strN = L.n(v.a());
                        if (strN == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String lowerCase = strN.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                        float[] fArrC = a.c(lowerCase, viewData);
                        String strE2 = a.e(buttonText, this$0.f7310d, lowerCase);
                        if (fArrC == null) {
                            return;
                        }
                        P4.e eVar = P4.e.f6345a;
                        String[] strArrF = P4.e.f(P4.c.f6335b, new float[][]{fArrC}, new String[]{strE2});
                        if (strArrF == null) {
                            return;
                        }
                        String str = strArrF[0];
                        b.a(pathID, str);
                        if (Intrinsics.areEqual(str, "other")) {
                            return;
                        }
                        HashSet hashSet = g.f7306e;
                        a.j(str, buttonText, fArrC);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (Throwable th3) {
                    Y4.a.a(g.class, th3);
                    return;
                }
            case 1:
                ((a1) obj2).a((com.applovin.impl.adview.a) r32, (Activity) r22, (String) obj);
                return;
            case 2:
                ((h2) obj2).a((ViewGroup) obj, (Activity) r32, (AppLovinFullscreenAdViewObserver) r22);
                return;
            case 3:
                ((C1099i) obj2).a((C1099i.b) r22, (String) obj, (String) r32);
                return;
            case 4:
                l2.b((AppLovinAdViewEventListener) obj2, (AppLovinAd) obj, (AppLovinAdView) r32, (AppLovinAdViewDisplayErrorCode) r22);
                return;
            case 5:
                ((MaxFullscreenAdImpl) obj2).a((Activity) obj, (Context) r32, (EnumC1097h) r22);
                return;
            case 6:
                ((MaxFullscreenAdImpl) obj2).a((String) obj, (String) r32, (Activity) r22);
                return;
            case 7:
                ((com.applovin.impl.privacy.cmp.a) obj2).a((FormError) obj, (C1096g0) r32, (a.InterfaceC0028a) r22);
                return;
            case 8:
                ((EventServiceImpl) obj2).b((String) obj, (Map) r32, (Map) r22);
                return;
            case 9:
                ((com.applovin.impl.sdk.c) obj2).a((File) obj, (c.InterfaceC0031c) r32, (c.a) r22);
                return;
            case 10:
                ImageViewUtils.a((String) obj, (k) obj2, (ImageView) r32, (Uri) r22);
                return;
            case 11:
                ((z1) r32).a((String) obj, (y1) r22, (JSONObject) obj2);
                return;
            case 12:
                ((e6) obj2).a((c0.c) r32, (String) obj, (c0.b) r22);
                return;
            case 13:
                e6.a((String) obj, (c0.c) obj2, (byte[]) r32, (c0.b) r22);
                return;
            case 14:
                VungleInitializer.m183init$lambda2((Context) obj2, (String) obj, (VungleInitializer) r32, r22);
                return;
            case 15:
                BaseAdLoader$assetDownloadListener$1.m206onSuccess$lambda1((File) obj2, (BaseAdLoader$assetDownloadListener$1) obj, (DownloadRequest) r32, (BaseAdLoader) r22);
                return;
            case 16:
                MraidJsLoader$downloadJs$1$2.m211onSuccess$lambda1((File) obj2, (File) obj, (AdPayload) r32, (File) r22);
                return;
            case 17:
                MraidJsLoader$downloadJs$1$2.m210onError$lambda0((AssetDownloadListener.DownloadError) obj2, (DownloadRequest) obj, (AdPayload) r32, (File) r22);
                return;
            case 18:
                ((MintegralMediationAdapter) obj2).getClass();
                Context context = (Context) r32;
                MintegralMediationAdapter.f19982b.init((Map) obj, context, new J(6, context, (InitializationCompleteCallback) r22, z3));
                return;
            case 19:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) obj2;
                Object obj3 = objectRef.element;
                if (obj3 == n.f35403a || !((Boolean) ((p) obj).invoke(obj3, r32)).booleanValue()) {
                    objectRef.element = r32;
                    ((MediatorLiveData) r22).postValue(r32);
                    return;
                }
                return;
            case 20:
                i iVar = (i) obj;
                l5.f fVar = (l5.f) r32;
                h hVar = (h) r22;
                C4442a c4442a = (C4442a) obj2;
                c4442a.getClass();
                Logger logger = C4442a.f37456f;
                try {
                    p5.g gVarA = c4442a.f37459c.a(iVar.f35503a);
                    if (gVarA == null) {
                        String str2 = "Transport backend '" + iVar.f35503a + "' is not registered";
                        logger.warning(str2);
                        fVar.b(new IllegalArgumentException(str2));
                    } else {
                        ((v5.h) c4442a.f37461e).j(new m(10, c4442a, iVar, ((C3922c) gVarA).a(hVar)));
                        fVar.b(null);
                    }
                    return;
                } catch (Exception e10) {
                    logger.warning("Error scheduling event " + e10.getMessage());
                    fVar.b(e10);
                    return;
                }
            default:
                B6.e eVar2 = (B6.e) obj2;
                String str3 = (String) ((AtomicMarkableReference) eVar2.f552g).getReference();
                String str4 = (String) obj;
                C4598g c4598g = (C4598g) eVar2.f547b;
                if (str3 != null) {
                    String str5 = (String) ((AtomicMarkableReference) eVar2.f552g).getReference();
                    ?? r10 = "user-data";
                    File fileB = c4598g.f38758a.b(str4, "user-data");
                    try {
                        try {
                            C4597f c4597f = new C4597f();
                            c4597f.put("userId", str5);
                            string = c4597f.toString();
                            bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileB), C4598g.f38757b));
                        } catch (Exception e11) {
                            e = e11;
                            bufferedWriter2 = null;
                        } catch (Throwable th4) {
                            r10 = 0;
                            th2 = th4;
                            v6.g.b(r10, "Failed to close user metadata file.");
                            throw th2;
                        }
                        try {
                            bufferedWriter2.write(string);
                            bufferedWriter2.flush();
                            r10 = bufferedWriter2;
                        } catch (Exception e12) {
                            e = e12;
                            Log.w("FirebaseCrashlytics", "Error serializing user metadata.", e);
                            r10 = bufferedWriter2;
                        }
                        v6.g.b(r10, "Failed to close user metadata file.");
                    } catch (Throwable th5) {
                        th2 = th5;
                        v6.g.b(r10, "Failed to close user metadata file.");
                        throw th2;
                    }
                    break;
                }
                Map map = (Map) r32;
                if (!map.isEmpty()) {
                    c4598g.h(str4, map, false);
                }
                List list = (List) r22;
                if (list.isEmpty()) {
                    return;
                }
                File fileB2 = c4598g.f38758a.b(str4, "rollouts-state");
                if (list.isEmpty()) {
                    C4598g.g(fileB2, "Rollout state is empty for session: " + str4);
                    return;
                }
                try {
                    strE = C4598g.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileB2), C4598g.f38757b));
                    break;
                } catch (Exception e13) {
                    bufferedWriter = null;
                    e2 = e13;
                } catch (Throwable th6) {
                    bufferedWriter = null;
                    th = th6;
                    v6.g.b(bufferedWriter, "Failed to close rollouts state file.");
                    throw th;
                }
                try {
                    try {
                        bufferedWriter.write(strE);
                        bufferedWriter.flush();
                    } catch (Throwable th7) {
                        th = th7;
                        v6.g.b(bufferedWriter, "Failed to close rollouts state file.");
                        throw th;
                    }
                    break;
                } catch (Exception e14) {
                    e2 = e14;
                    Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e2);
                    C4598g.f(fileB2);
                    break;
                }
                v6.g.b(bufferedWriter, "Failed to close rollouts state file.");
                return;
        }
    }

    public /* synthetic */ f(int i7, String str, Object obj, Object obj2, Object obj3) {
        this.f7301a = i7;
        this.f7302b = str;
        this.f7303c = obj;
        this.f7304d = obj2;
        this.f7305e = obj3;
    }

    public /* synthetic */ f(a1 a1Var, com.applovin.impl.adview.a aVar, Activity activity, String str) {
        this.f7301a = 1;
        this.f7303c = a1Var;
        this.f7304d = aVar;
        this.f7305e = activity;
        this.f7302b = str;
    }

    public /* synthetic */ f(C1099i c1099i, C1099i.b bVar, String str, String str2) {
        this.f7301a = 3;
        this.f7303c = c1099i;
        this.f7305e = bVar;
        this.f7302b = str;
        this.f7304d = str2;
    }

    public /* synthetic */ f(z1 z1Var, String str, y1 y1Var, JSONObject jSONObject) {
        this.f7301a = 11;
        this.f7304d = z1Var;
        this.f7302b = str;
        this.f7305e = y1Var;
        this.f7303c = jSONObject;
    }

    public /* synthetic */ f(e6 e6Var, c0.c cVar, String str, c0.b bVar) {
        this.f7301a = 12;
        this.f7303c = e6Var;
        this.f7304d = cVar;
        this.f7302b = str;
        this.f7305e = bVar;
    }

    public /* synthetic */ f(JSONObject jSONObject, String str, g gVar, String str2) {
        this.f7301a = 0;
        this.f7303c = jSONObject;
        this.f7302b = str;
        this.f7305e = gVar;
        this.f7304d = str2;
    }
}
