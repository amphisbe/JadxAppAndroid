package com.kwai.network.a;

import android.text.TextUtils;
import com.kwai.network.a.c0;
import com.ss.texturerender.TextureRenderKeys;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.Metadata;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kwai/network/sdk/core/network/service/NetworkServiceDelegate;", "Lcom/kuaishou/overseas/ads/service/INetworkService;", "<init>", "()V", "T", "Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;", AdActivity.REQUEST_KEY_EXTRA, "Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;", TextureRenderKeys.KEY_IS_CALLBACK, "LJ9/A;", "post", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;)V", "adCore_release"}, k = 1, mv = {1, 4, 1})
public final class lr implements c0 {

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c0.c f22667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ mr f22668b;

        public a(c0.c cVar, mr mrVar) {
            this.f22667a = cVar;
            this.f22668b = mrVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            c0.c cVar = this.f22667a;
            if (cVar != null && !TextUtils.isEmpty("")) {
                ((u5) cVar).f23365a.put("trace-context", "{\"laneId\":\"\"}");
            }
            c0 c0VarA = y5.f23742b.a();
            if (c0VarA == null) {
                gc.c("NetworkService", "network service is null");
                return;
            }
            try {
                c0VarA.a(this.f22667a, this.f22668b);
            } catch (Throwable th) {
                gc.a("NetworkService", "network service post error", th);
                mr mrVar = this.f22668b;
                c0.c cVar2 = this.f22667a;
                RuntimeException runtimeException = new RuntimeException(th);
                mrVar.getClass();
                mr.f22759d++;
                mr.f22758c++;
                gc.c("NetworkService", "onNetWorkException " + runtimeException.getMessage());
                mrVar.a(cVar2, (Exception) runtimeException, new c0.b.a(-1));
                mrVar.a("onFailure", cVar2, runtimeException);
            }
        }
    }

    @Override // com.kwai.network.a.c0
    public <T> void a(c0.c cVar, c0.b<T> bVar) {
        g7.f22144a.submit(new a(cVar, new mr(bVar)));
    }
}
