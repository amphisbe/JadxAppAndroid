package org.libpag;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
abstract class b {
    public static byte[] a(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        int responseCode;
        byte[] bArr;
        byte[] bArrReadFile = PAGDiskCache.ReadFile(str);
        if (bArrReadFile != null && bArrReadFile.length > 0) {
            return bArrReadFile;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream inputStream2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
            } catch (IOException e2) {
                e = e2;
                inputStream = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e10) {
            e = e10;
            inputStream = null;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
        if (responseCode / 100 != 2) {
            Log.e("NetworkFetcher", "Error: HTTP response code " + responseCode);
            try {
                byteArrayOutputStream.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            httpURLConnection.disconnect();
            return null;
        }
        inputStream = httpURLConnection.getInputStream();
        try {
            try {
                bArr = new byte[1024];
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStream;
            }
            while (true) {
                int i7 = inputStream.read(bArr);
                if (i7 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i7);
                th = th3;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
                if (httpURLConnection == null) {
                    throw th;
                }
                httpURLConnection.disconnect();
                throw th;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            PAGDiskCache.WriteFile(str, byteArray);
            try {
                inputStream.close();
            } catch (Exception e14) {
                e14.printStackTrace();
            }
            try {
                byteArrayOutputStream.close();
            } catch (Exception e15) {
                e15.printStackTrace();
            }
            httpURLConnection.disconnect();
            return byteArray;
        } catch (IOException e16) {
            e = e16;
            Log.e("NetworkFetcher", "Error: " + e.getMessage());
            e.printStackTrace();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e17) {
                    e17.printStackTrace();
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (Exception e18) {
                e18.printStackTrace();
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return null;
        }
    }
}
