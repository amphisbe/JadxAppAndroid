package com.pandora.ttlicense2.loader;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c0.RunnableC1022d;
import com.pandora.ttlicense2.License;
import com.pandora.ttlicense2.LicenseFile;
import com.pandora.ttlicense2.LicenseLogger;
import com.pandora.ttlicense2.loader.LicenseReader;
import com.pandora.ttlicense2.loader.Loader;
import com.pandora.ttlicense2.utils.Asserts;
import com.pandora.ttlicense2.utils.L;
import com.pandora.ttlicense2.utils.Scheme;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public class LicenseReader {
    private final AssetManager assetManager;
    private final DiskCache diskCache;
    private final Handler handler;
    private final Loader loader;
    private final Map<String, FileReadTask> taskMap;

    /* JADX INFO: renamed from: com.pandora.ttlicense2.loader.LicenseReader$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$pandora$ttlicense2$utils$Scheme;

        static {
            int[] iArr = new int[Scheme.values().length];
            $SwitchMap$com$pandora$ttlicense2$utils$Scheme = iArr;
            try {
                iArr[Scheme.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$pandora$ttlicense2$utils$Scheme[Scheme.ASSETS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface Callback {
        void onReadCanceled(@NonNull Request request);

        void onReadComplete(@NonNull Request request, @NonNull Result result);

        void onReadCompleteSync(@NonNull Request request, @NonNull Result result);

        void onReadError(@NonNull Request request, @NonNull IOException iOException);

        void onReadProgressChanged(@NonNull Request request, float f5);

        void onReadStart(@NonNull Request request);
    }

    public static class FileReadTask implements Loader.Loadable {
        private final AssetManager assetManager;
        private final Callback callback;
        private volatile boolean canceled;
        private final DiskCache diskCache;
        private final Request request;
        private Result result;

        public FileReadTask(Request request, DiskCache diskCache, AssetManager assetManager, Callback callback) {
            this.request = request;
            this.diskCache = diskCache;
            this.assetManager = assetManager;
            this.callback = callback;
        }

        private InputStream inputStream(String str) throws IOException {
            int i7 = AnonymousClass2.$SwitchMap$com$pandora$ttlicense2$utils$Scheme[Scheme.ofUri(str).ordinal()];
            if (i7 == 1) {
                return new FileInputStream(Uri.parse(str).getPath());
            }
            if (i7 != 2) {
                throw new IllegalArgumentException(Z1.a.l("Unexpected scheme! ", str));
            }
            String path = Uri.parse(str).getPath();
            if (TextUtils.isEmpty(path)) {
                throw new IOException(Z1.a.l("Can't parse license real assets path! ", str));
            }
            if (path.indexOf("/") == 0) {
                path = path.substring(1);
            }
            return this.assetManager.open(path);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v5, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8 */
        private String read(String str) throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            Throwable th;
            ?? r62;
            try {
                try {
                    InputStream inputStream = inputStream(str);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i7 = inputStream.read(bArr);
                                if (i7 == -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr, 0, i7);
                            }
                            String string = byteArrayOutputStream2.toString("utf-8");
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException unused2) {
                            }
                            return string;
                        } catch (IOException e2) {
                            throw e2;
                        }
                    } catch (IOException e10) {
                        throw e10;
                    } catch (Throwable th2) {
                        byteArrayOutputStream = null;
                        th = th2;
                        r62 = inputStream;
                        if (r62 != 0) {
                            try {
                                r62.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (byteArrayOutputStream == null) {
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (IOException unused4) {
                            throw th;
                        }
                    }
                } catch (IOException e11) {
                    throw e11;
                } catch (Throwable th3) {
                    byteArrayOutputStream = null;
                    th = th3;
                    r62 = 0;
                }
            } catch (Throwable th4) {
                th = th4;
                r62 = str;
            }
        }

        @Nullable
        private LicenseFile readCachedLicenseFile(String str) {
            LicenseFile licenseFile = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            File file = this.diskCache.get(str);
            if (file != null && file.exists() && file.length() > 0) {
                String strValueOf = String.valueOf(Uri.fromFile(file));
                if (!TextUtils.isEmpty(strValueOf)) {
                    try {
                        licenseFile = readLicenseFile(strValueOf);
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    L.v(this, "loadCache", Long.valueOf(System.nanoTime() - jNanoTime));
                }
            }
            return licenseFile;
        }

        @NonNull
        private LicenseFile readLicenseFile(String str) throws IOException {
            try {
                return LicenseFile.parse(read(str));
            } catch (Exception e2) {
                throw new IOException(e2);
            }
        }

        @Override // com.pandora.ttlicense2.loader.Cancelable
        public void cancel(boolean z3, boolean z7, String str) {
            this.canceled = true;
        }

        @Override // com.pandora.ttlicense2.loader.Cancelable
        public boolean isCanceled() {
            return this.canceled;
        }

        @Override // com.pandora.ttlicense2.loader.Loader.Loadable
        public void load(Loader.ProgressNotifier progressNotifier) throws IOException {
            long jNanoTime = System.nanoTime();
            LicenseFile licenseFile = readLicenseFile(this.request.uri);
            L.v(this, "load", Long.valueOf(System.nanoTime() - jNanoTime));
            if (this.request.uploadLog) {
                LicenseLogger.getInstance().upLoadLicenseLog(new License(licenseFile.getContent()));
            }
            LicenseFile cachedLicenseFile = (this.request.ignoreCache || !licenseFile.isUpdateAble()) ? null : readCachedLicenseFile(licenseFile.cacheKey());
            if (cachedLicenseFile == null || cachedLicenseFile.getFileVersion() <= licenseFile.getFileVersion()) {
                this.result = new Result(this.request, licenseFile, false);
            } else {
                this.result = new Result(this.request, cachedLicenseFile, true);
            }
            Callback callback = this.callback;
            if (callback != null) {
                callback.onReadCompleteSync(this.request, this.result);
            }
        }
    }

    public static class Request {
        public final boolean ignoreCache;
        public final Object tag;
        public final boolean uploadLog;
        public final String uri;

        public Request(@NonNull String str, boolean z3, @Nullable Object obj, boolean z7) {
            this.uri = str;
            this.ignoreCache = z3;
            this.tag = obj;
            this.uploadLog = z7;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Request{uri='");
            sb2.append(this.uri);
            sb2.append("', ignoreCache=");
            sb2.append(this.ignoreCache);
            sb2.append(", uploadLog=");
            return Z1.a.o(sb2, this.uploadLog, '}');
        }
    }

    public static class Result {
        public final boolean hintCache;
        public final LicenseFile licenseFile;
        public final Request request;

        public Result(@NonNull Request request, @NonNull LicenseFile licenseFile, boolean z3) {
            this.request = request;
            this.licenseFile = licenseFile;
            this.hintCache = z3;
        }

        public String toString() {
            return "Result{hintCache=" + this.hintCache + ", request=" + this.request + ", licenseFile=" + this.licenseFile + '}';
        }
    }

    public LicenseReader(@NonNull ThreadPoolExecutor threadPoolExecutor, DiskCache diskCache, AssetManager assetManager) {
        Looper mainLooper = Looper.getMainLooper();
        this.loader = new Loader(mainLooper, threadPoolExecutor);
        this.handler = new Handler(mainLooper);
        this.diskCache = diskCache;
        this.assetManager = assetManager;
        this.taskMap = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startReadSync$1(@Nullable Callback callback, @NonNull Request request, FileReadTask fileReadTask) {
        callback.onReadComplete(request, fileReadTask.result);
    }

    private void run(Runnable runnable) {
        if (this.handler.getLooper() != Looper.myLooper()) {
            this.handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    public void cancel(Request request) {
        Asserts.checkThread(this.handler.getLooper());
        cancel(request.uri);
    }

    public void cancelAll() {
        Asserts.checkThread(this.handler.getLooper());
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, FileReadTask>> it = this.taskMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        this.taskMap.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((FileReadTask) it2.next()).cancel(true, true, null);
        }
    }

    public void release() {
        Asserts.checkThread(this.handler.getLooper());
        this.loader.cancel(true, true, null);
    }

    public void startReadAsync(@NonNull Request request, @Nullable final Callback callback) {
        Asserts.checkThread(this.handler.getLooper());
        FileReadTask fileReadTask = new FileReadTask(request, this.diskCache, this.assetManager, callback);
        this.taskMap.put(request.uri, fileReadTask);
        this.loader.startLoad(fileReadTask, new Loader.Callback<FileReadTask>() { // from class: com.pandora.ttlicense2.loader.LicenseReader.1
            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadCanceled(FileReadTask fileReadTask2, String str) {
                LicenseReader.this.taskMap.remove(fileReadTask2.request.uri);
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadCanceled(fileReadTask2.request);
                }
            }

            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadComplete(FileReadTask fileReadTask2) {
                LicenseReader.this.taskMap.remove(fileReadTask2.request.uri);
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadComplete(fileReadTask2.request, fileReadTask2.result);
                }
            }

            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadError(FileReadTask fileReadTask2, IOException iOException) {
                LicenseReader.this.taskMap.remove(fileReadTask2.request.uri);
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadError(fileReadTask2.request, iOException);
                }
            }

            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadProgressChanged(FileReadTask fileReadTask2, float f5) {
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadProgressChanged(fileReadTask2.request, f5);
                }
            }

            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadStart(FileReadTask fileReadTask2) {
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadStart(fileReadTask2.request);
                }
            }
        });
    }

    public void startReadSync(@NonNull final Request request, @Nullable final Callback callback) {
        final FileReadTask fileReadTask = new FileReadTask(request, this.diskCache, this.assetManager, callback);
        if (callback != null) {
            try {
                run(new RunnableC1022d(20, callback, request));
            } catch (IOException e2) {
                if (callback != null) {
                    final int i7 = 1;
                    run(new Runnable() { // from class: com.pandora.ttlicense2.loader.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i7) {
                                case 0:
                                    LicenseReader.lambda$startReadSync$1(callback, request, (LicenseReader.FileReadTask) e2);
                                    break;
                                default:
                                    callback.onReadError(request, (IOException) e2);
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            }
        }
        fileReadTask.load(null);
        if (callback != null) {
            Asserts.checkNotNull(fileReadTask.result);
            final int i9 = 0;
            run(new Runnable() { // from class: com.pandora.ttlicense2.loader.a
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i9) {
                        case 0:
                            LicenseReader.lambda$startReadSync$1(callback, request, (LicenseReader.FileReadTask) fileReadTask);
                            break;
                        default:
                            callback.onReadError(request, (IOException) fileReadTask);
                            break;
                    }
                }
            });
        }
    }

    public void cancel(String str) {
        Asserts.checkThread(this.handler.getLooper());
        FileReadTask fileReadTaskRemove = this.taskMap.remove(str);
        if (fileReadTaskRemove != null) {
            fileReadTaskRemove.cancel(true, true, null);
        }
    }
}
