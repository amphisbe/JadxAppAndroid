package com.vungle.ads.internal;

import C1.G;
import M.C0580o;
import W9.l;
import W9.p;
import android.app.job.JobParameters;
import android.os.Process;
import android.os.StrictMode;
import android.webkit.WebView;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0909k;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.unity3d.services.store.core.api.Store;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.internal.load.DefaultAdLoader;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.platform.AndroidPlatform;
import com.vungle.ads.internal.session.UnclosedAdDetector;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.util.ImageLoader;
import com.zhpan.bannerview.BannerViewPager;
import d.AbstractActivityC3295p;
import d.z;
import i4.C3675f;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import o7.h;
import org.libpag.PAGFile;
import p6.n;
import p6.o;
import q6.ThreadFactoryC4272a;
import q6.i;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30869c;

    public /* synthetic */ b(int i7, Object obj, Object obj2) {
        this.f30867a = i7;
        this.f30868b = obj;
        this.f30869c = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        O6.a aVar;
        switch (this.f30867a) {
            case 0:
                VungleInternal.m193getAvailableBidTokensAsync$lambda6((BidTokenCallback) this.f30868b, this.f30869c);
                return;
            case 1:
                DefaultAdLoader.AnonymousClass1.m207onFailure$lambda1((DefaultAdLoader) this.f30868b, (Throwable) this.f30869c);
                return;
            case 2:
                AndroidPlatform.m219getUserAgentLazy$lambda0((AndroidPlatform) this.f30868b, (L.a) this.f30869c);
                return;
            case 3:
                UnclosedAdDetector.m234writeUnclosedAdToFile$lambda5((UnclosedAdDetector) this.f30868b, (String) this.f30869c);
                return;
            case 4:
                VungleWebClient.m248shouldOverrideUrlLoading$lambda6$lambda5$lambda4$lambda3((VungleWebClient) this.f30868b, (WebView) this.f30869c);
                return;
            case 5:
                ImageLoader.m252getImageSize$lambda1((String) this.f30868b, (p) this.f30869c);
                return;
            case 6:
                ImageLoader.m251displayImage$lambda0((String) this.f30868b, (l) this.f30869c);
                return;
            case 7:
                AbstractActivityC3295p this$0 = (AbstractActivityC3295p) this.f30868b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                z dispatcher = (z) this.f30869c;
                Intrinsics.checkNotNullParameter(dispatcher, "$dispatcher");
                this$0.getLifecycle().addObserver(new C0580o(2, dispatcher, this$0));
                return;
            case 8:
                Runnable runnable = (Runnable) this.f30869c;
                G g10 = (G) this.f30868b;
                g10.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    g10.a();
                }
            case 9:
                C3675f this$02 = (C3675f) this.f30868b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Ref.IntRef defaultSection = (Ref.IntRef) this.f30869c;
                Intrinsics.checkNotNullParameter(defaultSection, "$defaultSection");
                RecyclerView sectionRv = ((AbstractC0909k) this$02.getBinding()).f11373t;
                Intrinsics.checkNotNullExpressionValue(sectionRv, "sectionRv");
                fc.a.n(sectionRv).p(defaultSection.element, true);
                ((AbstractC0909k) this$02.getBinding()).f11372s.smoothScrollToPosition(defaultSection.element);
                return;
            case 10:
                Store.lambda$isFeatureSupported$0((Integer) this.f30868b, (String) this.f30869c);
                return;
            case 11:
                FilePreferences.m217apply$lambda0((FilePreferences) this.f30868b, (HashMap) this.f30869c);
                return;
            case 12:
                PAGFile.a((String) this.f30868b, (PAGFile.LoadListener) this.f30869c);
                return;
            case 13:
                o oVar = (o) this.f30868b;
                O6.b bVar = (O6.b) this.f30869c;
                if (oVar.f36078b != o.f36076d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (oVar) {
                    aVar = oVar.f36077a;
                    oVar.f36077a = null;
                    oVar.f36078b = bVar;
                    break;
                }
                aVar.e(bVar);
                return;
            case 14:
                n nVar = (n) this.f30868b;
                O6.b bVar2 = (O6.b) this.f30869c;
                synchronized (nVar) {
                    try {
                        if (nVar.f36074b == null) {
                            nVar.f36073a.add(bVar2);
                        } else {
                            nVar.f36074b.add(bVar2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 15:
                ThreadFactoryC4272a threadFactoryC4272a = (ThreadFactoryC4272a) this.f30868b;
                Process.setThreadPriority(threadFactoryC4272a.f36351c);
                StrictMode.ThreadPolicy threadPolicy = threadFactoryC4272a.f36352d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f30869c).run();
                return;
            case 16:
                Callable callable = (Callable) this.f30868b;
                i iVar = (i) ((h) this.f30869c).f35541b;
                try {
                    iVar.i(callable.call());
                    return;
                } catch (Exception e2) {
                    iVar.j(e2);
                    return;
                }
            case 17:
                BannerViewPager.b((BannerViewPager) this.f30868b, (List) this.f30869c);
                return;
            case 18:
                int i7 = JobInfoSchedulerService.f19989a;
                ((JobInfoSchedulerService) this.f30868b).jobFinished((JobParameters) this.f30869c, false);
                return;
            default:
                ((v6.l) this.f30868b).c((String) this.f30869c, Boolean.FALSE);
                return;
        }
    }
}
