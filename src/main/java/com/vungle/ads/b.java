package com.vungle.ads;

import android.os.Handler;
import android.webkit.WebView;
import com.facebook.appevents.g;
import com.facebook.appevents.i;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.AssetDownloader;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.load.BaseAdLoader$assetDownloadListener$1;
import com.vungle.ads.internal.load.DefaultAdLoader;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.Response;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.util.LogEntry;
import java.util.concurrent.ThreadPoolExecutor;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import p0.C4181j;
import p0.C4184m;
import p0.C4185n;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30859d;

    public /* synthetic */ b(int i7, Object obj, Object obj2, Object obj3) {
        this.f30856a = i7;
        this.f30857b = obj;
        this.f30858c = obj2;
        this.f30859d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30856a) {
            case 0:
                AnalyticsClient.m120logError$lambda2((Sdk.SDKError.Reason) this.f30857b, (String) this.f30858c, (LogEntry) this.f30859d);
                return;
            case 1:
                AssetDownloader.m195download$lambda0((DownloadRequest) this.f30857b, (AssetDownloader) this.f30858c, (AssetDownloadListener) this.f30859d);
                return;
            case 2:
                BaseAdLoader$assetDownloadListener$1.m205onError$lambda0((BaseAdLoader) this.f30857b, (DownloadRequest) this.f30858c, (AssetDownloadListener.DownloadError) this.f30859d);
                return;
            case 3:
                DefaultAdLoader.AnonymousClass1.m208onResponse$lambda0((DefaultAdLoader) this.f30857b, (Placement) this.f30858c, (Response) this.f30859d);
                return;
            case 4:
                VungleWebClient.m246shouldOverrideUrlLoading$lambda6$lambda1$lambda0((VungleWebClient) this.f30857b, (WebView) this.f30859d, (String) this.f30858c);
                return;
            case 5:
                VungleWebClient.m245shouldOverrideUrlLoading$lambda6$lambda1((VungleWebClient) this.f30857b, (Handler) this.f30858c, (WebView) this.f30859d);
                return;
            case 6:
                ((PAGView) this.f30857b).a((String) this.f30858c, (PAGFile.LoadListener) this.f30859d);
                return;
            default:
                F2.d dVar = (F2.d) this.f30857b;
                i iVar = (i) this.f30858c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f30859d;
                dVar.getClass();
                try {
                    C4185n c4185nE = g.e(dVar.f2909a);
                    if (c4185nE == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C4184m c4184m = (C4184m) c4185nE.f35802a;
                    synchronized (c4184m.f35796d) {
                        c4184m.f35798f = threadPoolExecutor;
                        break;
                    }
                    c4185nE.f35802a.a(new C4181j(iVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    iVar.o(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }

    public /* synthetic */ b(VungleWebClient vungleWebClient, WebView webView, String str) {
        this.f30856a = 4;
        this.f30857b = vungleWebClient;
        this.f30859d = webView;
        this.f30858c = str;
    }
}
