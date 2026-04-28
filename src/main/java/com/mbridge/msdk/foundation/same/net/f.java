package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile AtomicInteger f25572b = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThreadPoolExecutor f25573a;

    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("SocketThreadPool");
            return threadNewThread;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f25575a;

        public b(c cVar) {
            this.f25575a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25575a.a();
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static f f25586a = new f(null);
    }

    public /* synthetic */ f(a aVar) {
        this();
    }

    public static f b() {
        return d.f25586a;
    }

    private f() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
        this.f25573a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public byte[] a(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public String a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int i7 = gZIPInputStream.read(bArr2, 0, 1024);
            if (i7 > 0) {
                byteArrayOutputStream.write(bArr2, 0, i7);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }

    public void a(String str, int i7, String str2, boolean z3, com.mbridge.msdk.foundation.same.net.b bVar) {
        this.f25573a.execute(new b(new c(str, i7, str2, z3, bVar)));
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ByteBuffer f25577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f25579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.net.b f25580d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private OutputStream f25581e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f25582f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Socket f25583g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f25584h;

        public c(String str, int i7, String str2, boolean z3, com.mbridge.msdk.foundation.same.net.b bVar) {
            this.f25578b = str;
            this.f25582f = i7;
            this.f25584h = str2;
            this.f25579c = z3;
            this.f25580d = bVar;
        }

        /* JADX WARN: Finally extract failed */
        public void a() {
            int length;
            try {
                Socket socket = new Socket(this.f25578b, this.f25582f);
                this.f25583g = socket;
                socket.setSoTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                boolean z3 = this.f25578b.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().j) || this.f25578b.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().f25642l);
                p0.b("SocketManager", "Socket connect : " + this.f25578b + " : " + this.f25582f + " isAnalytics : " + z3);
                this.f25581e = this.f25583g.getOutputStream();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                this.f25577a = byteBufferWrap;
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                byteBufferWrap.order(byteOrder);
                this.f25577a.put((byte) 2);
                if (TextUtils.isEmpty(this.f25584h)) {
                    this.f25577a.put((byte) 1);
                } else {
                    this.f25577a.put(this.f25579c ? (byte) 3 : (byte) 2);
                }
                this.f25577a.putShort((short) f.f25572b.getAndIncrement());
                if (TextUtils.isEmpty(this.f25584h)) {
                    this.f25577a.putInt(0);
                    this.f25581e.write(this.f25577a.array());
                    length = 0;
                } else {
                    byte[] bArrA = this.f25579c ? f.this.a(this.f25584h) : this.f25584h.getBytes();
                    length = bArrA.length;
                    this.f25577a.putInt(length);
                    this.f25581e.write(this.f25577a.array());
                    this.f25581e.write(bArrA);
                }
                this.f25581e.flush();
                p0.a("SocketManager", "Socket Request : header : " + Arrays.toString(this.f25577a.array()) + " length : " + length);
                InputStream inputStream = this.f25583g.getInputStream();
                byte[] bArr = new byte[8];
                inputStream.read(bArr, 0, 8);
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                this.f25577a = byteBufferWrap2;
                byteBufferWrap2.order(byteOrder);
                int i7 = this.f25577a.getInt(4);
                byte b8 = bArr[1];
                boolean z7 = b8 == 3;
                boolean z10 = b8 == 2;
                p0.b("SocketManager", "Socket Response : header : " + Arrays.toString(bArr) + " length : " + i7 + " isGzip : " + z7);
                byte[] bArr2 = new byte[i7];
                new DataInputStream(this.f25583g.getInputStream()).readFully(bArr2);
                if (!z7 && i7 > 2 && ((bArr2[0] << 8) | (bArr2[1] & 255)) == 8075) {
                    z7 = true;
                }
                com.mbridge.msdk.foundation.same.net.b bVar = this.f25580d;
                if (bVar == null) {
                    Socket socket2 = this.f25583g;
                    if (socket2 != null) {
                        try {
                            socket2.close();
                            this.f25577a = null;
                            this.f25581e.close();
                            return;
                        } catch (IOException e2) {
                            p0.b("SocketManager", e2.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (z10 && i7 == 0) {
                    bVar.onSuccess(e.a(null, new com.mbridge.msdk.foundation.same.net.toolbox.a(204, null, null)));
                    Socket socket3 = this.f25583g;
                    if (socket3 != null) {
                        try {
                            socket3.close();
                            this.f25577a = null;
                            this.f25581e.close();
                            return;
                        } catch (IOException e10) {
                            p0.b("SocketManager", e10.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (i7 < 1) {
                    a("The response data less than 1");
                    Socket socket4 = this.f25583g;
                    if (socket4 != null) {
                        try {
                            socket4.close();
                            this.f25577a = null;
                            this.f25581e.close();
                            return;
                        } catch (IOException e11) {
                            p0.b("SocketManager", e11.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (z3) {
                    if (bArr2[0] == 1) {
                        bVar.onSuccess(e.a(null, new com.mbridge.msdk.foundation.same.net.toolbox.a(200, null, null)));
                    } else {
                        a("The server returns fail");
                    }
                    Socket socket5 = this.f25583g;
                    if (socket5 != null) {
                        try {
                            socket5.close();
                            this.f25577a = null;
                            this.f25581e.close();
                            return;
                        } catch (IOException e12) {
                            p0.b("SocketManager", e12.getMessage());
                            return;
                        }
                    }
                    return;
                }
                try {
                    String strA = z7 ? f.this.a(bArr2) : new String(bArr2);
                    JSONObject jSONObject = !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null;
                    p0.b("SocketManager", "Socket Response length : " + i7 + " " + strA.length());
                    this.f25580d.onSuccess(e.a(jSONObject, new com.mbridge.msdk.foundation.same.net.toolbox.a(200, null, null)));
                } catch (Throwable th) {
                    String message = th.getMessage();
                    p0.b("SocketManager", th.getMessage());
                    if (TextUtils.isEmpty(message)) {
                        message = "The JSON data is illegal";
                    }
                    a(message);
                }
                inputStream.close();
                Socket socket6 = this.f25583g;
                if (socket6 != null) {
                    try {
                        socket6.close();
                        this.f25577a = null;
                        this.f25581e.close();
                    } catch (IOException e13) {
                        p0.b("SocketManager", e13.getMessage());
                    }
                }
            } catch (Throwable th2) {
                try {
                    String message2 = th2.getMessage();
                    p0.a("SocketManager", "Socket exception: " + message2);
                    a(message2);
                    Socket socket7 = this.f25583g;
                    if (socket7 != null) {
                        try {
                            socket7.close();
                            this.f25577a = null;
                            this.f25581e.close();
                        } catch (IOException e14) {
                            p0.b("SocketManager", e14.getMessage());
                        }
                    }
                } catch (Throwable th3) {
                    Socket socket8 = this.f25583g;
                    if (socket8 == null) {
                        throw th3;
                    }
                    try {
                        socket8.close();
                        this.f25577a = null;
                        this.f25581e.close();
                        throw th3;
                    } catch (IOException e15) {
                        p0.b("SocketManager", e15.getMessage());
                        throw th3;
                    }
                }
            }
        }

        private void a(String str) {
            if (this.f25580d != null) {
                if (TextUtils.isEmpty(str)) {
                    str = "Unknown exception";
                }
                this.f25580d.onError(new com.mbridge.msdk.foundation.same.net.exception.a(13, new com.mbridge.msdk.foundation.same.net.toolbox.a(404, str.getBytes(), null)));
            }
        }
    }
}
