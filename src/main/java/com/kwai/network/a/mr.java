package com.kwai.network.a;

import androidx.core.app.NotificationCompat;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.c0;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001$B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0011\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/kwai/network/sdk/core/network/service/callback/NetWorkCallBack;", "T", "Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;", "", TextureRenderKeys.KEY_IS_CALLBACK, "<init>", "(Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;)V", "Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;", NotificationCompat.CATEGORY_CALL, "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "LJ9/A;", "netWorkException", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/Exception;)V", "Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;", "httpResponse", "onFailure", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/Exception;Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;)V", "response", "onResponse", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/String;Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;)V", "Lcom/kwai/network/framework/adRequest/response/Response;", "parseResponse", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/String;Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;)Lcom/kwai/network/framework/adRequest/response/Response;", "Ljava/lang/Runnable;", "runnable", "runMain", "(Ljava/lang/Runnable;)V", NotificationCompat.CATEGORY_STATUS, "tryReportNetWorkException", "(Ljava/lang/String;Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/Exception;)V", "Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;", "", "callbacked", "Z", "Companion", "adCore_release"}, k = 1, mv = {1, 4, 1})
public final class mr<T> implements c0.b<String> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile int f22758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile int f22759d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f22760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0.b<T> f22761b;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c0.c f22763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Exception f22764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c0.b.a f22765d;

        public a(c0.c cVar, Exception exc, c0.b.a aVar) {
            this.f22763b = cVar;
            this.f22764c = exc;
            this.f22765d = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c0.b<T> bVar = mr.this.f22761b;
            if (bVar != null) {
                bVar.a(this.f22763b, this.f22764c, this.f22765d);
            }
        }
    }

    public mr(c0.b<T> bVar) {
        this.f22761b = bVar;
    }

    @Override // com.kwai.network.a.c0.b
    public void a(c0.c cVar, Exception exc, c0.b.a httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        if (this.f22760a) {
            gc.c("NetworkService", "onFailure callbacked");
            return;
        }
        this.f22760a = true;
        a(new a(cVar, exc, httpResponse));
        a6.c(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0190  */
    /* JADX WARN: Type inference failed for: r0v37, types: [DATA, com.kwai.network.a.u7] */
    /* JADX WARN: Type inference failed for: r12v11, types: [DATA, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9, types: [DATA, java.lang.CharSequence, java.lang.String] */
    @Override // com.kwai.network.a.c0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.kwai.network.a.c0.c r20, java.lang.String r21, com.kwai.network.a.c0.b.a r22) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.mr.a(com.kwai.network.a.c0$c, java.lang.Object, com.kwai.network.a.c0$b$a):void");
    }

    public final void a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        f0 f0Var = (f0) ServiceManager.get(f0.class);
        if (f0Var != null) {
            f0Var.a(runnable);
        }
    }

    public final void a(String str, c0.c cVar, Exception exc) throws JSONException {
        String strB;
        String message;
        StringBuilder sb2 = new StringBuilder("tryReportNetWorkException ");
        sb2.append(str);
        sb2.append(' ');
        sb2.append(exc != null ? exc.getMessage() : null);
        gc.c("NetworkService", sb2.toString());
        if (f22759d <= 5 && f22758c <= 50) {
            JSONObject jSONObject = new JSONObject();
            String str2 = " ";
            if (cVar == null || (strB = cVar.b()) == null) {
                strB = " ";
            }
            jSONObject.put("url", strB);
            jSONObject.put("error_times", f22759d);
            jSONObject.put("total_error_times", f22758c);
            if (exc != null && (message = exc.getMessage()) != null) {
                str2 = message;
            }
            jSONObject.put("msg", str2);
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, str);
            ((d9) c9.f21864d).b("alliance_network_error", jSONObject);
        }
    }
}
