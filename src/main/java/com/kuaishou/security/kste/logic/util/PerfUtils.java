package com.kuaishou.security.kste.logic.util;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.yy.mobile.rollingtextview.CharOrder;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class PerfUtils {
    public static final String DEVICE_ID = "3";
    public static final String DRMCLIENTSDK_SESSION_ID = "0";
    public static final String ERRORCODE_ID = "8";
    public static final String EXCEPTION_DESC_ID = "9";
    public static final String KPN_ID = "5";
    public static final String LOG_ID_DRM_DG_TOKEN = "800100";
    public static final String LOG_ID_DRM_ERR_REPORT = "800101";
    public static final String NATIVE_SECURITY_SESSION_ID = "-1";
    public static final String OTHERINFO_ID = "7";
    public static final String PLATFORM_ID = "4";
    public static final String PLAYER_SESSION_ID = "6";
    public static final String RANDOM_ID = "-2";
    public static final String TOKEN_ID = "1";
    public static final String USER_ID = "2";
    public final boolean isPrepareHandler = false;

    public enum DRMCLIENTERROR {
        ERROR_SERVER_NO_RESPONSE(20010001),
        ERROR_REQUEST_FAIL(20010002),
        ERROR_SERVER_UNKNOWN(20010003),
        ERROR_SERVER_MISSING_PARAMETER(20010004),
        ERROR_SERVER_INVALID_PARAMETER(20010005),
        ERROR_SERVER_TOKEN_EXPIRED(20010006),
        ERROR_SERVER_SIGNATURE_NOT_MATCH(20010007),
        ERROR_SERVER_TOKEN_INVALID(20010008),
        ERROR_NETWORK_UNKNOWN(20010009),
        ERROR_NETWORK_UNSUPPORTED(20010010),
        ERROR_NETWORK_RESOLVE(20010011),
        ERROR_NETWORK_CONNECT_TIMEOUT(20010012),
        ERROR_NETWORK_COULD_NOT_CONNECT(20010013),
        ERROR_NETWORK_HTTP_403(20010014),
        ERROR_NETWORK_HTTP_404(20010015),
        ERROR_NETWORK_HTTP_4XX(20010016),
        ERROR_NETWORK_HTTP_5XX(20010017),
        ERROR_KSDRM_UNKNOWN(20012001),
        ERROR_KSDRM_EXTRADECTYPE_UNIMPLEMENTED(20012002),
        ERROR_KSDRM_TOKEN_KEY_NOTFOUND(20012003),
        ERROR_KSDRM_DECRYPT_ERROR(20012004);

        public final int value;

        DRMCLIENTERROR(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public final class Holder {
        public static final PerfUtils sInstance = new PerfUtils();
    }

    public static String bytesToHex(byte[] bArr) {
        char[] charArray = CharOrder.Hex.toCharArray();
        if (bArr == null) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte b8 = bArr[i7];
            int i9 = i7 * 2;
            cArr[i9] = charArray[(b8 & 255) >>> 4];
            cArr[i9 + 1] = charArray[b8 & 15];
        }
        return new String(cArr);
    }

    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b8 : bArr) {
            String hexString = Integer.toHexString(b8 & 255);
            if (hexString.length() < 2) {
                sb2.append(0);
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static PerfUtils get() {
        return Holder.sInstance;
    }

    public static String getFileMD5(File file) {
        if (!file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i7 = fileInputStream.read(bArr, 0, 1024);
                if (i7 == -1) {
                    fileInputStream.close();
                    return bytesToHexString(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i7);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void reportJavaException(int i7, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", "");
            jSONObject.put("2", "");
            jSONObject.put("3", "");
            jSONObject.put("4", "ANDROID");
            jSONObject.put("5", "KUAISHOU");
            jSONObject.put("6", "");
            jSONObject.put("7", "");
            jSONObject.put(ERRORCODE_ID, i7);
            jSONObject.put(EXCEPTION_DESC_ID, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void reportNativeExceptionInfo(String str) {
    }
}
