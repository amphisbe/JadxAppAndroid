package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.model.message.MemoryInfo;
import com.kwai.network.library.crash.model.message.NativeExceptionMessage;
import com.kwai.network.library.crash.model.message.ThreadInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class r8 extends o8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f23180c = Pattern.compile("(.*)\\s\\(tid=(\\d+), index=(\\d+)*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f23181d = Pattern.compile("\\sd+\\spc");

    @Override // com.kwai.network.a.o8
    public ExceptionMessage a(@NonNull File file, File file2, File file3, String str) throws Throwable {
        String strG;
        p8 p8Var;
        File file4 = new File(AbstractC3879d.m(str, ".jtrace"));
        try {
            strG = h7.g(file2);
        } catch (IOException e2) {
            this.f22905b += e2 + "\n";
            strG = null;
        }
        NativeExceptionMessage nativeExceptionMessage = new NativeExceptionMessage();
        if (strG != null) {
            try {
                nativeExceptionMessage.parseJson(new JSONObject(strG));
            } catch (Exception e10) {
                this.f22905b += e10 + "\n";
            }
        }
        h7.b(file2);
        try {
            a(nativeExceptionMessage, file);
            b(file3, nativeExceptionMessage);
            a(file4, nativeExceptionMessage);
            c(new File(str + ".ntrace"), nativeExceptionMessage);
            z8.a(file, nativeExceptionMessage.toString(), Charset.defaultCharset(), true);
            z8.a(file3, file);
            file.renameTo(file3);
            p8Var = this.f22904a;
            nativeExceptionMessage.toString();
        } catch (Exception e11) {
            gc.b(e11);
            this.f22905b += e11 + "\n";
        }
        if (((n8) p8Var) == null) {
            throw null;
        }
        nativeExceptionMessage.f24046E = h7.g(new File(str + ".minfo"));
        if (!TextUtils.isEmpty(this.f22905b)) {
            nativeExceptionMessage.f24060o += this.f22905b;
        }
        return nativeExceptionMessage;
    }

    public void c(File file, ExceptionMessage exceptionMessage) {
        try {
            MemoryInfo memoryInfo = new MemoryInfo(exceptionMessage.f24049b);
            ArrayList arrayList = new ArrayList();
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    ThreadInfo threadInfo = new ThreadInfo();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.isEmpty()) {
                            arrayList.add(threadInfo);
                            threadInfo = new ThreadInfo();
                        } else if (f23181d.matcher(line).matches()) {
                            if (threadInfo.f24091b != null) {
                                line = threadInfo.f24091b + line;
                            }
                            threadInfo.f24091b = line;
                            threadInfo.f24091b += "\n";
                        } else {
                            Matcher matcher = f23180c.matcher(line);
                            if (matcher.lookingAt()) {
                                threadInfo.f24090a = matcher.group(1);
                                threadInfo.f24092c = Integer.parseInt(matcher.group(2));
                                threadInfo.f24093d = Integer.parseInt(matcher.group(3));
                            }
                        }
                    }
                    memoryInfo.f24081l = arrayList;
                    exceptionMessage.f24049b = memoryInfo.toJson().toString();
                } catch (IOException e2) {
                    gc.b(e2);
                }
                C3139f.a(bufferedReader);
            } catch (Throwable th) {
                C3139f.a(bufferedReader);
                throw th;
            }
        } catch (Exception e10) {
            gc.b(e10);
        }
    }

    public final void a(NativeExceptionMessage nativeExceptionMessage, File file) {
        nativeExceptionMessage.f24056i = z8.b(file.getName());
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        boolean z3 = false;
        boolean z7 = false;
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (z3 && line.startsWith("backtrace:")) {
                        z3 = false;
                        z7 = true;
                    } else if (z7) {
                        if (!line.startsWith("###### ending of java stack trace ######")) {
                            sb2.append(line);
                            sb2.append('\n');
                        }
                    } else if (z3) {
                        a(nativeExceptionMessage, line, sb3);
                    } else if (line.startsWith("*** ***")) {
                        z3 = true;
                    }
                } catch (IOException e2) {
                    this.f22905b += e2 + "\n";
                }
            } finally {
                C3139f.a(bufferedReader);
            }
        }
        if (sb2.length() > 1) {
            nativeExceptionMessage.f24048a = sb2.substring(0, sb2.length() - 1);
        }
        if (sb3.length() > 1) {
            nativeExceptionMessage.f24084I = sb3.substring(0, sb3.length() - 1);
        }
    }

    public final void a(NativeExceptionMessage nativeExceptionMessage, String str, StringBuilder sb2) {
        if (str.startsWith("Build fingerprint: ")) {
            nativeExceptionMessage.f24083G = str.substring(19);
            return;
        }
        if (str.startsWith("Revision: ")) {
            nativeExceptionMessage.H = str.substring(10);
            return;
        }
        if (str.startsWith("ABI: ")) {
            nativeExceptionMessage.f24045D = str.substring(5);
            return;
        }
        if (str.startsWith("Current UTC: ")) {
            nativeExceptionMessage.f24061p = Long.parseLong(str.substring(13));
            return;
        }
        if (str.startsWith("Abort message: ")) {
            nativeExceptionMessage.f24089N = str.substring(15);
            return;
        }
        if (str.startsWith("    r") || str.startsWith("    ip") || str.startsWith("    x") || str.startsWith("    sp")) {
            sb2.append(str);
            sb2.append('\n');
            return;
        }
        if (!str.startsWith("pid: ")) {
            if (str.startsWith("signal ")) {
                String[] strArrSplit = str.split("\\s+");
                if (strArrSplit.length >= 9) {
                    nativeExceptionMessage.f24085J = z8.a(strArrSplit[2]);
                    nativeExceptionMessage.f24086K = z8.a(strArrSplit[5]);
                    nativeExceptionMessage.f24088M = strArrSplit[strArrSplit.length - 1];
                    nativeExceptionMessage.f24087L = "--------".equals(strArrSplit[strArrSplit.length + (-1)]) ? "True" : "False";
                    return;
                }
                return;
            }
            return;
        }
        String[] strArrSplit2 = str.split("\\s+");
        if (strArrSplit2.length < 9) {
            return;
        }
        int i7 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < strArrSplit2.length; i11++) {
            if ("name:".equals(strArrSplit2[i11])) {
                i7 = i11;
            } else if (">>>".equals(strArrSplit2[i11])) {
                i9 = i11;
            } else if ("<<<".equals(strArrSplit2[i11])) {
                i10 = i11;
            }
        }
        StringBuilder sb3 = new StringBuilder();
        int i12 = i7 + 1;
        String str2 = strArrSplit2[i12];
        while (true) {
            sb3.append(str2);
            i12++;
            if (i12 >= i9) {
                break;
            }
            sb3.append(" ");
            str2 = strArrSplit2[i12];
        }
        nativeExceptionMessage.f24054g = sb3.toString();
        sb3.setLength(0);
        int i13 = i9 + 1;
        String str3 = strArrSplit2[i13];
        while (true) {
            sb3.append(str3);
            i13++;
            if (i13 >= i10) {
                nativeExceptionMessage.f24051d = sb3.toString();
                return;
            } else {
                sb3.append(" ");
                str3 = strArrSplit2[i13];
            }
        }
    }
}
