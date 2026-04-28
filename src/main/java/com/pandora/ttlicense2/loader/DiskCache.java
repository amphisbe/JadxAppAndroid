package com.pandora.ttlicense2.loader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.weapon.p0.bg;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.pandora.ttlicense2.utils.IOUtils;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class DiskCache {
    private static final Map<String, String> keyMap = new HashMap();
    private final File directory;

    public static class HttpWriter implements Writer {
        volatile boolean canceled;
        private final String httpUrl;
        private final Writer.ProgressListener listener;

        public HttpWriter(String str, Writer.ProgressListener progressListener) {
            this.httpUrl = str;
            this.listener = progressListener;
        }

        public void cancel() {
            this.canceled = true;
        }

        @Override // com.pandora.ttlicense2.loader.DiskCache.Writer
        public void write(@NonNull File file) throws Throwable {
            InputStream inputStream;
            HttpURLConnection httpURLConnection;
            InputStream inputStream2 = null;
            try {
                httpURLConnection = (HttpURLConnection) new URL(this.httpUrl).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    int responseCode = httpURLConnection.getResponseCode();
                    String responseMessage = httpURLConnection.getResponseMessage();
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    String strHeaderValue = IOUtils.headerValue(headerFields, CommonGatewayClient.HEADER_CONTENT_TYPE);
                    long j = IOUtils.parseLong(IOUtils.headerValue(headerFields, "Content-Length"));
                    if (responseCode == 200) {
                        InputStream inputStream3 = httpURLConnection.getInputStream();
                        try {
                            new InputStreamWriter(new BufferedInputStream(inputStream3) { // from class: com.pandora.ttlicense2.loader.DiskCache.HttpWriter.1
                                @Override // java.io.FilterInputStream, java.io.InputStream
                                public int read(byte[] bArr) throws IOException {
                                    if (HttpWriter.this.canceled) {
                                        throw new IOException("canceled when read.");
                                    }
                                    return super.read(bArr);
                                }
                            }, j, this.listener).write(file);
                            IOUtils.closeQuietly(inputStream3);
                            IOUtils.closeQuietly(null);
                            try {
                                httpURLConnection.disconnect();
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStream2 = inputStream3;
                            inputStream = null;
                        }
                    } else {
                        InputStream errorStream = httpURLConnection.getErrorStream();
                        try {
                            throw new IOException("url = " + this.httpUrl + " code = " + responseCode + " msg = " + responseMessage + " contentType = " + strHeaderValue + " errorContent = " + IOUtils.inputStream2String(errorStream));
                        } catch (Throwable th2) {
                            inputStream = errorStream;
                            th = th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = inputStream2;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                httpURLConnection = null;
            }
            IOUtils.closeQuietly(inputStream2);
            IOUtils.closeQuietly(inputStream);
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public static class InputStreamWriter implements Writer {
        private final long contentLength;
        private final InputStream data;
        private final Writer.ProgressListener listener;

        public InputStreamWriter(InputStream inputStream, long j, Writer.ProgressListener progressListener) {
            this.data = inputStream;
            this.contentLength = j;
            this.listener = progressListener;
        }

        @Override // com.pandora.ttlicense2.loader.DiskCache.Writer
        public void write(@NonNull File file) throws Throwable {
            byte[] bArr = new byte[4096];
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                long j = 0;
                while (true) {
                    try {
                        int i7 = this.data.read(bArr);
                        if (i7 == -1) {
                            break;
                        }
                        j += (long) i7;
                        Writer.ProgressListener progressListener = this.listener;
                        if (progressListener != null) {
                            progressListener.update(j, this.contentLength, false);
                        }
                        fileOutputStream2.write(bArr, 0, i7);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                }
                Writer.ProgressListener progressListener2 = this.listener;
                if (progressListener2 != null) {
                    progressListener2.update(j, this.contentLength, true);
                }
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public interface Writer {

        public interface ProgressListener {
            void update(long j, long j9, boolean z3);
        }

        void write(@NonNull File file) throws IOException;
    }

    public DiskCache(@NonNull File file) {
        this.directory = file;
    }

    public static long calLength(File file) {
        if (file == null) {
            return -1L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jCalLength = 0;
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            jCalLength += calLength(file2);
        }
        return jCalLength;
    }

    public static void delete(File file) {
        File[] fileArrListFiles;
        if (file == null) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                delete(file2);
            }
        }
        file.delete();
    }

    public static String fileName(String str) {
        Map<String, String> map = keyMap;
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String str3 = md5(str) + ".lic";
        map.put(str, str3);
        return str3;
    }

    public static String md5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(str.getBytes());
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception unused) {
            return str;
        }
    }

    public void clear() {
        delete(this.directory);
    }

    @Nullable
    public File get(@NonNull String str) {
        File file = new File(this.directory, fileName(str));
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        return file;
    }

    public void put(@NonNull String str, @NonNull Writer writer) throws IOException {
        String strFileName = fileName(str);
        File file = new File(this.directory, AbstractC3879d.m(strFileName, bg.k));
        if (file.exists()) {
            delete(file);
        }
        this.directory.mkdirs();
        file.createNewFile();
        writer.write(file);
        if (!file.exists() || file.length() <= 0) {
            file.delete();
            return;
        }
        File file2 = new File(this.directory, strFileName);
        if (file2.exists()) {
            delete(file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException(file + " -> " + file2 + " error!");
    }

    public void remove(@NonNull String str) {
        delete(new File(this.directory, fileName(str)));
    }
}
