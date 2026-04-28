package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class sn implements zk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ul f23270a;

    public sn(@NonNull ul ulVar) {
        this.f23270a = ulVar;
    }

    @Override // com.kwai.network.a.zk
    @NonNull
    public String a(@NonNull String str) {
        String strA;
        if (str == null ? false : Pattern.compile("^[+-]?[0-9]+$").matcher(str).find()) {
            hn hnVar = this.f23270a.f23425i;
            if (hnVar != null) {
                try {
                    strA = hnVar.a(Integer.parseInt(str));
                } catch (NumberFormatException unused) {
                    gc.c("ADBrowserLogger", "FunctionDataBindingServ dataHolder parseInt 解析失败 dataHolder：" + str);
                    strA = null;
                }
            } else {
                gc.a("ADBrowserLogger", "FunctionDataBindingServ解析失败，functionOperator 为空");
            }
            strA = null;
        } else {
            strA = null;
        }
        return strA == null ? "" : strA;
    }
}
