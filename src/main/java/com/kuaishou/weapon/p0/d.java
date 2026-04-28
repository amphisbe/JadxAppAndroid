package com.kuaishou.weapon.p0;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f21296a = 2048;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21297b = ".gz";

    public static void a(InputStream inputStream, OutputStream outputStream) {
        GZIPOutputStream gZIPOutputStream;
        try {
            gZIPOutputStream = new GZIPOutputStream(outputStream);
        } catch (Throwable unused) {
            gZIPOutputStream = null;
        }
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int i7 = inputStream.read(bArr, 0, 2048);
                if (i7 == -1) {
                    gZIPOutputStream.flush();
                    gZIPOutputStream.finish();
                    gZIPOutputStream.close();
                    return;
                }
                gZIPOutputStream.write(bArr, 0, i7);
            }
        } catch (Throwable unused2) {
            if (gZIPOutputStream != null) {
                try {
                    gZIPOutputStream.close();
                } catch (Exception unused3) {
                }
            }
        }
    }

    public static void b(InputStream inputStream, OutputStream outputStream) throws Throwable {
        GZIPInputStream gZIPInputStream;
        byte[] bArr;
        GZIPInputStream gZIPInputStream2 = null;
        try {
            try {
                gZIPInputStream = new GZIPInputStream(inputStream);
                try {
                    bArr = new byte[2048];
                } catch (Exception unused) {
                    gZIPInputStream2 = gZIPInputStream;
                    if (gZIPInputStream2 == null) {
                        return;
                    } else {
                        gZIPInputStream2.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    gZIPInputStream2 = gZIPInputStream;
                    if (gZIPInputStream2 != null) {
                        try {
                            gZIPInputStream2.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
            } catch (Throwable th2) {
                th = th2;
            }
            while (true) {
                int i7 = gZIPInputStream.read(bArr, 0, 2048);
                if (i7 == -1) {
                    break;
                } else {
                    outputStream.write(bArr, 0, i7);
                }
            }
            gZIPInputStream.close();
            gZIPInputStream.close();
        } catch (Exception unused4) {
        }
    }

    public static byte[] a(byte[] bArr) {
        byte[] bArr2;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream = null;
        byte[] byteArray = null;
        byteArrayOutputStream = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    a(byteArrayInputStream, byteArrayOutputStream2);
                    byteArray = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.flush();
                    byteArrayOutputStream2.close();
                    byteArrayInputStream.close();
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused) {
                    }
                } catch (Throwable unused2) {
                    byte[] bArr3 = byteArray;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    bArr2 = bArr3;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (byteArrayInputStream == null) {
                        return bArr2;
                    }
                    byteArray = bArr2;
                }
            } catch (Throwable unused4) {
                bArr2 = null;
            }
        } catch (Throwable unused5) {
            bArr2 = null;
            byteArrayInputStream = null;
        }
        try {
            byteArrayInputStream.close();
        } catch (Exception unused6) {
        }
        return byteArray;
    }

    public static byte[] b(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    b(byteArrayInputStream, byteArrayOutputStream2);
                    bArr = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.flush();
                    byteArrayOutputStream2.close();
                    byteArrayInputStream.close();
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused) {
                    }
                } catch (Throwable unused2) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (byteArrayInputStream != null) {
                    }
                    return bArr;
                }
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            byteArrayInputStream = null;
        }
        try {
            byteArrayInputStream.close();
        } catch (Exception unused6) {
        }
        return bArr;
    }
}
