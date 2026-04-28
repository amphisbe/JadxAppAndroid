package com.pandora.ttlicense2.loader;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.mbridge.msdk.video.bt.component.e;
import com.pandora.ttlicense2.loader.DiskCache;
import com.pandora.ttlicense2.loader.Loader;
import com.pandora.ttlicense2.utils.Asserts;
import com.pandora.ttlicense2.utils.NetWorkUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public class LicenseLoader {
    private final Context context;
    private final DiskCache diskCache;
    private final Handler handler;
    private final Loader loader;
    private final Map<String, FileLoadTask> taskMap;

    public interface Callback {
        void onLoadCanceled(@NonNull Request request);

        void onLoadComplete(@NonNull Request request, @NonNull Result result);

        void onLoadError(@NonNull Request request, @NonNull IOException iOException);

        void onLoadProgressChanged(@NonNull Request request, float f5);

        void onLoadStart(@NonNull Request request);
    }

    public static class FileLoadTask implements Loader.Loadable {
        private volatile boolean canceled;
        private final Context context;
        private final DiskCache diskCache;
        private DiskCache.HttpWriter httpWriter;
        private final Request request;
        private Result result;

        public FileLoadTask(Request request, DiskCache diskCache, Context context) {
            this.request = request;
            this.diskCache = diskCache;
            this.context = context;
        }

        private void loadWithRetryPolicy(final Loader.ProgressNotifier progressNotifier) throws InterruptedException, IOException {
            String str;
            DiskCache.HttpWriter httpWriter;
            String str2 = this.request.uri;
            int i7 = 0;
            int i9 = 0;
            while (true) {
                try {
                    synchronized (this) {
                        httpWriter = new DiskCache.HttpWriter(str2, new DiskCache.Writer.ProgressListener() { // from class: com.pandora.ttlicense2.loader.LicenseLoader.FileLoadTask.1
                            @Override // com.pandora.ttlicense2.loader.DiskCache.Writer.ProgressListener
                            public void update(long j, long j9, boolean z3) {
                                Loader.ProgressNotifier progressNotifier2 = progressNotifier;
                                if (progressNotifier2 != null) {
                                    progressNotifier2.notifyProgressChanged(j / j9);
                                }
                            }
                        });
                        this.httpWriter = httpWriter;
                    }
                    this.diskCache.put(this.request.cacheKey, httpWriter);
                    return;
                } catch (IOException e2) {
                    if (isCanceled()) {
                        throw e2;
                    }
                    Request request = this.request;
                    RetryPolicy retryPolicy = request.retryPolicy;
                    if (retryPolicy == null) {
                        throw e2;
                    }
                    if (i7 < retryPolicy.mainRetryCount) {
                        str2 = request.uri;
                        i7++;
                        if (!NetWorkUtils.isNetAvailable(this.context)) {
                            Thread.sleep(retryPolicy.mainRetryWaitTime);
                        }
                    } else {
                        if (i9 >= retryPolicy.backupRetryCount || (str = request.backupUri) == null) {
                            throw e2;
                        }
                        i9++;
                        if (!NetWorkUtils.isNetAvailable(this.context)) {
                            Thread.sleep(retryPolicy.backupRetryWaitTime);
                        }
                        str2 = str;
                    }
                }
            }
            throw e2;
        }

        @Override // com.pandora.ttlicense2.loader.Cancelable
        public void cancel(boolean z3, boolean z7, String str) {
            DiskCache.HttpWriter httpWriter;
            this.canceled = true;
            synchronized (this) {
                httpWriter = this.httpWriter;
            }
            if (httpWriter != null) {
                httpWriter.cancel();
                synchronized (this) {
                    this.httpWriter = null;
                }
            }
        }

        @Override // com.pandora.ttlicense2.loader.Cancelable
        public boolean isCanceled() {
            return this.canceled;
        }

        @Override // com.pandora.ttlicense2.loader.Loader.Loadable
        public void load(Loader.ProgressNotifier progressNotifier) throws InterruptedException, IOException {
            Request request = this.request;
            File file = request.ignoreCache ? null : this.diskCache.get(request.cacheKey);
            if (file != null && file.exists()) {
                progressNotifier.notifyProgressChanged(1.0f);
                this.result = new Result(file.getAbsolutePath(), this.request, true);
                return;
            }
            loadWithRetryPolicy(progressNotifier);
            File file2 = this.diskCache.get(this.request.cacheKey);
            if (file2 != null && file2.exists()) {
                this.result = new Result(file2.getAbsolutePath(), this.request, false);
            } else {
                throw new FileNotFoundException("cacheKey = " + this.request.cacheKey);
            }
        }
    }

    public static class Request {
        public final String backupUri;
        public final String cacheKey;
        public final boolean ignoreCache;
        public final RetryPolicy retryPolicy;
        public final Object tag;
        public final String uri;

        public Request(String str, boolean z3, String str2, String str3, RetryPolicy retryPolicy, Object obj) {
            this.cacheKey = str;
            this.ignoreCache = z3;
            this.uri = str2;
            this.backupUri = str3;
            this.retryPolicy = retryPolicy;
            this.tag = obj;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Request{cacheKey='");
            sb2.append(this.cacheKey);
            sb2.append("', url='");
            sb2.append(this.uri);
            sb2.append("', backupUri='");
            return e.i(sb2, this.backupUri, "'}");
        }
    }

    public static class Result {
        public final boolean hintCache;
        public final String path;
        public final Request request;

        public Result(String str, Request request, boolean z3) {
            this.path = str;
            this.request = request;
            this.hintCache = z3;
        }

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Result{path='");
            sb2.append(this.path);
            sb2.append("', request=");
            sb2.append(this.request);
            sb2.append(", hintCache=");
            return Z1.a.o(sb2, this.hintCache, '}');
        }
    }

    public static class RetryPolicy {
        public final int backupRetryCount;
        public final long backupRetryWaitTime;
        public final int mainRetryCount;
        public final long mainRetryWaitTime;

        public RetryPolicy(int i7, long j, int i9, long j9) {
            this.mainRetryCount = i7;
            this.mainRetryWaitTime = j;
            this.backupRetryCount = i9;
            this.backupRetryWaitTime = j9;
        }
    }

    public LicenseLoader(ThreadPoolExecutor threadPoolExecutor, DiskCache diskCache, Context context) {
        Looper mainLooper = Looper.getMainLooper();
        this.diskCache = diskCache;
        this.loader = new Loader(mainLooper, threadPoolExecutor);
        this.handler = new Handler(mainLooper);
        this.taskMap = new LinkedHashMap();
        this.context = context;
    }

    public void cancel(Request request) {
        Asserts.checkThread(this.handler.getLooper());
        cancel(request.cacheKey);
    }

    public void cancelAll() {
        Asserts.checkThread(this.handler.getLooper());
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, FileLoadTask>> it = this.taskMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        this.taskMap.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((FileLoadTask) it2.next()).cancel(true, true, null);
        }
    }

    public boolean isFree() {
        Asserts.checkThread(this.handler.getLooper());
        return this.loader.isFree();
    }

    public void release() {
        Asserts.checkThread(this.handler.getLooper());
        this.loader.cancel(true, true, null);
    }

    public void startLoad(Request request, final Callback callback) {
        File file;
        Asserts.checkThread(this.handler.getLooper());
        if (!request.ignoreCache && (file = this.diskCache.get(request.cacheKey)) != null && file.exists()) {
            callback.onLoadStart(request);
            callback.onLoadComplete(request, new Result(file.getAbsolutePath(), request, true));
        } else {
            FileLoadTask fileLoadTask = new FileLoadTask(request, this.diskCache, this.context);
            this.taskMap.put(request.cacheKey, fileLoadTask);
            this.loader.startLoad(fileLoadTask, new Loader.Callback<FileLoadTask>() { // from class: com.pandora.ttlicense2.loader.LicenseLoader.1
                @Override // com.pandora.ttlicense2.loader.Loader.Callback
                public void onLoadCanceled(FileLoadTask fileLoadTask2, String str) {
                    LicenseLoader.this.taskMap.remove(fileLoadTask2.request.cacheKey);
                    Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onLoadCanceled(fileLoadTask2.request);
                    }
                }

                @Override // com.pandora.ttlicense2.loader.Loader.Callback
                public void onLoadComplete(FileLoadTask fileLoadTask2) {
                    LicenseLoader.this.taskMap.remove(fileLoadTask2.request.cacheKey);
                    Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onLoadComplete(fileLoadTask2.request, fileLoadTask2.result);
                    }
                }

                @Override // com.pandora.ttlicense2.loader.Loader.Callback
                public void onLoadError(FileLoadTask fileLoadTask2, IOException iOException) {
                    LicenseLoader.this.taskMap.remove(fileLoadTask2.request.cacheKey);
                    Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onLoadError(fileLoadTask2.request, iOException);
                    }
                }

                @Override // com.pandora.ttlicense2.loader.Loader.Callback
                public void onLoadProgressChanged(FileLoadTask fileLoadTask2, float f5) {
                    Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onLoadProgressChanged(fileLoadTask2.request, f5);
                    }
                }

                @Override // com.pandora.ttlicense2.loader.Loader.Callback
                public void onLoadStart(FileLoadTask fileLoadTask2) {
                    Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onLoadStart(fileLoadTask2.request);
                    }
                }
            });
        }
    }

    public void cancel(String str) {
        Asserts.checkThread(this.handler.getLooper());
        FileLoadTask fileLoadTaskRemove = this.taskMap.remove(str);
        if (fileLoadTaskRemove != null) {
            fileLoadTaskRemove.cancel(true, true, null);
        }
    }
}
