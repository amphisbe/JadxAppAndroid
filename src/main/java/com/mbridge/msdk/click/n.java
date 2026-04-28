package com.mbridge.msdk.click;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.just.agentweb.DefaultWebClient;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.ss.ttvideoengine.model.VideoThumbInfo;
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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f24504d = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.setting.g f24505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24507c = 9377;

    public n() {
        com.mbridge.msdk.setting.g gVarH = N.h(com.mbridge.msdk.setting.h.b());
        this.f24505a = gVarH;
        if (gVarH == null) {
            this.f24505a = com.mbridge.msdk.setting.h.b().a();
        }
    }

    private JSONObject b(String str, CampaignEx campaignEx, boolean z3, boolean z7) {
        JSONObject jSONObject = new JSONObject();
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String host = uri.getHost();
                String path = uri.getPath();
                String encodedQuery = uri.getEncodedQuery();
                this.f24506b = host;
                jSONObject.put(VideoThumbInfo.KEY_URI, DefaultWebClient.HTTPS_SCHEME + host + path);
                jSONObject.put("data", encodedQuery);
            }
        } catch (Throwable th) {
            p0.b("SocketSpider", th.getMessage());
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!z3 && !z7) {
                jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, l0.i());
            }
            if (campaignEx != null) {
                if (z3 && campaignEx.getcUA() == 1) {
                    jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, l0.i());
                }
                if (z7 && campaignEx.getImpUA() == 1) {
                    jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, l0.i());
                }
            } else {
                jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, l0.i());
            }
            jSONObject2.put("Accept-Encoding", com.kuaishou.weapon.p0.l.f21411a);
            if (this.f24505a.I0() && !TextUtils.isEmpty(str)) {
                jSONObject2.put("referer", str);
            }
            jSONObject.put("header", jSONObject2);
        } catch (Throwable th2) {
            p0.b("SocketSpider", th2.getMessage());
        }
        return jSONObject;
    }

    public com.mbridge.msdk.click.entity.a a(String str, CampaignEx campaignEx, boolean z3, boolean z7) {
        com.mbridge.msdk.click.entity.a aVar = new com.mbridge.msdk.click.entity.a();
        aVar.f24468g = str;
        if (TextUtils.isEmpty(str)) {
            aVar.f24469h = "request url can not null.";
            return aVar;
        }
        String strReplace = str.replace(" ", "%20");
        JSONObject jSONObjectB = b(strReplace, campaignEx, z3, z7);
        if (jSONObjectB.length() == 0) {
            aVar.f24469h = "request content generation failed.";
            return aVar;
        }
        if (TextUtils.isEmpty(jSONObjectB.optString(VideoThumbInfo.KEY_URI))) {
            aVar.f24469h = "request url parse error.";
            return aVar;
        }
        if (campaignEx != null) {
            int trackingTcpPort = campaignEx.getTrackingTcpPort();
            if (trackingTcpPort == 0) {
                trackingTcpPort = 9377;
            }
            this.f24507c = trackingTcpPort;
        }
        if (!TextUtils.isEmpty(this.f24506b)) {
            return a(strReplace, jSONObjectB.toString());
        }
        aVar.f24469h = "request url parse error.";
        return aVar;
    }

    private com.mbridge.msdk.click.entity.a a(String str, String str2) {
        OutputStream outputStream;
        int length;
        byte b8;
        boolean z3;
        String str3;
        com.mbridge.msdk.click.entity.a aVar = new com.mbridge.msdk.click.entity.a();
        Socket socket = null;
        OutputStream outputStream2 = null;
        try {
            Socket socket2 = new Socket(this.f24506b, this.f24507c);
            try {
                socket2.setSoTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                outputStream2 = socket2.getOutputStream();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                byteBufferWrap.order(byteOrder);
                byteBufferWrap.put((byte) 2);
                byteBufferWrap.put((byte) 3);
                byteBufferWrap.putShort((short) f24504d.getAndIncrement());
                if (TextUtils.isEmpty(str2)) {
                    byteBufferWrap.putInt(0);
                    outputStream2.write(byteBufferWrap.array());
                    length = 0;
                } else {
                    byte[] bArrA = a(str2);
                    length = bArrA.length;
                    byteBufferWrap.putInt(length);
                    outputStream2.write(byteBufferWrap.array());
                    outputStream2.write(bArrA);
                }
                outputStream2.flush();
                p0.a("SocketSpider", "Socket Request : header : " + Arrays.toString(byteBufferWrap.array()) + " length : " + length);
                InputStream inputStream = socket2.getInputStream();
                byte[] bArr = new byte[8];
                inputStream.read(bArr, 0, 8);
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                byteBufferWrap2.order(byteOrder);
                int i7 = byteBufferWrap2.getInt(4);
                byte b10 = bArr[1];
                if (b10 == 3) {
                    z3 = true;
                    b8 = 2;
                } else {
                    b8 = 2;
                    z3 = false;
                }
                boolean z7 = b10 == b8;
                p0.b("SocketSpider", "Socket Response : header : " + Arrays.toString(bArr) + " length : " + i7 + " isGzip : " + z3);
                byte[] bArr2 = new byte[i7];
                new DataInputStream(socket2.getInputStream()).readFully(bArr2);
                if (!z3 && i7 > 2 && ((bArr2[0] << 8) | (bArr2[1] & 255)) == 8075) {
                    z3 = true;
                }
                if (z7 && i7 == 0) {
                    aVar.f24467f = 200;
                    aVar.f24468g = str;
                    aVar.f24466e = 0;
                    try {
                        socket2.close();
                        outputStream2.close();
                    } catch (Exception e2) {
                        p0.b("SocketSpider", e2.getMessage());
                    }
                    return aVar;
                }
                if (i7 < 1) {
                    aVar.f24467f = 200;
                    aVar.f24468g = str;
                    aVar.f24466e = 0;
                    try {
                        socket2.close();
                        outputStream2.close();
                    } catch (Exception e10) {
                        p0.b("SocketSpider", e10.getMessage());
                    }
                    return aVar;
                }
                try {
                    if (z3) {
                        str3 = a(bArr2);
                    } else {
                        str3 = new String(bArr2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        aVar.f24467f = 200;
                        aVar.f24468g = str;
                        aVar.f24466e = 0;
                        try {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(str3).optJSONObject("data");
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("location");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    aVar.f24467f = 302;
                                    aVar.f24462a = strOptString;
                                }
                            }
                        } catch (Throwable th) {
                            p0.b("SocketSpider", th.getMessage());
                        }
                        try {
                            socket2.close();
                            outputStream2.close();
                        } catch (Exception e11) {
                            p0.b("SocketSpider", e11.getMessage());
                        }
                        return aVar;
                    }
                } catch (Throwable th2) {
                    p0.b("SocketSpider", th2.getMessage());
                    aVar.f24469h = th2.getMessage();
                }
                inputStream.close();
                try {
                    socket2.close();
                    outputStream2.close();
                } catch (Exception e12) {
                    p0.b("SocketSpider", e12.getMessage());
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream = outputStream2;
                socket = socket2;
                try {
                    p0.a("SocketSpider", "Socket exception: " + th.getMessage());
                    aVar.f24469h = th.getMessage();
                    if (socket != null) {
                        try {
                            socket.close();
                            if (outputStream != null) {
                                outputStream.close();
                            }
                        } catch (Exception e13) {
                            p0.b("SocketSpider", e13.getMessage());
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            outputStream = null;
        }
        return aVar;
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
}
