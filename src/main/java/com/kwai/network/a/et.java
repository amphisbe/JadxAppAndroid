package com.kwai.network.a;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.w6;
import com.kwai.network.a.wa;
import com.kwai.network.a.ya;
import g8.EnumC3521a;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c})
public class et extends ys {

    public class a extends tb {
        public a(et etVar, Context context) {
            super(context);
        }

        @Override // com.kwai.network.a.tb
        public HttpURLConnection b(String str, Object obj) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(Uri.encode(str, "@#&=*+-_.,:!?()/~'%")).openConnection();
            C3139f.b(httpURLConnection);
            httpURLConnection.setConnectTimeout(this.f23299b);
            httpURLConnection.setReadTimeout(this.f23300c);
            return httpURLConnection;
        }
    }

    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002002;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "ImageInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(@Nullable Throwable th) {
        StringBuilder sb2 = new StringBuilder("图片库初始化失败。t = ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    @Override // com.kwai.network.a.ys
    public void a(@NonNull Context context) {
        ka naVar;
        ya.a aVar = new ya.a(context.getApplicationContext());
        ExecutorService executorServiceC = w6.c();
        if (aVar.f23780l != 3 || aVar.f23781m != 3 || aVar.f23783o != ya.a.f23770A) {
            cc.c("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
        }
        aVar.f23777g = executorServiceC;
        ExecutorService executorServiceB = w6.b();
        if (aVar.f23780l != 3 || aVar.f23781m != 3 || aVar.f23783o != ya.a.f23770A) {
            cc.c("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
        }
        aVar.f23778h = executorServiceB;
        gc.a(w6.f23574c, "forKsImageLoaderTaskDistributor");
        aVar.f23779i = w6.a("imageLoaderDistributor", new w6.b());
        aVar.f23782n = true;
        qa qaVar = new qa();
        if (aVar.f23788t != null) {
            cc.c("diskCache() and diskCacheFileNameGenerator() calls overlap each other", new Object[0]);
        }
        aVar.f23789u = qaVar;
        if (aVar.f23788t != null) {
            cc.c("diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other", new Object[0]);
        }
        aVar.f23785q = 52428800;
        kb kbVar = kb.LIFO;
        if (aVar.f23777g != null || aVar.f23778h != null) {
            cc.c("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
        }
        aVar.f23783o = kbVar;
        Intrinsics.checkNotNullParameter(context, "context");
        File fileB = C3139f.b(context);
        Intrinsics.checkNotNullExpressionValue(fileB, "SDKStoryUtils.getBaseCacheDir(context)");
        String path = fileB.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "SDKStoryUtils.getBaseCacheDir(context).path");
        aVar.f23790v = path;
        aVar.f23791w = new a(this, context);
        xa xaVarA = xa.a();
        if (aVar.f23777g == null) {
            aVar.f23777g = u8.a(aVar.f23780l, aVar.f23781m, aVar.f23783o);
        } else {
            aVar.j = true;
        }
        if (aVar.f23778h == null) {
            aVar.f23778h = u8.a(aVar.f23780l, aVar.f23781m, aVar.f23783o);
        } else {
            aVar.k = true;
        }
        if (aVar.f23779i == null) {
            aVar.f23779i = Executors.newCachedThreadPool(new ua(5, "uil-pool-d-"));
        }
        if (aVar.f23788t == null) {
            if (aVar.f23789u == null) {
                aVar.f23789u = new pa();
            }
            if (aVar.f23790v == null) {
                aVar.f23790v = aVar.f23771a.getExternalCacheDir().getPath();
            }
            oa oaVar = aVar.f23789u;
            long j = aVar.f23785q;
            int i7 = aVar.f23786r;
            String str = aVar.f23790v;
            File file = new File(str);
            File file2 = new File(file, "ksad-images");
            File file3 = (file2.exists() || file2.mkdir()) ? file2 : file;
            if (j > 0 || i7 > 0) {
                File file4 = new File(str);
                File file5 = new File(str, "ksad-images");
                if (!file5.exists() && !file5.mkdir()) {
                    file5 = file4;
                }
                try {
                    naVar = new na(file5, file3, oaVar, j, i7);
                } catch (IOException e2) {
                    cc.a(e2);
                    naVar = new ma(new File(str), file3, oaVar);
                }
                aVar.f23788t = naVar;
            } else {
                naVar = new ma(new File(str), file3, oaVar);
                aVar.f23788t = naVar;
            }
        }
        if (aVar.f23787s == null) {
            Context context2 = aVar.f23771a;
            int i9 = aVar.f23784p;
            if (i9 == 0) {
                ActivityManager activityManager = (ActivityManager) context2.getSystemService("activity");
                int memoryClass = activityManager.getMemoryClass();
                if ((context2.getApplicationInfo().flags & 1048576) != 0) {
                    memoryClass = activityManager.getLargeMemoryClass();
                }
                i9 = (memoryClass * 1048576) / 8;
            }
            aVar.f23787s = new ta(i9);
        }
        if (aVar.f23782n) {
            aVar.f23787s = new sa(aVar.f23787s, new dc());
        }
        if (aVar.f23791w == null) {
            aVar.f23791w = new tb(aVar.f23771a, 5000, 20000);
        }
        if (aVar.f23792x == null) {
            aVar.f23792x = new pb(aVar.f23794z);
        }
        if (aVar.f23793y == null) {
            aVar.f23793y = new wa(new wa.a());
        }
        xaVarA.a(new ya(aVar));
        ServiceManager.register(z.class, new cs());
    }
}
