package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.y7;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.model.message.MemoryInfo;
import com.kwai.network.library.crash.model.message.ThreadInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p8 f22904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22905b = "";

    public class a implements FileFilter {
        public a(o8 o8Var) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().endsWith(".dump");
        }
    }

    public abstract ExceptionMessage a(@NonNull File file, File file2, File file3, String str);

    @SuppressLint({"CheckResult"})
    public void a(File file) {
        gc.a("AdExceptionCollector", "reportException dir =" + file);
        File[] fileArrListFiles = file.listFiles(new a(this));
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                a(file2, (CountDownLatch) null);
            }
        }
    }

    public void b(File file, ExceptionMessage exceptionMessage) {
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuilder sb4;
        StringBuilder sb5;
        StringBuilder sb6;
        StringBuilder sb7;
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                boolean z3 = false;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            C3139f.a(bufferedReader2);
                            return;
                        }
                        if (!z3 && line.contains("JNI DETECTED ERROR IN APPLICATION")) {
                            exceptionMessage.f24068w = line.substring(line.indexOf("JNI DETECTED ERROR IN APPLICATION"));
                            z3 = true;
                        } else if (line.contains("Waiting for a blocking GC ") || line.contains("WaitForGcToComplete")) {
                            if (TextUtils.isEmpty(exceptionMessage.f24069x)) {
                                sb3 = new StringBuilder();
                                sb3.append(line);
                            } else {
                                sb3 = new StringBuilder();
                                sb3.append(exceptionMessage.f24069x);
                                sb3.append(line);
                            }
                            sb3.append("\n");
                            exceptionMessage.f24069x = sb3.toString();
                        } else if (line.contains("dvm_lock_sample")) {
                            if (TextUtils.isEmpty(exceptionMessage.f24070y)) {
                                sb4 = new StringBuilder();
                                sb4.append(line);
                            } else {
                                sb4 = new StringBuilder();
                                sb4.append(exceptionMessage.f24070y);
                                sb4.append(line);
                            }
                            sb4.append("\n");
                            exceptionMessage.f24070y = sb4.toString();
                        } else if (line.contains("Long monitor")) {
                            if (TextUtils.isEmpty(exceptionMessage.f24071z)) {
                                sb5 = new StringBuilder();
                                sb5.append(line);
                            } else {
                                sb5 = new StringBuilder();
                                sb5.append(exceptionMessage.f24071z);
                                sb5.append(line);
                            }
                            sb5.append("\n");
                            exceptionMessage.f24071z = sb5.toString();
                        } else if (line.contains("Slow Looper")) {
                            if (TextUtils.isEmpty(exceptionMessage.f24042A)) {
                                sb6 = new StringBuilder();
                                sb6.append(line);
                            } else {
                                sb6 = new StringBuilder();
                                sb6.append(exceptionMessage.f24042A);
                                sb6.append(line);
                            }
                            sb6.append("\n");
                            exceptionMessage.f24042A = sb6.toString();
                        } else if (line.contains("Slow Operation")) {
                            if (TextUtils.isEmpty(exceptionMessage.f24043B)) {
                                sb7 = new StringBuilder();
                                sb7.append(line);
                            } else {
                                sb7 = new StringBuilder();
                                sb7.append(exceptionMessage.f24043B);
                                sb7.append(line);
                            }
                            sb7.append("\n");
                            exceptionMessage.f24043B = sb7.toString();
                        }
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        sb2 = new StringBuilder();
                        sb2.append(this.f22905b);
                        sb2.append(e);
                        sb2.append("\n");
                        this.f22905b = sb2.toString();
                        C3139f.a(bufferedReader);
                        return;
                    } catch (IOException e10) {
                        e = e10;
                        bufferedReader = bufferedReader2;
                        sb2 = new StringBuilder();
                        sb2.append(this.f22905b);
                        sb2.append(e);
                        sb2.append("\n");
                        this.f22905b = sb2.toString();
                        C3139f.a(bufferedReader);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C3139f.a(bufferedReader);
                        throw th;
                    }
                }
            } catch (FileNotFoundException e11) {
                e = e11;
            } catch (IOException e12) {
                e = e12;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void a(File file, ExceptionMessage exceptionMessage) throws Throwable {
        BufferedReader bufferedReader;
        ThreadInfo threadInfo;
        String line;
        String str;
        try {
            MemoryInfo memoryInfo = new MemoryInfo(exceptionMessage.f24049b);
            ArrayList arrayList = new ArrayList();
            BufferedReader bufferedReader2 = null;
            BufferedReader bufferedReader3 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    try {
                        threadInfo = new ThreadInfo();
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader3 = bufferedReader;
                        gc.b(e);
                        C3139f.a(bufferedReader3);
                        bufferedReader2 = bufferedReader3;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        C3139f.a(bufferedReader2);
                        throw th;
                    }
                } catch (IOException e10) {
                    e = e10;
                }
                while (true) {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.isEmpty()) {
                        arrayList.add(threadInfo);
                        threadInfo = new ThreadInfo();
                    } else if (line.startsWith("at ") || line.startsWith("(no ")) {
                        if (threadInfo.f24091b == null) {
                            str = line;
                        } else {
                            str = threadInfo.f24091b + line;
                        }
                        threadInfo.f24091b = str;
                        threadInfo.f24091b += "#";
                    } else {
                        threadInfo.f24090a = line;
                    }
                }
                memoryInfo.k = arrayList;
                exceptionMessage.f24049b = memoryInfo.toJson().toString();
                C3139f.a(bufferedReader);
                bufferedReader2 = line;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            gc.b(e11);
        }
    }

    public void a(File file, @Nullable CountDownLatch countDownLatch) {
        File[] fileArr;
        int i7;
        String strB = z8.b(file.getPath());
        File file2 = new File(AbstractC3879d.m(strB, ".msg"));
        File file3 = new File(AbstractC3879d.m(strB, ".log"));
        File file4 = new File(AbstractC3879d.m(strB, ".blog"));
        File file5 = new File(AbstractC3879d.m(strB, ".jtrace"));
        File file6 = new File(AbstractC3879d.m(strB, ".minfo"));
        ArrayList arrayList = new ArrayList();
        try {
            try {
                ExceptionMessage exceptionMessageA = a(file, file2, file3, strB);
                if (exceptionMessageA == null) {
                    try {
                        h7.a(file.getPath());
                        h7.a(file3.getPath());
                        h7.a(file4.getPath());
                        h7.a(file2.getPath());
                        h7.a(file5.getPath());
                        h7.a(file6.getPath());
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            h7.a(((File) it.next()).getPath());
                        }
                        z8.a(g8.j);
                        return;
                    } catch (Throwable th) {
                        gc.b(th);
                        return;
                    }
                }
                gc.a("AdExceptionCollector", "message.mCrashSource=" + exceptionMessageA.f24047F);
                if (exceptionMessageA.f24047F == 2) {
                    try {
                        h7.a(file.getPath());
                        h7.a(file3.getPath());
                        h7.a(file4.getPath());
                        h7.a(file2.getPath());
                        h7.a(file5.getPath());
                        h7.a(file6.getPath());
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            h7.a(((File) it2.next()).getPath());
                        }
                        z8.a(g8.j);
                        return;
                    } catch (Throwable th2) {
                        gc.b(th2);
                        return;
                    }
                }
                ((y7.a) this.f22904a).a(exceptionMessageA, countDownLatch);
                if (this instanceof q8) {
                    gc.a("AdExceptionCollector", " java crash 不上传文件");
                    try {
                        h7.a(file.getPath());
                        h7.a(file3.getPath());
                        h7.a(file4.getPath());
                        h7.a(file2.getPath());
                        h7.a(file5.getPath());
                        h7.a(file6.getPath());
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            h7.a(((File) it3.next()).getPath());
                        }
                        z8.a(g8.j);
                        return;
                    } catch (Throwable th3) {
                        gc.b(th3);
                        return;
                    }
                }
                z8.d(file4);
                ArrayList arrayList2 = new ArrayList();
                Collections.addAll(arrayList2, file3, file4);
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    if (!((File) it4.next()).exists()) {
                        it4.remove();
                    }
                }
                File file7 = new File(file.getParentFile().getParent(), "custom");
                if (file7.exists()) {
                    File[] fileArrListFiles = file7.listFiles();
                    int i9 = 0;
                    for (int length = fileArrListFiles.length; i9 < length; length = i7) {
                        File file8 = fileArrListFiles[i9];
                        if (file8.isDirectory()) {
                            fileArr = fileArrListFiles;
                            i7 = length;
                        } else {
                            fileArr = fileArrListFiles;
                            if (file8.getName().startsWith(exceptionMessageA.f24056i)) {
                                i7 = length;
                            } else {
                                String name = file8.getName();
                                String strSubstring = exceptionMessageA.f24056i;
                                if (strSubstring == null || !strSubstring.contains("-")) {
                                    i7 = length;
                                } else {
                                    i7 = length;
                                    strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(45));
                                }
                                if (name.startsWith(strSubstring)) {
                                }
                            }
                            arrayList.add(file8);
                        }
                        i9++;
                        fileArrListFiles = fileArr;
                    }
                    arrayList2.addAll(arrayList);
                }
                a(exceptionMessageA, arrayList2, countDownLatch);
                h7.a(file.getPath());
                h7.a(file3.getPath());
                h7.a(file4.getPath());
                h7.a(file2.getPath());
                h7.a(file5.getPath());
                h7.a(file6.getPath());
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    h7.a(((File) it5.next()).getPath());
                }
                z8.a(g8.j);
            } catch (Throwable th4) {
                try {
                    gc.b(th4);
                    p8 p8Var = this.f22904a;
                    z8.a(th4);
                    if (((n8) p8Var) == null) {
                        throw null;
                    }
                    h7.a(file.getPath());
                    h7.a(file3.getPath());
                    h7.a(file4.getPath());
                    h7.a(file2.getPath());
                    h7.a(file5.getPath());
                    h7.a(file6.getPath());
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        h7.a(((File) it6.next()).getPath());
                    }
                    z8.a(g8.j);
                } catch (Throwable th5) {
                    try {
                        h7.a(file.getPath());
                        h7.a(file3.getPath());
                        h7.a(file4.getPath());
                        h7.a(file2.getPath());
                        h7.a(file5.getPath());
                        h7.a(file6.getPath());
                        Iterator it7 = arrayList.iterator();
                        while (it7.hasNext()) {
                            h7.a(((File) it7.next()).getPath());
                        }
                        z8.a(g8.j);
                        throw th5;
                    } catch (Throwable th6) {
                        gc.b(th6);
                        throw th5;
                    }
                }
            }
        } catch (Throwable th7) {
            gc.b(th7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.kwai.network.library.crash.model.message.ExceptionMessage r10, @androidx.annotation.NonNull java.util.List<java.io.File> r11, @androidx.annotation.Nullable java.util.concurrent.CountDownLatch r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.o8.a(com.kwai.network.library.crash.model.message.ExceptionMessage, java.util.List, java.util.concurrent.CountDownLatch):void");
    }
}
