package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MVCryptUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile MVCryptUtils f18249a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f18250b = true;

    private MVCryptUtils() {
    }

    public static Pair<Integer, String> a(String str) throws Throwable {
        byte[] bArrBc;
        if (!f18250b) {
            return new Pair<>(501, null);
        }
        if (str == null || str.length() == 0) {
            return new Pair<>(502, null);
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        if (bArrDecode == null || bArrDecode.length == 0) {
            return new Pair<>(504, null);
        }
        try {
            bArrBc = bc(1011, bArrDecode);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArrBc = null;
        }
        if (bArrBc == null || bArrBc.length == 0) {
            return new Pair<>(506, null);
        }
        String strA = a(bArrBc);
        return TextUtils.isEmpty(strA) ? new Pair<>(503, null) : new Pair<>(0, strA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    private static byte[] b(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        byte[] byteArray = null;
        gZIPOutputStream = null;
        byteArray = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str != null) {
            ?? length = str.length();
            try {
                try {
                } catch (Exception e2) {
                    Log.e("ARMOR", e2.toString());
                }
                if (length != 0) {
                    try {
                        length = new ByteArrayOutputStream();
                    } catch (Exception e10) {
                        e = e10;
                        length = 0;
                        gZIPOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        length = 0;
                    }
                    try {
                        gZIPOutputStream = new GZIPOutputStream(length);
                    } catch (Exception e11) {
                        e = e11;
                        gZIPOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (gZIPOutputStream2 != null) {
                            try {
                                gZIPOutputStream2.close();
                            } catch (Exception e12) {
                                Log.e("ARMOR", e12.toString());
                                throw th;
                            }
                        }
                        if (length != 0) {
                            length.toByteArray();
                            length.close();
                        }
                        throw th;
                    }
                    try {
                        gZIPOutputStream.write(str.getBytes("utf-8"));
                        gZIPOutputStream.close();
                        byteArray = length.toByteArray();
                        length.close();
                    } catch (Exception e13) {
                        e = e13;
                        Log.e("ARMOR", e.toString());
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                        if (length != 0) {
                            byteArray = length.toByteArray();
                            length.close();
                        }
                    }
                    return byteArray;
                }
            } catch (Throwable th3) {
                th = th3;
                gZIPOutputStream2 = gZIPOutputStream;
            }
        }
        return null;
    }

    public static native byte[] bc(int i7, byte[] bArr);

    public static Pair<Integer, JSONObject> a(JSONObject jSONObject) throws Throwable {
        byte[] bArrBc;
        if (!f18250b) {
            return new Pair<>(501, null);
        }
        if (jSONObject == null) {
            return new Pair<>(502, null);
        }
        byte[] bArrB = b(jSONObject.toString());
        if (bArrB == null || bArrB.length == 0) {
            return new Pair<>(503, null);
        }
        try {
            bArrBc = bc(1010, bArrB);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArrBc = null;
        }
        if (bArrBc == null || bArrBc.length == 0) {
            return new Pair<>(505, null);
        }
        String strEncodeToString = Base64.encodeToString(bArrBc, 0);
        JSONObject jSONObject2 = new JSONObject();
        if (TextUtils.isEmpty(strEncodeToString)) {
            return new Pair<>(504, null);
        }
        jSONObject2.put(PglCryptUtils.KEY_MESSAGE, strEncodeToString);
        jSONObject2.put("cypher", 4);
        return new Pair<>(0, jSONObject2);
    }

    public static MVCryptUtils a() {
        if (f18249a == null) {
            synchronized (MVCryptUtils.class) {
                try {
                    if (f18249a == null) {
                        try {
                            System.loadLibrary("mvarmor");
                        } catch (Throwable unused) {
                            f18250b = false;
                        }
                        f18249a = new MVCryptUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18249a;
    }

    private static String a(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        Exception exc;
        String str;
        GZIPInputStream gZIPInputStream2 = null;
        String string = null;
        gZIPInputStream2 = null;
        gZIPInputStream2 = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i7 = gZIPInputStream.read(bArr2);
                            if (i7 == -1) {
                                string = byteArrayOutputStream.toString("utf-8");
                                byteArrayInputStream.close();
                                try {
                                    gZIPInputStream.close();
                                    byteArrayOutputStream.close();
                                    return string;
                                } catch (Exception e2) {
                                    Log.e("ARMOR", e2.toString());
                                    return string;
                                }
                            }
                            byteArrayOutputStream.write(bArr2, 0, i7);
                        }
                    } catch (Exception e10) {
                        str = string;
                        gZIPInputStream2 = gZIPInputStream;
                        exc = e10;
                        Log.e("ARMOR", exc.toString());
                        if (gZIPInputStream2 != null) {
                            try {
                                gZIPInputStream2.close();
                            } catch (Exception e11) {
                                Log.e("ARMOR", e11.toString());
                                return str;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return str;
                    } catch (Throwable th2) {
                        th = th2;
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                            } catch (Exception e12) {
                                Log.e("ARMOR", e12.toString());
                                throw th;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    gZIPInputStream = gZIPInputStream2;
                    th = th3;
                }
            } catch (Exception e13) {
                exc = e13;
                str = null;
            }
        } catch (Exception e14) {
            byteArrayOutputStream = null;
            exc = e14;
            str = null;
        } catch (Throwable th4) {
            gZIPInputStream = null;
            th = th4;
            byteArrayOutputStream = null;
        }
    }
}
