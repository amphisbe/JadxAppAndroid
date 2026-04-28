package A0;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.view.View;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.preRender.PreRenderController;
import com.ss.ttvideoengine.strategy.preload.PreloadSync;
import com.ss.ttvideoengine.utils.Error;
import d.C3293n;
import f.C3414e;
import f.InterfaceC3411b;
import java.io.Serializable;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39d;

    public /* synthetic */ j(TTVideoEngineImpl tTVideoEngineImpl, View view, int i7) {
        this.f36a = 3;
        this.f38c = tTVideoEngineImpl;
        this.f39d = view;
        this.f37b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f36a) {
            case 0:
                for (m mVar : (CopyOnWriteArraySet) this.f38c) {
                    if (!mVar.f43d) {
                        int i7 = this.f37b;
                        if (i7 != -1) {
                            mVar.f41b.c(i7);
                        }
                        mVar.f42c = true;
                        ((k) this.f39d).invoke(mVar.f40a);
                    }
                }
                break;
            case 1:
                ((B1.a) this.f38c).f428b.c(this.f37b, (Serializable) this.f39d);
                break;
            case 2:
                ((MaxAdPlacer) this.f38c).a(this.f37b, (Collection) this.f39d);
                break;
            case 3:
                ((TTVideoEngineImpl) this.f38c).lambda$setDisplayMode$0((View) this.f39d, this.f37b);
                break;
            case 4:
                ((PreRenderController) this.f38c).lambda$callbackError$2(this.f37b, (Error) this.f39d);
                break;
            case 5:
                ((PreloadSync) this.f38c).lambda$onResult$0(this.f37b, (String) this.f39d);
                break;
            case 6:
                C3293n this$0 = (C3293n) this.f38c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Serializable serializable = (Serializable) ((Z6.a) this.f39d).f8862b;
                String str = (String) this$0.f31691a.get(Integer.valueOf(this.f37b));
                if (str != null) {
                    C3414e c3414e = (C3414e) this$0.f31695e.get(str);
                    if ((c3414e != null ? c3414e.f31682a : null) == null) {
                        this$0.f31697g.remove(str);
                        this$0.f31696f.put(str, serializable);
                    } else {
                        InterfaceC3411b interfaceC3411b = c3414e.f31682a;
                        Intrinsics.checkNotNull(interfaceC3411b, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                        if (this$0.f31694d.remove(str)) {
                            interfaceC3411b.onActivityResult(serializable);
                        }
                    }
                    break;
                }
                break;
            case 7:
                C3293n this$02 = (C3293n) this.f38c;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                IntentSender.SendIntentException e2 = (IntentSender.SendIntentException) this.f39d;
                Intrinsics.checkNotNullParameter(e2, "$e");
                this$02.a(this.f37b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", e2));
                break;
            default:
                ((o.s) this.f38c).onGreatestScrollPercentageIncreased(this.f37b, (Bundle) this.f39d);
                break;
        }
    }

    public /* synthetic */ j(Object obj, int i7, int i9, Object obj2) {
        this.f36a = i9;
        this.f38c = obj;
        this.f37b = i7;
        this.f39d = obj2;
    }
}
