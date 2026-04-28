package com.kwai.network.a;

import android.content.Context;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public class i7 {
    static {
        PrintWriter printWriter;
        Throwable th;
        p7 p7Var;
        Throwable th2;
        char c5 = File.separatorChar;
        p7 p7Var2 = null;
        try {
            p7Var = new p7(4);
        } catch (Exception e2) {
            e = e2;
            printWriter = null;
        } catch (Throwable th3) {
            printWriter = null;
            th = th3;
            p7Var = null;
        }
        try {
            printWriter = new PrintWriter(p7Var);
            try {
                printWriter.println();
                p7Var.f22981a.getClass();
            } catch (Exception e10) {
                e = e10;
                p7Var2 = p7Var;
                try {
                    e.printStackTrace();
                    p7Var = p7Var2;
                } catch (Throwable th4) {
                    th2 = th4;
                    p7Var = p7Var2;
                    th = th2;
                    C3139f.a(printWriter);
                    C3139f.a(p7Var);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                C3139f.a(printWriter);
                C3139f.a(p7Var);
                throw th;
            }
        } catch (Exception e11) {
            printWriter = null;
            p7Var2 = p7Var;
            e = e11;
        } catch (Throwable th6) {
            th2 = th6;
            printWriter = null;
            th = th2;
            C3139f.a(printWriter);
            C3139f.a(p7Var);
            throw th;
        }
        C3139f.a(printWriter);
        C3139f.a(p7Var);
    }

    public static long a(File file) {
        try {
            if (!file.exists()) {
                return 0L;
            }
            StatFs statFs = new StatFs(file.getAbsolutePath());
            return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static String b(File file) {
        return a(new InputStreamReader(new BufferedInputStream(new FileInputStream(file)), e7.f21989b));
    }

    public static long a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return a(new File(str));
    }

    public static String b(InputStream inputStream) {
        return a(inputStream, Charset.defaultCharset());
    }

    public static String a(Context context, String str) {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            return a(inputStreamOpen, e7.a(Charset.defaultCharset()));
        } finally {
            C3139f.a(inputStreamOpen);
        }
    }

    public static String a(InputStream inputStream) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2 = null;
        try {
            InputStreamReader inputStreamReader3 = new InputStreamReader(inputStream);
            try {
                bufferedReader = new BufferedReader(inputStreamReader3, 1024);
            } catch (Throwable th2) {
                inputStreamReader = inputStreamReader3;
                th = th2;
                bufferedReader = null;
            }
            try {
                String strA = a(bufferedReader);
                C3139f.a(bufferedReader);
                C3139f.a(inputStreamReader3);
                return strA;
            } catch (Throwable th3) {
                inputStreamReader = inputStreamReader3;
                th = th3;
                inputStreamReader2 = inputStreamReader;
                C3139f.a(bufferedReader);
                C3139f.a(inputStreamReader2);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    public static String a(Reader reader) throws Throwable {
        StringWriter stringWriter;
        StringWriter stringWriter2 = new StringWriter();
        try {
            stringWriter = new StringWriter();
        } catch (Throwable th) {
            th = th;
        }
        try {
            char[] cArr = new char[1024];
            while (true) {
                int i7 = reader.read(cArr);
                if (i7 == -1) {
                    String string = stringWriter.toString();
                    C3139f.a(reader);
                    C3139f.a(stringWriter);
                    return string;
                }
                stringWriter.write(cArr, 0, i7);
            }
        } catch (Throwable th2) {
            th = th2;
            stringWriter2 = stringWriter;
            C3139f.a(reader);
            C3139f.a(stringWriter2);
            throw th;
        }
    }

    public static void a(String str, OutputStream outputStream, Charset charset) throws IOException {
        if (str != null) {
            outputStream.write(str.getBytes(e7.a(charset)));
        }
    }

    public static String a(InputStream inputStream, Charset charset) throws IOException {
        p7 p7Var = new p7();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, e7.a(charset));
        char[] cArr = new char[4096];
        while (true) {
            int i7 = inputStreamReader.read(cArr);
            if (-1 == i7) {
                return p7Var.f22981a.toString();
            }
            p7Var.write(cArr, 0, i7);
        }
    }
}
