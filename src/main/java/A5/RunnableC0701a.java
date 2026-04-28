package a5;

import I4.d;
import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.view.Lifecycle;
import com.applovin.impl.C1133z0;
import com.applovin.impl.Z0;
import com.applovin.impl.h2;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.h;
import com.applovin.impl.t2;
import com.applovin.sdk.AppLovinAd;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.load.MraidJsLoader;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.util.PathProvider;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mb.AbstractC3930a;
import org.json.JSONObject;

/* JADX INFO: renamed from: a5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC0701a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9109f;

    public /* synthetic */ RunnableC0701a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i7) {
        this.f9104a = i7;
        this.f9105b = obj;
        this.f9106c = obj2;
        this.f9107d = obj3;
        this.f9108e = obj4;
        this.f9109f = obj5;
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.String] */
    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.f9104a) {
            case 0:
                Condition condition = (Condition) this.f9109f;
                URL openIdKeyUrl = (URL) this.f9105b;
                Intrinsics.checkNotNullParameter(openIdKeyUrl, "$openIdKeyUrl");
                Ref.ObjectRef result = (Ref.ObjectRef) this.f9106c;
                Intrinsics.checkNotNullParameter(result, "$result");
                String kid = (String) this.f9107d;
                Intrinsics.checkNotNullParameter(kid, "$kid");
                ReentrantLock lock = (ReentrantLock) this.f9108e;
                Intrinsics.checkNotNullParameter(lock, "$lock");
                URLConnection uRLConnectionOpenConnection = openIdKeyUrl.openConnection();
                if (uRLConnectionOpenConnection == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "connection.inputStream");
                        String strP = d.p(new BufferedReader(new InputStreamReader(inputStream, AbstractC3930a.f34522a), 8192));
                        httpURLConnection.getInputStream().close();
                        result.element = new JSONObject(strP).optString(kid);
                        httpURLConnection.disconnect();
                        lock.lock();
                        try {
                            condition.signal();
                        } finally {
                        }
                        break;
                    } catch (Exception e2) {
                        String name = AbstractC0702b.class.getName();
                        String message = e2.getMessage();
                        if (message == null) {
                            message = "Error getting public key";
                        }
                        Log.d(name, message);
                        httpURLConnection.disconnect();
                        lock.lock();
                        try {
                            condition.signal();
                        } finally {
                        }
                        break;
                    }
                    return;
                } catch (Throwable th) {
                    httpURLConnection.disconnect();
                    lock.lock();
                    try {
                        condition.signal();
                        throw th;
                    } finally {
                    }
                }
            case 1:
                ((h2) this.f9105b).a((Lifecycle) this.f9106c, (AppLovinAd) this.f9107d, (ViewGroup) this.f9108e, (Activity) this.f9109f);
                return;
            case 2:
                ((MediationServiceImpl) this.f9105b).a((t2) this.f9106c, (h) this.f9107d, (Activity) this.f9108e, (a.InterfaceC0025a) this.f9109f);
                return;
            case 3:
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f9108e;
                Z0 z02 = (Z0) this.f9109f;
                ((C1133z0) this.f9105b).a((View) this.f9106c, (FrameLayout) this.f9107d, viewTreeObserver, z02);
                return;
            default:
                MraidJsLoader.m209downloadJs$lambda1((MraidJsLoader.DownloadResultListener) this.f9105b, (AdPayload) this.f9106c, (PathProvider) this.f9107d, (Downloader) this.f9108e, (VungleThreadPoolExecutor) this.f9109f);
                return;
        }
    }
}
