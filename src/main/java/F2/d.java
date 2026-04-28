package F2;

import A0.z;
import android.content.Context;
import com.facebook.appevents.i;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p0.InterfaceC4178g;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC4178g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2909a;

    public d(Context context, int i7) {
        switch (i7) {
            case 1:
                this.f2909a = context.getApplicationContext();
                break;
            default:
                this.f2909a = context;
                break;
        }
    }

    @Override // p0.InterfaceC4178g
    public void a(i iVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new z("EmojiCompatInitializer", 1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new com.vungle.ads.b(7, this, iVar, threadPoolExecutor));
    }
}
