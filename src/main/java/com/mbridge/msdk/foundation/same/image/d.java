package com.mbridge.msdk.foundation.same.image;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.tools.n0;
import com.mbridge.msdk.foundation.tools.p0;
import java.io.File;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f25540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f25541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f25542c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.same.image.c f25544b;

        /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.image.d$a$a, reason: collision with other inner class name */
        public class RunnableC0216a implements Runnable {
            public RunnableC0216a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                aVar.f25544b.onFailedLoad("create download request error", aVar.f25543a);
            }
        }

        public a(String str, g gVar, com.mbridge.msdk.foundation.same.image.c cVar) {
            this.f25543a = str;
            this.f25544b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            DownloadRequest downloadRequestA = d.this.a(n0.d(this.f25543a), this.f25543a, null, this.f25544b);
            if (downloadRequestA != null) {
                downloadRequestA.start();
                return;
            }
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonImageLoaderRefactor", "createDownloadRequest error");
            }
            if (this.f25544b == null) {
                return;
            }
            d.this.f25541b.post(new RunnableC0216a());
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f25547a = new d(null);
    }

    public static final class c implements OnDownloadStateListener<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f25548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f25549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f25550c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f25551d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f25552e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.mbridge.msdk.foundation.same.image.c f25553f;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.a();
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f25555a;

            public b(String str) {
                this.f25555a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    c.this.f25553f.onFailedLoad(c.this.f25552e, this.f25555a);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("CommonImageLoaderRefactor", "callbackForFailed error", e2);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.image.d$c$c, reason: collision with other inner class name */
        public class RunnableC0217c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bitmap f25557a;

            public RunnableC0217c(Bitmap bitmap) {
                this.f25557a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    c.this.f25553f.onSuccessLoad(this.f25557a, c.this.f25552e);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("CommonImageLoaderRefactor", "callbackForSuccess error", e2);
                    }
                }
            }
        }

        public c(Handler handler, ThreadPoolExecutor threadPoolExecutor, String str, String str2, String str3, g gVar, com.mbridge.msdk.foundation.same.image.c cVar) {
            this.f25549b = handler;
            this.f25548a = threadPoolExecutor;
            this.f25552e = str;
            this.f25550c = str2;
            this.f25551d = str3;
            this.f25553f = cVar;
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public void onCancelDownload(DownloadMessage<Object> downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public void onDownloadComplete(DownloadMessage<Object> downloadMessage) {
            b();
            this.f25548a.execute(new a());
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public void onDownloadError(DownloadMessage<Object> downloadMessage, DownloadError downloadError) {
            if (MBridgeConstans.DEBUG) {
                p0.a("CommonImageLoaderRefactor", "onDownloadError imageUrl = " + downloadError.getException().getLocalizedMessage());
            }
            a(downloadError.getException().getLocalizedMessage());
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public void onDownloadStart(DownloadMessage<Object> downloadMessage) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (this.f25553f == null) {
                return;
            }
            try {
                Bitmap bitmapB = d.b(this.f25550c + this.f25551d);
                if (bitmapB == null) {
                    a("bitmap decode failed");
                    return;
                }
                Bitmap bitmapA = a(bitmapB, null);
                if (bitmapA == null) {
                    a("bitmap transformation failed");
                } else {
                    a(bitmapA);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.a("CommonImageLoaderRefactor", "onDownloadComplete decodeBitmap error = " + e2.getLocalizedMessage());
                }
                a("bitmap decode failed");
            }
        }

        private void b() {
            File file;
            if (MBridgeConstans.DEBUG) {
                p0.a("CommonImageLoaderRefactor", "onDownloadComplete imageUrl = " + this.f25552e + " imagePath = " + this.f25550c + this.f25551d);
                try {
                    file = new File(this.f25550c + this.f25551d);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("CommonImageLoaderRefactor", "onDownloadComplete error", e2);
                    }
                    file = null;
                }
                if (file == null || !file.isFile() || !file.exists()) {
                    p0.b("CommonImageLoaderRefactor", "onDownloadComplete file not exist");
                    return;
                }
                p0.a("CommonImageLoaderRefactor", "onDownloadComplete file size = " + file.length());
            }
        }

        private void a(String str) {
            if (this.f25553f == null) {
                return;
            }
            this.f25549b.post(new b(str));
        }

        private Bitmap a(Bitmap bitmap, g gVar) {
            if (gVar == null) {
                return bitmap;
            }
            try {
                return gVar.a(bitmap);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("CommonImageLoaderRefactor", "handlerImageTransformation error", e2);
                }
                return bitmap;
            }
        }

        private void a(Bitmap bitmap) {
            if (this.f25553f == null) {
                return;
            }
            this.f25549b.post(new RunnableC0217c(bitmap));
        }
    }

    public /* synthetic */ d(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap b(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inDither = true;
        return BitmapFactory.decodeFile(str, options);
    }

    public Bitmap c(String str) {
        if (MBridgeConstans.DEBUG) {
            N.C("getImageBitmapByUrl imageUrl = ", str, "CommonImageLoaderRefactor");
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strI = com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f25542c, n0.d(str));
        File file = new File(strI);
        if (file.isFile() && file.exists()) {
            try {
                return b(strI);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("CommonImageLoaderRefactor", "getImageBitmapByUrl error", e2);
                }
            }
        }
        return null;
    }

    public boolean d(String str) {
        File file;
        if (MBridgeConstans.DEBUG) {
            N.C("isImageFileExists imageUrl = ", str, "CommonImageLoaderRefactor");
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            try {
                file = new File(this.f25542c + n0.d(str));
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("CommonImageLoaderRefactor", "isImageFileExists error", e2);
                }
                file = null;
            }
            if (file == null || !file.isFile()) {
                return false;
            }
            return file.exists();
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonImageLoaderRefactor", "isImageFileExists error", e10);
            }
            return false;
        }
    }

    private d() {
        this.f25541b = new Handler(Looper.getMainLooper());
        this.f25542c = com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_IMG) + File.separator;
        this.f25540a = f.b();
    }

    public static d a() {
        return b.f25547a;
    }

    private Runnable a(String str, g gVar, com.mbridge.msdk.foundation.same.image.c cVar) {
        return new a(str, gVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DownloadRequest<?> a(String str, String str2, g gVar, com.mbridge.msdk.foundation.same.image.c cVar) {
        try {
            return MBDownloadManager.getInstance().download(new DownloadMessage<>(new Object(), str2, str, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_IMAGE)).withReadTimeout(com.mbridge.msdk.foundation.same.a.f25493u).withConnectTimeout(com.mbridge.msdk.foundation.same.a.f25492t).withWriteTimeout(com.mbridge.msdk.foundation.same.a.f25491s).withDownloadPriority(DownloadPriority.LOW).withHttpRetryCounter(1).withDirectoryPathInternal(this.f25542c).withDownloadStateListener(new c(this.f25541b, this.f25540a, str2, this.f25542c, str, gVar, cVar)).with("download_scene", "download_image").withProgressStateListener(null).withTimeout(60000L).with("do_us_fi_re", Boolean.FALSE.toString()).build();
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            p0.b("CommonImageLoaderRefactor", "createDownloadRequest error", e2);
            return null;
        }
    }

    public void b(String str, g gVar, com.mbridge.msdk.foundation.same.image.c cVar) {
        try {
            this.f25540a.execute(a(str, gVar, cVar));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonImageLoaderRefactor", "loadImage error", e2);
            }
        }
    }
}
