package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class xn implements zk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ul f23715a;

    public xn(@NonNull ul ulVar) {
        this.f23715a = ulVar;
    }

    @Override // com.kwai.network.a.zk
    @NonNull
    public String a(@NonNull String str) {
        String strValueOf;
        String str2 = null;
        if (str == null ? false : Pattern.compile("^[+-]?[0-9]+$").matcher(str).find()) {
            try {
                h2 h2VarA = this.f23715a.f23423g.a(Integer.parseInt(str));
                if (!kn.b(h2VarA)) {
                    gc.a("ADBrowserLogger", "变量转换字符串为空，交给其他定义的变量替换");
                } else if (kn.b(h2VarA)) {
                    i2 i2Var = h2VarA.f22231b;
                    int i7 = i2Var.f22328a;
                    if (i7 == 1) {
                        strValueOf = String.valueOf(i2Var.f22329b);
                    } else if (i7 == 2) {
                        strValueOf = String.valueOf(i2Var.f22330c);
                    } else if (i7 == 3) {
                        strValueOf = String.valueOf(i2Var.f22331d);
                    } else if (i7 == 4) {
                        strValueOf = i2Var.f22332e;
                    }
                    str2 = strValueOf;
                }
            } catch (NumberFormatException unused) {
                gc.c("ADBrowserLogger", "VariableDataBindingServ dataHolder parseInt 解析失败 dataHolder：" + str);
            }
        }
        return str2 == null ? "" : str2;
    }
}
