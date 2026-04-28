package com.ss.ttvideoengine.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.ss.ttvideoengine.JniUtils;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngineConfig;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TTHelper {
    private static final String TAG = "TTHelper";
    private static String mAppPath = null;
    private static final String queryStrAllowCharset = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_.~#[]!\\()*%";
    private static String sBoeSuffix = "";
    private static volatile String sLastExternalStorageState = null;
    private static volatile long sLastGetExternalStorageStateTime = -1;

    public static String appendQueryString(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.contains(str2)) ? str : !str.contains("?") ? AbstractC3879d.n(str, "?", str2) : AbstractC3879d.n(str, "&", str2);
    }

    public static String base64Decode(String str, String str2) {
        if (TextUtils.isEmpty(str) || !isBase64(str)) {
            return str;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            return TextUtils.isEmpty(str2) ? new String(bArrDecode, "utf-8") : JniUtils.getDecodedStrWithKey(bArrDecode, Base64.decode(str2, 0));
        } catch (Throwable th) {
            TTVideoEngineLog.d(TAG, th.toString());
            return "";
        }
    }

    public static byte[] base64DecodeToBytes(String str) {
        TTVideoEngineLog.d(TAG, "base64DecodeToBytes " + str);
        if (!TextUtils.isEmpty(str)) {
            try {
                return Base64.decode(str, 0);
            } catch (Throwable th) {
                TTVideoEngineLog.e(TAG, "base64DecodeToBytes " + th);
            }
        }
        return null;
    }

    @Nullable
    public static String buildBoeUrl(String str) {
        if (str == null) {
            return null;
        }
        if (TextUtils.isEmpty(sBoeSuffix)) {
            return str;
        }
        boolean zContains = str.contains(sBoeSuffix);
        boolean zIsIP = isIP(str);
        if (str.startsWith("https")) {
            str = str.replace("https", "http");
        }
        if (zIsIP || str.indexOf("http") != 0 || zContains) {
            return str;
        }
        try {
            String host = new URL(str).getHost();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(host);
            sb2.append("." + sBoeSuffix);
            return str.replace(host, sb2);
        } catch (Exception e2) {
            TTVideoEngineLog.d(e2);
            return str;
        }
    }

    public static String buildHttpUrl(String str) {
        return (TextUtils.isEmpty(str) || !str.startsWith("https")) ? str : str.replace("https", "http");
    }

    public static String buildHttpsUrl(String str) {
        return (TextUtils.isEmpty(str) || str.contains("http://127.0.0.1")) ? str : str.replaceAll("http:", "https:");
    }

    public static StringBuilder buildUrlEncodedQuery(Map<String, Object> map) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && entry.getValue() != null) {
                try {
                    sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(String.valueOf(entry.getValue()), "UTF-8"));
                    sb2.append("&");
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2;
    }

    @Nullable
    private static String bytesToHexString(byte[] bArr) {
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

    public static String computeMD5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(str.getBytes());
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception unused) {
            return str;
        }
    }

    public static void configBoeSuffix(String str) {
        sBoeSuffix = str;
    }

    public static String customBase64Decode(String str) {
        return (str == null || str.length() == 0) ? str : str.replace("$", "_").replace("@", "/").replace("#", ".");
    }

    public static String customBase64Encode(String str) {
        return (str == null || str.length() == 0) ? str : str.replace("_", "$").replace("/", "@").replace(".", "#");
    }

    @Nullable
    public static String decodeUrl(String str) throws UnsupportedEncodingException {
        String str2 = "";
        while (!str2.equals(str)) {
            try {
                str2 = str;
                str = URLDecoder.decode(str, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        return str;
    }

    public static HashMap<String, Resolution> defaultAudioResolutionMap() {
        return new HashMap<String, Resolution>() { // from class: com.ss.ttvideoengine.utils.TTHelper.2
            {
                put(Constants.MEDIUM, Resolution.Standard);
                put("higher", Resolution.High);
                put("highest", Resolution.SuperHigh);
                put("original", Resolution.ExtremelyHigh);
                put("lossless", Resolution.FourK);
            }
        };
    }

    public static HashMap<String, Resolution> defaultVideoResolutionMap() {
        return new HashMap<String, Resolution>() { // from class: com.ss.ttvideoengine.utils.TTHelper.1
            {
                put("240p", Resolution.L_Standard);
                put("360p", Resolution.Standard);
                put("480p", Resolution.High);
                put("540p", Resolution.H_High);
                put("720p", Resolution.SuperHigh);
                put("1080p", Resolution.ExtremelyHigh);
                put("2k", Resolution.TwoK);
                put("4k", Resolution.FourK);
                put("hdr", Resolution.HDR);
                put("1080p 50fps", Resolution.ExtremelyHigh_50F);
                put("2k 50fps", Resolution.TwoK_50F);
                put("4k 50fps", Resolution.FourK_50F);
                put("1080p 60fps", Resolution.ExtremelyHigh_60F);
                put("2k 60fps", Resolution.TwoK_60F);
                put("4k 60fps", Resolution.FourK_60F);
                put("1080p 120fps", Resolution.ExtremelyHigh_120F);
                put("2k 120fps", Resolution.TwoK_120F);
                put("4k 120fps", Resolution.FourK_120F);
                put("240p HDR", Resolution.L_Standard_HDR);
                put("360p HDR", Resolution.Standard_HDR);
                put("480p HDR", Resolution.High_HDR);
                put("540p HDR", Resolution.H_High_HDR);
                put("720p HDR", Resolution.SuperHigh_HDR);
                put("1080p HDR", Resolution.ExtremelyHigh_HDR);
                put("2k HDR", Resolution.TwoK_HDR);
                put("4k HDR", Resolution.FourK_HDR);
                put("8k", Resolution.EightK);
                put("1080p+", Resolution.ExtremelyHighPlus);
            }
        };
    }

    public static void deleteBeforeDirFiles(Context context) {
        String appFilesPath;
        File[] fileArrListFiles;
        if (context == null || (appFilesPath = getAppFilesPath(context)) == null) {
            return;
        }
        File file = new File(appFilesPath);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() && file2.getName().matches("^[0-9]{1,15}\\.cach$")) {
                file2.delete();
            }
        }
    }

    @Nullable
    public static String encodeQuery(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Uri.encode(str, queryStrAllowCharset);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static String encodeUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    @Nullable
    public static Error errorWithJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new Error(jSONObject.optString("domain"), jSONObject.optInt(Module.ResponseKey.Code), jSONObject.optInt("innerCode"), jSONObject.optString("des"));
        } catch (Throwable th) {
            TTVideoEngineLog.e("TTVideoEngineTTHelper", "generate error fail. " + th + " " + jSONObject);
            return null;
        }
    }

    public static String genTrackID(String str, long j) {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            sb2.append("T");
        }
        sb2.append(j);
        sb2.append("T");
        sb2.append(Integer.toString((int) (Math.random() * 65535.0d)));
        return sb2.toString();
    }

    @Nullable
    public static String getAppFilesPath(Context context) {
        String str = mAppPath;
        if (str != null) {
            return str;
        }
        if (context == null) {
            return null;
        }
        try {
            String absolutePath = context.getApplicationContext().getFilesDir().getAbsolutePath();
            mAppPath = absolutePath;
            return absolutePath;
        } catch (Exception unused) {
            return null;
        }
    }

    public static long getAvailableStorageSize(Context context) {
        if (context == null || Environment.getDataDirectory() == null) {
            return -1L;
        }
        return getDirectoryAvailableSize(context.getFilesDir().getParent());
    }

    public static Class<?> getClzUsingPluginLoader(int i7, String str) throws Exception {
        if (i7 < 0 || TextUtils.isEmpty(str)) {
            throw new Exception("pluginName or/and className is empty");
        }
        ClassLoader classLoader = TTVideoEngineConfig.getClassLoader(i7);
        return classLoader == null ? Class.forName(str) : Class.forName(str, true, classLoader);
    }

    public static long getDirectoryAvailableSize(String str) {
        long blockSize;
        long availableBlocks;
        try {
            StatFs statFs = new StatFs(str);
            if (isAndroidJB2()) {
                blockSize = statFs.getBlockSizeLong();
                availableBlocks = statFs.getAvailableBlocksLong();
            } else {
                blockSize = statFs.getBlockSize();
                availableBlocks = statFs.getAvailableBlocks();
            }
            return blockSize * availableBlocks;
        } catch (IllegalArgumentException unused) {
            return -1L;
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0024: MOVE (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:13:0x0024 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getFileMd5(java.io.File r7) {
        /*
            boolean r0 = r7.isFile()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]
            java.lang.String r3 = "MD5"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
        L17:
            r7 = 0
            int r5 = r4.read(r2, r7, r0)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L26
            r6 = -1
            if (r5 == r6) goto L28
            r3.update(r2, r7, r5)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L26
            goto L17
        L23:
            r7 = move-exception
            r1 = r4
            goto L4b
        L26:
            r7 = move-exception
            goto L3d
        L28:
            r4.close()     // Catch: java.io.IOException -> L2c
            goto L30
        L2c:
            r7 = move-exception
            r7.printStackTrace()
        L30:
            byte[] r7 = r3.digest()
            java.lang.String r7 = bytesToHexString(r7)
            return r7
        L39:
            r7 = move-exception
            goto L4b
        L3b:
            r7 = move-exception
            r4 = r1
        L3d:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L4a
            r4.close()     // Catch: java.io.IOException -> L46
            goto L4a
        L46:
            r7 = move-exception
            r7.printStackTrace()
        L4a:
            return r1
        L4b:
            if (r1 == 0) goto L55
            r1.close()     // Catch: java.io.IOException -> L51
            goto L55
        L51:
            r0 = move-exception
            r0.printStackTrace()
        L55:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.utils.TTHelper.getFileMd5(java.io.File):java.lang.String");
    }

    public static long getFreeSize(Context context) {
        if (context != null && isExternalStorageWritable()) {
            return getAvailableStorageSize(context);
        }
        return -1L;
    }

    public static String getHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b8 : bArr) {
            String hexString = Integer.toHexString(b8 & 255);
            if (hexString.length() < 2) {
                sb2.append(0);
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static Looper getLooper() {
        return Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
    }

    public static String getParam(String str, String str2) {
        List<String> urlSlices = getUrlSlices(str, str2);
        if (urlSlices != null && urlSlices.size() != 0) {
            for (String str3 : urlSlices) {
                if (str3.startsWith(str2 + "=")) {
                    return str3.substring(str2.length() + 1);
                }
            }
        }
        return null;
    }

    @Nullable
    private static List<String> getUrlSlices(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("[?]");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[0];
        String str4 = strArrSplit[1];
        int iIndexOf = str4.indexOf(str2 + "=");
        if (iIndexOf == -1) {
            return null;
        }
        arrayList.add(str3);
        arrayList.add("?");
        arrayList.add(str4.substring(0, iIndexOf));
        int iIndexOf2 = str4.indexOf("&", iIndexOf);
        if (iIndexOf2 == -1) {
            arrayList.add(str4.substring(iIndexOf));
            return arrayList;
        }
        arrayList.add(str4.substring(iIndexOf, iIndexOf2));
        arrayList.add(str4.substring(iIndexOf2));
        return arrayList;
    }

    public static float getVolume(Context context) {
        return TTVideoEngineInternalHelper.getVolume(context);
    }

    public static String hmacSha1(String str) {
        byte[] settingSignature = JniUtils.getSettingSignature(str);
        if (settingSignature != null) {
            return getHexString(settingSignature);
        }
        TTVideoEngineLog.d(TAG, "hmacSha1 signature is null");
        return null;
    }

    public static boolean isAndroidJB2() {
        return true;
    }

    public static boolean isBase64(String str) {
        return Pattern.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$", str);
    }

    public static boolean isEmpty(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    public static boolean isExternalStorageWritable() {
        return "mounted".equals(safeGetExternalStorageState());
    }

    public static boolean isIP(String str) {
        if (str != null) {
            String host = "";
            if (!str.equals("")) {
                try {
                    host = new URL(str).getHost();
                } catch (Exception e2) {
                    TTVideoEngineLog.d(e2);
                }
                if (Pattern.compile("([1-9]|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}").matcher(host).find()) {
                    return true;
                }
                int iIndexOf = str.indexOf("[");
                int iIndexOf2 = str.indexOf("]");
                if (iIndexOf > 0 && iIndexOf2 > iIndexOf && str.substring(iIndexOf, iIndexOf2).indexOf(":") > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isStringHex(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^[A-Fa-f0-9]+$");
    }

    public static boolean isTranscodeUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        TTVideoEngineLog.d("isTranscodeUrl", "----start check url:" + str);
        String queryParameter = Uri.parse(str).getQueryParameter("btag");
        if (TextUtils.isEmpty(queryParameter)) {
            TTVideoEngineLog.d("isTranscodeUrl", "get query value is null");
            return false;
        }
        TTVideoEngineLog.d("isTranscodeUrl", "get query value is:" + queryParameter);
        if (!isStringHex(queryParameter)) {
            TTVideoEngineLog.d("isTranscodeUrl", "not hex string");
            return false;
        }
        BigInteger bigInteger = new BigInteger(queryParameter, 16);
        BigInteger bigInteger2 = new BigInteger("80000", 16);
        if (bigInteger.and(bigInteger2).compareTo(bigInteger2) == 0) {
            TTVideoEngineLog.d("isTranscodeUrl", "end url is transcoded");
            return true;
        }
        TTVideoEngineLog.d("isTranscodeUrl", "****end url is not transcoded");
        return false;
    }

    public static boolean isTranscodeUrlList(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (isTranscodeUrl(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    public static JSONObject jsonWithError(Error error) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        if (error == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject();
        } catch (Throwable th) {
            th = th;
        }
        try {
            jSONObject.put("domain", error.domain);
            jSONObject.put(Module.ResponseKey.Code, error.code);
            jSONObject.put("innerCode", error.internalCode);
            jSONObject.put("des", error.description);
            return jSONObject;
        } catch (Throwable th2) {
            th = th2;
            jSONObject2 = jSONObject;
            TTVideoEngineLog.e("TTVideoEngineTTHelper", "error to json fail. " + th + " " + jSONObject2.toString());
            return jSONObject2;
        }
    }

    @Nullable
    public static String keyFromFilePath(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (context != null) {
            String appFilesPath = getAppFilesPath(context);
            if (!TextUtils.isEmpty(appFilesPath)) {
                str.replace(appFilesPath, "");
            }
        }
        return md5(str);
    }

    public static String md5(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(SameMD5.TAG).digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b8 : bArrDigest) {
                String hexString = Integer.toHexString(b8 & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e2) {
            TTVideoEngineLog.d(e2);
            return "";
        }
    }

    @NonNull
    public static <T> T nonNullElse(@Nullable T t10, @NonNull T t11) {
        return t10 == null ? t11 : t10;
    }

    public static String overrideUrlParam(String str, String str2, String str3) {
        List<String> urlSlices = getUrlSlices(str, str2);
        if (urlSlices == null || urlSlices.size() == 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str4 : urlSlices) {
            if (str4.startsWith(str2 + "=")) {
                AbstractC3879d.v(sb2, str2, "=", str3);
            } else {
                sb2.append(str4);
            }
        }
        return sb2.toString();
    }

    public static int parseInt(Object obj) {
        obj.getClass();
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof String) {
            return Integer.parseInt((String) obj);
        }
        throw new NumberFormatException("Can't format " + obj.getClass() + " to int");
    }

    public static void recursionDeleteFile(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                file.delete();
                return;
            }
            for (File file2 : fileArrListFiles) {
                recursionDeleteFile(file2);
            }
            file.delete();
        }
    }

    public static String replaceHostInURL(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            String host = new URI(str).getHost();
            return TextUtils.isEmpty(host) ? str : str.replaceFirst(host, str2);
        } catch (URISyntaxException e2) {
            e2.printStackTrace();
            return str;
        }
    }

    public static String safeGetExternalStorageState() {
        if (!TextUtils.isEmpty(sLastExternalStorageState) && System.currentTimeMillis() - sLastGetExternalStorageStateTime < 5000) {
            return sLastExternalStorageState;
        }
        try {
            sLastGetExternalStorageStateTime = System.currentTimeMillis();
            sLastExternalStorageState = Environment.getExternalStorageState();
            return sLastExternalStorageState;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static float safeGetFloat(Map<String, Object> map, @NonNull String str, float f5) {
        Object obj = map == null ? null : map.get(str);
        return obj instanceof Float ? ((Float) obj).floatValue() : f5;
    }

    public static int safeGetInt(Map<String, Object> map, @NonNull String str, int i7) {
        Object obj = map == null ? null : map.get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i7;
    }

    public static long safeGetLong(Map<String, Object> map, @NonNull String str, long j) {
        Object obj = map == null ? null : map.get(str);
        return obj instanceof Long ? ((Long) obj).longValue() : j;
    }

    @Nullable
    public static String safeGetString(Map<String, Object> map, @NonNull String str, @Nullable String str2) {
        Object obj = map == null ? null : map.get(str);
        return obj instanceof String ? (String) obj : str2;
    }

    public static double safeParseDouble(JSONObject jSONObject, String str, double d9) {
        String strOptString = jSONObject.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return d9;
        }
        try {
            return Double.parseDouble(strOptString);
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return d9;
        }
    }

    public static float safeParseFloat(JSONObject jSONObject, String str, float f5) {
        String strOptString = jSONObject.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return f5;
        }
        try {
            return Float.parseFloat(strOptString);
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return f5;
        }
    }

    public static long safelyUnbox(Long l9) {
        return ((Long) nonNullElse(l9, 0L)).longValue();
    }

    public static int versionStringToInt(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length <= 0) {
            return 0;
        }
        int i7 = 0;
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            if (i9 == 0) {
                try {
                    i7 = Integer.parseInt(strArrSplit[i9]);
                } catch (Exception unused) {
                }
            } else {
                i7 = (i7 * 100) + Integer.parseInt(strArrSplit[i9]);
            }
        }
        return i7;
    }

    public static boolean isEmpty(Map map) {
        return map == null || map.size() == 0;
    }

    public static boolean isEmpty(String[] strArr) {
        return strArr == null || strArr.length == 0;
    }

    public static boolean isEmpty(List list) {
        return list == null || list.isEmpty();
    }

    public static String base64Decode(String str) {
        return base64Decode(str, null);
    }
}
