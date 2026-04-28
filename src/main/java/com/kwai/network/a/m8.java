package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.a.b8;
import com.kwai.network.library.crash.model.message.AnrExceptionMessage;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class m8 extends o8 {
    public final String a(String str) throws Throwable {
        File file = new File(AbstractC3879d.m(str, ".anr"));
        String strG = "";
        if (file.exists()) {
            try {
                strG = h7.g(file);
            } catch (IOException e2) {
                this.f22905b += e2 + "\n";
            }
            h7.b(file);
        }
        return strG;
    }

    public final void a(AnrExceptionMessage anrExceptionMessage, File file) throws Throwable {
        StringBuilder sb2;
        StringBuilder sb3;
        String strB = z8.b(file.getName());
        anrExceptionMessage.f24056i = strB;
        if (strB.contains("-")) {
            Integer.parseInt(strB.substring(strB.lastIndexOf(45)));
        }
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                boolean z3 = false;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!z3 && line.startsWith("\"main\" prio")) {
                            sb5.append(line);
                            sb5.append('\n');
                            String[] strArrSplit = line.split("\\s+");
                            anrExceptionMessage.f24034J = strArrSplit[strArrSplit.length - 1];
                            z3 = true;
                        } else if (!z3) {
                            continue;
                        } else {
                            if (line.length() == 0) {
                                break;
                            }
                            if (line.startsWith("  |")) {
                                sb5.append(line);
                                sb3 = sb5;
                            } else {
                                sb4.append(line);
                                sb3 = sb4;
                            }
                            sb3.append('\n');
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
                    } catch (IOException e10) {
                        e = e10;
                        bufferedReader = bufferedReader2;
                        sb2 = new StringBuilder();
                        sb2.append(this.f22905b);
                        sb2.append(e);
                        sb2.append("\n");
                        this.f22905b = sb2.toString();
                        C3139f.a(bufferedReader);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C3139f.a(bufferedReader);
                        throw th;
                    }
                }
                C3139f.a(bufferedReader2);
            } catch (FileNotFoundException e11) {
                e = e11;
            } catch (IOException e12) {
                e = e12;
            }
            if (sb4.length() > 1) {
                anrExceptionMessage.f24048a = sb4.substring(0, sb4.length() - 1);
            }
            if (!TextUtils.isEmpty(anrExceptionMessage.f24048a)) {
                String str = anrExceptionMessage.f24048a;
                String[] strArrB = b8.a.f21801a.f21798a.b();
                int length = strArrB.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        anrExceptionMessage.f24047F = 2;
                        break;
                    }
                    String str2 = strArrB[i7];
                    if (str.contains(str2)) {
                        gc.a("AnrReporter", " tag=" + str2);
                        anrExceptionMessage.f24047F = 1;
                        break;
                    }
                    i7++;
                }
            } else {
                anrExceptionMessage.f24047F = 0;
            }
            gc.a("AnrReporter", " message.mCrashSource=" + anrExceptionMessage.f24047F + "message.mCrashDetail = " + anrExceptionMessage.f24048a);
            if (sb5.length() > 1) {
                anrExceptionMessage.f24033I = sb5.substring(0, sb5.length() - 1);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.kwai.network.a.o8
    public ExceptionMessage a(@NonNull File file, File file2, File file3, String str) throws Throwable {
        String strG;
        p8 p8Var;
        gc.a("AnrReporter", "AnrReporter parseExceptionInfo basePath=" + str);
        try {
            strG = h7.g(file2);
        } catch (IOException e2) {
            this.f22905b += e2 + "\n";
            strG = null;
        }
        AnrExceptionMessage anrExceptionMessage = new AnrExceptionMessage();
        if (strG != null) {
            try {
                anrExceptionMessage.parseJson(new JSONObject(strG));
            } catch (Exception e10) {
                this.f22905b += e10 + "\n";
            }
        }
        h7.b(file2);
        try {
            anrExceptionMessage.f24032G = a(str);
            a(anrExceptionMessage, file);
            b(file3, anrExceptionMessage);
            z8.a(file, anrExceptionMessage.toString(), Charset.defaultCharset(), true);
            z8.a(file3, file);
            file.renameTo(file3);
            p8Var = this.f22904a;
            anrExceptionMessage.toString();
        } catch (Exception e11) {
            gc.b(e11);
            this.f22905b += e11 + "\n";
        }
        if (((n8) p8Var) == null) {
            throw null;
        }
        anrExceptionMessage.f24046E = h7.g(new File(str + ".minfo"));
        if (!TextUtils.isEmpty(this.f22905b)) {
            anrExceptionMessage.f24060o += this.f22905b;
        }
        return anrExceptionMessage;
    }
}
