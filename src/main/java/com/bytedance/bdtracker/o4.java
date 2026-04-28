package com.bytedance.bdtracker;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.applog.encryptor.EncryptorUtil;
import com.bytedance.bdtracker.l0;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class o4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f17859b = {"tt_data", TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f17860c = {TTVideoEngineInterface.PLAY_API_KEY_APPID, TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, TTVideoEngineInterface.PLAY_API_KEY_ABVERSION, "iid", TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f17861d = {TTVideoEngineInterface.PLAY_API_KEY_APPID, "app_version", "tt_data", "device_id"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f17862a;

    public o4(d dVar) {
        this.f17862a = dVar;
    }

    public static String a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; bArr != null && i7 < bArr.length; i7++) {
            String hexString = Integer.toHexString(bArr[i7] & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public byte[] b(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = null;
        try {
            if (this.f17862a.f17456E) {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(str.getBytes("UTF-8"));
                    gZIPOutputStream = gZIPOutputStream2;
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    try {
                        this.f17862a.f17455D.error(Collections.singletonList("EncryptUtils"), "Convert string to bytes failed", th, new Object[0]);
                    } finally {
                        l0.b.a((Closeable) gZIPOutputStream);
                    }
                }
            } else {
                byteArrayOutputStream.write(str.getBytes("UTF-8"));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return this.f17862a.f17456E ? (this.f17862a.getInitConfig() == null || this.f17862a.getInitConfig().getEncryptor() == null) ? EncryptorUtil.encrypt(byteArray, byteArray.length) : this.f17862a.getInitConfig().getEncryptor().encrypt(byteArray, byteArray.length) : byteArray;
    }

    public static byte[] a(byte[] bArr, String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            int length = str.length();
            byte[] bArr2 = new byte[length];
            for (int i7 = 0; i7 < length; i7++) {
                bArr2[i7] = (byte) str.charAt(i7);
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, com.kuaishou.weapon.p0.b.f21076e);
            int length2 = str2.length();
            byte[] bArr3 = new byte[length2];
            for (int i9 = 0; i9 < length2; i9++) {
                bArr3[i9] = (byte) str2.charAt(i9);
            }
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str) || !this.f17862a.f17456E) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String encodedQuery = uri.getEncodedQuery();
        ArrayList<Pair> arrayList = new ArrayList();
        for (String str2 : f17861d) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (Pair pair : arrayList) {
            builderBuildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
        }
        builderBuildUpon.appendQueryParameter("tt_info", new String(Base64.encode(b(encodedQuery), 8)));
        return builderBuildUpon.build().toString();
    }

    public static HashMap<String, String> a(HashMap<String, String> map, d dVar) {
        String str;
        String strEncryptorType = (dVar.getInitConfig() == null || dVar.getInitConfig().getEncryptor() == null || !(dVar.getInitConfig().getEncryptor() instanceof z)) ? "a" : ((z) dVar.getInitConfig().getEncryptor()).encryptorType();
        if (dVar.f17456E) {
            str = "application/octet-stream;tt-data=" + strEncryptorType;
        } else {
            str = "application/json; charset=utf-8";
        }
        map.put(CommonGatewayClient.HEADER_CONTENT_TYPE, str);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.bytedance.applog.IAppLogInstance r5, org.json.JSONObject r6) {
        /*
            boolean r5 = r5.getEncryptAndCompress()
            if (r5 == 0) goto L6c
            r5 = 2
            java.lang.String[] r5 = new java.lang.String[r5]
            r0 = 1
            r1 = 0
            java.lang.String r2 = "AES"
            javax.crypto.KeyGenerator r2 = javax.crypto.KeyGenerator.getInstance(r2)     // Catch: java.lang.Throwable -> L5b
            java.security.SecureRandom r3 = new java.security.SecureRandom     // Catch: java.lang.Throwable -> L5b
            r3.<init>()     // Catch: java.lang.Throwable -> L5b
            r4 = 128(0x80, float:1.794E-43)
            r2.init(r4, r3)     // Catch: java.lang.Throwable -> L5b
            javax.crypto.SecretKey r2 = r2.generateKey()     // Catch: java.lang.Throwable -> L5b
            byte[] r2 = r2.getEncoded()     // Catch: java.lang.Throwable -> L5b
            java.lang.String r2 = a(r2)     // Catch: java.lang.Throwable -> L5b
            r5[r1] = r2     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L5b
            r3.nextBytes(r2)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r2 = a(r2)     // Catch: java.lang.Throwable -> L5b
            r5[r0] = r2     // Catch: java.lang.Throwable -> L5b
            r2 = r5[r1]     // Catch: java.lang.Throwable -> L5b
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L5b
            if (r2 != 0) goto L5b
            r2 = r5[r1]     // Catch: java.lang.Throwable -> L5b
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L5b
            r3 = 32
            if (r2 != r3) goto L5b
            r2 = r5[r0]     // Catch: java.lang.Throwable -> L5b
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L5b
            if (r2 != 0) goto L5b
            r2 = r5[r0]     // Catch: java.lang.Throwable -> L5b
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L5b
            r3 = 16
            if (r2 != r3) goto L5b
            goto L5c
        L5b:
            r5 = 0
        L5c:
            if (r5 == 0) goto L6c
            java.lang.String r2 = "key"
            r1 = r5[r1]     // Catch: java.lang.Throwable -> L6c
            r6.put(r2, r1)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = "iv"
            r5 = r5[r0]     // Catch: java.lang.Throwable -> L6c
            r6.put(r1, r5)     // Catch: java.lang.Throwable -> L6c
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.o4.a(com.bytedance.applog.IAppLogInstance, org.json.JSONObject):void");
    }
}
