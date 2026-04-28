package com.kwai.network.a;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.SystemClock;
import android.system.Os;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.stats.CodePackage;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.b8;
import com.kwai.network.library.crash.model.message.DiskInfo;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.model.message.JavaExceptionMessage;
import com.kwai.network.library.crash.model.message.MemoryInfo;
import com.kwai.network.library.crash.model.message.NativeExceptionMessage;
import com.kwai.network.library.crash.model.message.ThreadInfo;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class z8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final File f23906a = new File("/proc/self/fd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final File f23907b = new File("/proc/self/task");

    public static double a(long j) {
        return BigDecimal.valueOf((j >> 20) / 1024.0f).setScale(2, 4).floatValue();
    }

    public static String b(String str) {
        return str.contains(".") ? str.substring(0, str.lastIndexOf(46)) : str;
    }

    public static void c(File file) {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            Object objA = j7.a(j7.a("android.app.ActivityThread", "currentActivityThread", new Object[0]), "mAppThread");
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 1006632960);
            ParcelFileDescriptor fileDescriptor = parcelFileDescriptorOpen;
            if (!r7.a(26)) {
                fileDescriptor = parcelFileDescriptorOpen.getFileDescriptor();
            }
            if (r7.a(24)) {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
                j7.a(objA, "dumpMemInfo", fileDescriptor, memoryInfo, bool, bool2, bool2, bool, bool, new String[0]);
            } else if (r7.a(23)) {
                Boolean bool3 = Boolean.FALSE;
                Boolean bool4 = Boolean.TRUE;
                j7.a(objA, "dumpMemInfo", fileDescriptor, memoryInfo, bool3, bool4, bool4, bool3, new String[0]);
            } else if (r7.a(19)) {
                Boolean bool5 = Boolean.FALSE;
                Boolean bool6 = Boolean.TRUE;
                j7.a(objA, "dumpMemInfo", fileDescriptor, memoryInfo, bool5, bool6, bool6, new String[0]);
            }
            ParcelFileDescriptor parcelFileDescriptorOpen2 = ParcelFileDescriptor.open(file, 973078528);
            ParcelFileDescriptor fileDescriptor2 = parcelFileDescriptorOpen2;
            if (!r7.a(26)) {
                fileDescriptor2 = parcelFileDescriptorOpen2.getFileDescriptor();
            }
            j7.a(objA, "dumpGfxInfo", fileDescriptor2, new String[]{r7.a(b8.a.f21801a.f21799b.f23880i)});
        } catch (Exception e2) {
            gc.b(e2);
        }
    }

    public static void d(File file) throws Throwable {
        try {
            C3139f.a(r7.a(21) ? new String[]{"logcat", "-v", "threadtime", "-b", "main", "-b", "system", "-b", "events", "-b", "crash", "-d", "-f", file.getPath()} : new String[]{"logcat", "-v", "threadtime", "-b", "main", "-b", "system", "-b", "events", "-d", "-f", file.getPath()}, 0);
        } catch (IOException e2) {
            gc.b(e2);
        }
    }

    public static String a(Context context) {
        File file;
        StringBuilder sb2 = new StringBuilder();
        ClassLoader classLoader = context.getClassLoader();
        if (classLoader != null) {
            String string = classLoader.toString();
            sb2.append("ClassLoader 0 : " + string);
            int i7 = 0;
            while (classLoader.getParent() != null) {
                classLoader = classLoader.getParent();
                i7++;
                StringBuilder sbQ = AbstractC3879d.q(i7, "\nClassLoader ", " : ");
                sbQ.append(classLoader.toString());
                sb2.append(sbQ.toString());
            }
            if (string != null) {
                String[] strArrSplit = string.split("\"");
                if (strArrSplit.length >= 2) {
                    StringBuilder sb3 = new StringBuilder("\n====path: ");
                    sb3.append(strArrSplit[1]);
                    sb3.append(", length: ");
                    try {
                        file = new File(strArrSplit[1]);
                    } catch (Exception unused) {
                    }
                    long length = file.exists() ? file.length() : -1L;
                    sb3.append(length);
                    sb2.append(sb3.toString());
                }
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedWriter, java.io.Writer] */
    public static void b(File file) throws Throwable {
        ?? bufferedWriter;
        try {
            h7.d(file);
            ?? HasNext = 0;
            HasNext = 0;
            HasNext = 0;
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(file, true));
                } catch (FileNotFoundException e2) {
                    e = e2;
                } catch (IOException e10) {
                    e = e10;
                }
                try {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
                    while (true) {
                        HasNext = it.hasNext();
                        if (HasNext == 0) {
                            break;
                        }
                        Map.Entry<Thread, StackTraceElement[]> next = it.next();
                        String strA = a(next.getValue());
                        if (strA.isEmpty()) {
                            strA = "(no managed stack frames)\n";
                        }
                        bufferedWriter.write(next.getKey().getName());
                        bufferedWriter.newLine();
                        bufferedWriter.write(strA);
                        bufferedWriter.newLine();
                    }
                } catch (FileNotFoundException e11) {
                    e = e11;
                    HasNext = bufferedWriter;
                    gc.b(e);
                    bufferedWriter = HasNext;
                } catch (IOException e12) {
                    e = e12;
                    HasNext = bufferedWriter;
                    gc.b(e);
                    bufferedWriter = HasNext;
                } catch (Throwable th) {
                    th = th;
                    HasNext = bufferedWriter;
                    C3139f.a((Closeable) HasNext);
                    throw th;
                }
                C3139f.a((Closeable) bufferedWriter);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e13) {
            gc.b(e13);
        }
    }

    public static String a(String str) {
        return (str.contains("(") && str.contains(")")) ? str.substring(str.lastIndexOf(40) + 1, str.lastIndexOf(41)) : str;
    }

    public static void a(p8 p8Var, String str, File file) throws Throwable {
        BufferedReader bufferedReader;
        String line;
        try {
            h7.d(file);
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    if (p8Var != null) {
                        do {
                            try {
                                line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                            } catch (FileNotFoundException e2) {
                                e = e2;
                                bufferedReader2 = bufferedReader;
                                gc.b(e);
                                bufferedReader = bufferedReader2;
                            } catch (IOException e10) {
                                e = e10;
                                bufferedReader2 = bufferedReader;
                                gc.b(e);
                                bufferedReader = bufferedReader2;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader;
                                C3139f.a(bufferedReader2);
                                throw th;
                            }
                        } while (!line.isEmpty());
                    }
                } catch (FileNotFoundException e11) {
                    e = e11;
                } catch (IOException e12) {
                    e = e12;
                }
                C3139f.a(bufferedReader);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e13) {
            gc.b(e13);
        }
    }

    public static void a(File file) {
        if (file == null) {
            return;
        }
        try {
            h7.a(file);
        } catch (Exception e2) {
            gc.b(e2);
        }
    }

    public static void a(File file, File file2) {
        Throwable th;
        BufferedWriter bufferedWriter;
        IOException e2;
        BufferedReader bufferedReader;
        try {
            h7.d(file);
            h7.d(file2);
            BufferedReader bufferedReader2 = null;
            bufferedWriter = null;
            bufferedWriter = null;
            bufferedWriter = null;
            bufferedWriter = null;
            BufferedWriter bufferedWriter2 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (FileNotFoundException e10) {
                e2 = e10;
                bufferedReader = null;
            } catch (IOException e11) {
                e2 = e11;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = null;
                C3139f.a(bufferedWriter);
                C3139f.a(bufferedReader2);
                throw th;
            }
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file2, true));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        bufferedWriter.write(line);
                        bufferedWriter.newLine();
                    } catch (FileNotFoundException e12) {
                        e2 = e12;
                        bufferedWriter2 = bufferedWriter;
                        try {
                            gc.b(e2);
                            bufferedWriter = bufferedWriter2;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedWriter = bufferedWriter2;
                            bufferedReader2 = bufferedReader;
                            C3139f.a(bufferedWriter);
                            C3139f.a(bufferedReader2);
                            throw th;
                        }
                    } catch (IOException e13) {
                        e2 = e13;
                        bufferedWriter2 = bufferedWriter;
                        gc.b(e2);
                        bufferedWriter = bufferedWriter2;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader2 = bufferedReader;
                        C3139f.a(bufferedWriter);
                        C3139f.a(bufferedReader2);
                        throw th;
                    }
                }
            } catch (FileNotFoundException e14) {
                e2 = e14;
            } catch (IOException e15) {
                e2 = e15;
            } catch (Throwable th5) {
                th = th5;
                bufferedWriter = bufferedWriter2;
                bufferedReader2 = bufferedReader;
                C3139f.a(bufferedWriter);
                C3139f.a(bufferedReader2);
                throw th;
            }
            C3139f.a(bufferedWriter);
            C3139f.a(bufferedReader);
        } catch (IOException e16) {
            gc.b(e16);
        }
    }

    public static void a(File file, CharSequence charSequence) {
        a(file, charSequence, Charset.defaultCharset(), false);
    }

    public static void a(ExceptionMessage exceptionMessage, int i7) {
        d8 d8Var = b8.a.f21801a.f21799b.f23874c;
        if (d8Var == null) {
            gc.a(ITTVideoEngineEventSource.KEY_TAG, "getter is null!");
            return;
        }
        l8 l8VarA = d8Var.a(i7);
        if (l8VarA != null) {
            exceptionMessage.k = l8VarA.f22585a.toString();
        }
    }

    public static String a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb2.append("at ");
            sb2.append(stackTraceElement);
            sb2.append('\n');
        }
        return sb2.substring(0);
    }

    public static String a(Throwable th) throws Throwable {
        StringWriter stringWriter;
        String string = th.toString();
        Closeable closeable = null;
        StringWriter stringWriter2 = null;
        try {
            try {
                StringWriter stringWriter3 = new StringWriter();
                try {
                    PrintWriter printWriter = new PrintWriter(stringWriter3);
                    u8.a(th, new x8(printWriter));
                    string = stringWriter3.toString();
                    closeable = printWriter;
                    stringWriter = stringWriter3;
                } catch (Exception e2) {
                    e = e2;
                    stringWriter2 = stringWriter3;
                    gc.b(e);
                    stringWriter = stringWriter2;
                    closeable = stringWriter2;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = stringWriter3;
                    C3139f.a(closeable);
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
            }
            C3139f.a(stringWriter);
            return string;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void a(@Nullable Throwable th, @NonNull ExceptionMessage exceptionMessage, @Nullable Context context) {
        InputStream inputStreamOpen;
        String string;
        RandomAccessFile randomAccessFile;
        int i7;
        RandomAccessFile randomAccessFile2;
        long jLongValue;
        long jLongValue2;
        BufferedReader bufferedReader;
        long jLongValue3;
        File externalStorageDirectory;
        File[] fileArrListFiles;
        String line;
        String strA;
        String absolutePath;
        Throwable cause = th;
        boolean z3 = false;
        if (cause != null) {
            String strA2 = a(th);
            if (cause instanceof StackOverflowError) {
                HashSet hashSet = new HashSet();
                for (String str : strA2.split("\n")) {
                    hashSet.add(str);
                }
                ArrayList arrayList = new ArrayList(hashSet);
                StringBuilder sb2 = new StringBuilder();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb2.append((String) it.next());
                    sb2.append("\n");
                }
                strA2 = sb2.substring(0);
            }
            exceptionMessage.f24048a = strA2.replaceAll("[\n\t]", "#");
        }
        if (exceptionMessage instanceof JavaExceptionMessage) {
            if ("Unknown".equals(exceptionMessage.f24054g)) {
                exceptionMessage.f24054g = Thread.currentThread().getName();
            }
            exceptionMessage.f24064s = Process.myTid();
        }
        if (context != null) {
            String strA3 = r7.a(context);
            if (!TextUtils.isEmpty(strA3)) {
                exceptionMessage.f24051d = strA3;
            }
        }
        exceptionMessage.f24063r = Process.myPid();
        exceptionMessage.f24061p = System.currentTimeMillis();
        b8 b8Var = b8.a.f21801a;
        b8Var.getClass();
        exceptionMessage.f24062q = SystemClock.elapsedRealtime() - b8Var.f21800c;
        exceptionMessage.f24045D = C3139f.f(context) ? "arm64" : "arm";
        exceptionMessage.f24066u = TextUtils.equals(exceptionMessage.f24065t, "1.2.18-" + b8Var.f21799b.f23872a.f22492d);
        StringBuilder sb3 = new StringBuilder();
        try {
            sb3.append("BuildConfig Version Name: " + b8Var.a() + "\n");
            sb3.append("PackageInfo CodePath: " + context.getPackageCodePath() + "\n");
            sb3.append("PackageInfo ResPath: " + context.getPackageResourcePath() + "\n");
            sb3.append("DexPath: " + a(context) + "\n");
        } catch (Exception e2) {
            gc.b(e2);
        }
        exceptionMessage.f24044C = sb3.toString();
        b8 b8Var2 = b8.a.f21801a;
        exceptionMessage.j = b8Var2.f21799b.f23872a.f22489a;
        exceptionMessage.f24065t = b8Var2.a();
        if (context != null) {
            File parentFile = context.getCacheDir().getParentFile().getParentFile().getParentFile();
            try {
                absolutePath = parentFile.getCanonicalPath();
            } catch (IOException e10) {
                gc.b(e10);
                absolutePath = parentFile.getAbsolutePath();
            }
            if (a8.f21719b.matcher(absolutePath).matches() || a8.f21720c.matcher(absolutePath).matches()) {
                absolutePath = context.getPackageName();
            } else {
                Matcher matcher = a8.f21721d.matcher(absolutePath);
                Matcher matcher2 = a8.f21722e.matcher(absolutePath);
                if (matcher.matches()) {
                    absolutePath = matcher.group(1);
                } else if (matcher2.matches()) {
                    absolutePath = matcher2.group(1);
                }
            }
            exceptionMessage.j = absolutePath;
        }
        try {
            inputStreamOpen = context.getResources().getAssets().open("apk.json");
            try {
                string = new JSONObject(i7.b(inputStreamOpen)).getString("task_id");
            } catch (IOException e11) {
                e = e11;
                try {
                    gc.b(e);
                    C3139f.a(inputStreamOpen);
                    string = "";
                } finally {
                    C3139f.a(inputStreamOpen);
                }
            } catch (JSONException e12) {
                e = e12;
                gc.b(e);
                C3139f.a(inputStreamOpen);
                string = "";
            } catch (Throwable th2) {
                e = th2;
                gc.b(e);
                C3139f.a(inputStreamOpen);
                string = "";
            }
        } catch (IOException | JSONException e13) {
            e = e13;
            inputStreamOpen = null;
        }
        exceptionMessage.f24059n = string;
        MemoryInfo memoryInfo = new MemoryInfo();
        try {
            randomAccessFile2 = new RandomAccessFile("/proc/self/status", "r");
            int iIntValue = 0;
            jLongValue = 0;
            jLongValue2 = 0;
            while (true) {
                try {
                    String line2 = randomAccessFile2.readLine();
                    if (line2 == null) {
                        break;
                    }
                    if (!TextUtils.isEmpty(line2)) {
                        if (line2.startsWith("VmSize") && line2.contains("kB")) {
                            String strA4 = r7.a(line2, "VmSize");
                            if (strA4 != null) {
                                jLongValue2 = Long.valueOf(strA4).longValue();
                            }
                        } else if (line2.startsWith("VmRSS:") && line2.contains("kB")) {
                            String strA5 = r7.a(line2, "VmRSS:");
                            if (strA5 != null) {
                                jLongValue = Long.valueOf(strA5).longValue();
                            }
                        } else if (line2.startsWith("Threads:") && (strA = r7.a(line2, "Threads:")) != null) {
                            iIntValue = Integer.valueOf(strA).intValue();
                        }
                    }
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    th = th3;
                    randomAccessFile = randomAccessFile2;
                    C3139f.a(randomAccessFile);
                    throw th;
                }
            }
            i7 = iIntValue;
        } catch (IOException unused2) {
            i7 = 0;
            randomAccessFile2 = null;
            jLongValue = 0;
            jLongValue2 = 0;
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
        }
        C3139f.a(randomAccessFile2);
        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        try {
            bufferedReader = new BufferedReader(new FileReader(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO), 8192);
        } catch (Exception unused3) {
            bufferedReader = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
        }
        do {
            try {
                line = bufferedReader.readLine();
                if (line != null) {
                }
            } catch (Exception unused4) {
            } catch (Throwable th6) {
                th = th6;
                C3139f.a(bufferedReader);
                throw th;
            }
            C3139f.a(bufferedReader);
            jLongValue3 = 0;
            break;
        } while (!line.contains("MemTotal"));
        jLongValue3 = Long.valueOf(line.split("\\s+")[1]).longValue() << 10;
        C3139f.a(bufferedReader);
        long pss = Debug.getPss();
        memoryInfo.f24072a = (int) (jLongValue3 / 1048576);
        memoryInfo.f24074c = (int) (a8.f21718a / 1048576.0d);
        memoryInfo.f24075d = (int) (jFreeMemory / 1048576);
        memoryInfo.f24076e = (int) (jLongValue2 / 1024);
        memoryInfo.f24077f = (int) (jLongValue / 1024);
        memoryInfo.f24078g = (int) (pss / 1024);
        memoryInfo.f24079h = i7;
        File file = f23906a;
        C3139f.a(file, "");
        memoryInfo.f24080i = (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) ? fileArrListFiles.length : 0;
        if (context != null) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo2);
            memoryInfo.f24073b = (int) (memoryInfo2.availMem / 1048576);
        }
        exceptionMessage.f24058m = "False";
        if (memoryInfo.f24080i > 800) {
            exceptionMessage.f24053f = exceptionMessage.a().concat("FD_OOM");
            exceptionMessage.f24058m = "True";
            File[] fileArrListFiles2 = file.listFiles();
            if (fileArrListFiles2 != null && fileArrListFiles2.length > 0) {
                for (File file2 : fileArrListFiles2) {
                    try {
                        memoryInfo.j.add(Os.readlink(file2.getPath()));
                    } catch (Exception e14) {
                        gc.b(e14);
                    }
                }
                Collections.sort(memoryInfo.j);
            }
        }
        exceptionMessage.f24057l = "False";
        if (i7 > 400) {
            exceptionMessage.f24053f = exceptionMessage.a().concat("THREAD_OOM");
            exceptionMessage.f24057l = "True";
            File[] fileArrListFiles3 = f23907b.listFiles();
            if (fileArrListFiles3 != null) {
                for (File file3 : fileArrListFiles3) {
                    ThreadInfo threadInfo = new ThreadInfo();
                    try {
                        threadInfo.f24090a = i7.b(new File(file3, "comm"));
                    } catch (IOException e15) {
                        gc.b(e15);
                    }
                    if (!TextUtils.isEmpty(threadInfo.f24090a)) {
                        String strSubstring = threadInfo.f24090a;
                        C3139f.a(strSubstring, "");
                        if (strSubstring.endsWith("\n")) {
                            strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf("\n"));
                        }
                        threadInfo.f24090a = strSubstring;
                        memoryInfo.f24082m.add(threadInfo);
                    }
                }
            }
            Collections.sort(memoryInfo.f24082m, new y8());
        }
        exceptionMessage.f24049b = memoryInfo.toJson().toString();
        DiskInfo diskInfo = new DiskInfo();
        try {
            diskInfo.f24038a = a(i7.a(Environment.getDataDirectory().getPath()));
            if ("mounted".equals(Environment.getExternalStorageState()) && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
                String path = externalStorageDirectory.getPath();
                diskInfo.f24040c = a(TextUtils.isEmpty(path) ? 0L : i7.a(new File(path)));
            }
        } catch (Exception e16) {
            gc.b(e16);
        }
        exceptionMessage.f24050c = diskInfo.toJson().toString();
        if (exceptionMessage instanceof NativeExceptionMessage) {
            if (memoryInfo.f24078g * 2 > memoryInfo.f24072a || (!C3139f.f(ServiceManager.getContext()) && memoryInfo.f24076e > 3686.4d)) {
                exceptionMessage.f24053f = exceptionMessage.a().concat("HEAP_OOM");
                return;
            }
            return;
        }
        if (exceptionMessage instanceof JavaExceptionMessage) {
            if (cause != null) {
                while (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                z3 = cause instanceof OutOfMemoryError;
            }
            if (z3 && exceptionMessage.f24053f.equals(exceptionMessage.a().concat(CodePackage.COMMON))) {
                exceptionMessage.f24053f = exceptionMessage.a().concat("HEAP_OOM");
            }
        }
    }

    public static void a(File file, CharSequence charSequence, Charset charset, boolean z3) {
        FileOutputStream fileOutputStream = null;
        String string = charSequence == null ? null : charSequence.toString();
        try {
            try {
                h7.d(file);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z3);
                try {
                    i7.a(string, fileOutputStream2, charset);
                    try {
                        fileOutputStream2.getFD().sync();
                    } catch (IOException e2) {
                        gc.b(e2);
                    }
                    C3139f.a(fileOutputStream2);
                } catch (Exception e10) {
                    e = e10;
                    fileOutputStream = fileOutputStream2;
                    gc.b(e);
                    C3139f.a(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    C3139f.a(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
