package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.model.message.JavaExceptionMessage;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class q8 extends o8 {
    @Override // com.kwai.network.a.o8
    public ExceptionMessage a(@NonNull File file, File file2, File file3, String str) throws Throwable {
        String strG;
        Exception e2;
        JavaExceptionMessage javaExceptionMessage;
        p8 p8Var;
        try {
            strG = h7.g(file);
        } catch (Exception e10) {
            this.f22905b += e10 + "\n";
            strG = null;
        }
        if (strG != null) {
            try {
                javaExceptionMessage = new JavaExceptionMessage();
            } catch (Exception e11) {
                e2 = e11;
                javaExceptionMessage = null;
            }
            try {
                javaExceptionMessage.parseJson(new JSONObject(strG));
            } catch (Exception e12) {
                e2 = e12;
                this.f22905b += e2 + "\n";
            }
        } else {
            javaExceptionMessage = null;
        }
        if (javaExceptionMessage == null) {
            javaExceptionMessage = new JavaExceptionMessage();
            if (!TextUtils.isEmpty(strG)) {
                javaExceptionMessage.f24048a = strG;
            }
        }
        try {
            javaExceptionMessage.f24056i = z8.b(file.getName());
            p8Var = this.f22904a;
            javaExceptionMessage.toString();
        } catch (Throwable th) {
            this.f22905b += th + "\n";
            gc.b(th);
        }
        if (((n8) p8Var) == null) {
            throw null;
        }
        a(new File(str + ".jtrace"), javaExceptionMessage);
        b(file3, javaExceptionMessage);
        z8.a(file, javaExceptionMessage.toString());
        z8.a(file3, file);
        file.renameTo(file3);
        javaExceptionMessage.f24046E = h7.g(new File(str + ".minfo"));
        if (!TextUtils.isEmpty(this.f22905b)) {
            javaExceptionMessage.f24060o += this.f22905b;
        }
        return javaExceptionMessage;
    }
}
