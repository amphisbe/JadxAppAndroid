package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class kn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Map<Integer, h2> f22546a = new HashMap();

    public static boolean b(@Nullable h2 h2Var) {
        return (h2Var == null || h2Var.f22231b == null || !jn.b(h2Var.f22230a)) ? false : true;
    }

    @Nullable
    public h2 a(int i7) {
        if (this.f22546a.containsKey(Integer.valueOf(i7))) {
            return this.f22546a.get(Integer.valueOf(i7));
        }
        return null;
    }

    public final boolean a(@NonNull h2 h2Var, @NonNull h2 h2Var2) {
        i2 i2Var = h2Var.f22231b;
        if (i2Var == null) {
            return false;
        }
        i2 i2Var2 = h2Var2.f22231b;
        int i7 = i2Var2.f22328a;
        if (i7 == 1) {
            return i2Var2.f22329b == i2Var.f22329b;
        }
        if (i7 == 2) {
            return i2Var2.f22330c == i2Var.f22330c;
        }
        if (i7 == 3) {
            return i2Var2.f22331d == i2Var.f22331d;
        }
        if (i7 != 4) {
            return false;
        }
        return TextUtils.equals(i2Var2.f22332e, i2Var.f22332e);
    }

    public final boolean b(@NonNull h2 h2Var, @NonNull h2 h2Var2, int i7) {
        String str;
        String str2;
        i2 i2Var = h2Var.f22231b;
        if (i2Var == null) {
            return false;
        }
        i2 i2Var2 = h2Var2.f22231b;
        int i9 = i2Var2.f22328a;
        if (i9 != 1) {
            return i9 != 2 ? i9 != 3 ? i9 == 4 && (str = i2Var2.f22332e) != null && (str2 = i2Var.f22332e) != null && str.compareTo(str2) <= i7 : i2Var2.f22331d - i2Var.f22331d <= ((double) i7) : i2Var2.f22330c - i2Var.f22330c <= ((long) i7);
        }
        gc.c("ADBrowserLogger", "bool 类型无法做小于或小于等于的比较，variable: " + u8.a(h2Var2) + " datum:" + i7);
        return false;
    }

    public boolean a(@NonNull Map<Integer, h2> map, int i7, boolean z3, @NonNull f1 f1Var) {
        boolean zA;
        boolean zA2;
        h2 h2Var = f1Var.f22049c;
        if (!b(h2Var) || !map.containsKey(Integer.valueOf(h2Var.f22230a))) {
            return false;
        }
        h2 h2Var2 = map.get(Integer.valueOf(h2Var.f22230a));
        boolean zContainsKey = map.containsKey(Integer.valueOf(h2Var.f22230a)) & z3;
        switch (f1Var.f22048b) {
            case 1:
                if (i7 == 2 || i7 == 3) {
                    zA = a(h2Var2, h2Var);
                } else {
                    zA2 = a(h2Var2, h2Var);
                }
                break;
            case 2:
                if (i7 == 2 || i7 == 3) {
                    zA = !a(h2Var2, h2Var);
                } else {
                    zA2 = !a(h2Var2, h2Var);
                }
                break;
            case 3:
                if (i7 == 2 || i7 == 3) {
                    zA = b(h2Var2, h2Var, -1);
                } else {
                    zA2 = b(h2Var2, h2Var, -1);
                }
                break;
            case 4:
                if (i7 == 2 || i7 == 3) {
                    zA = a(h2Var2, h2Var, 1);
                } else {
                    zA2 = a(h2Var2, h2Var, 1);
                }
                break;
            case 5:
                if (i7 == 2 || i7 == 3) {
                    zA = b(h2Var2, h2Var, 0);
                } else {
                    zA2 = b(h2Var2, h2Var, 0);
                }
                break;
            case 6:
                if (i7 == 2 || i7 == 3) {
                    zA = a(h2Var2, h2Var, 0);
                } else {
                    zA2 = a(h2Var2, h2Var, 0);
                }
                break;
        }
        return false;
    }

    public kn a(@Nullable h2[] h2VarArr) {
        this.f22546a.clear();
        if (h2VarArr != null) {
            for (h2 h2Var : h2VarArr) {
                if (b(h2Var)) {
                    a(h2Var);
                }
            }
        }
        return this;
    }

    public final boolean a(@NonNull h2 h2Var, @NonNull h2 h2Var2, int i7) {
        String str;
        String str2;
        i2 i2Var = h2Var.f22231b;
        if (i2Var == null) {
            return false;
        }
        i2 i2Var2 = h2Var2.f22231b;
        int i9 = i2Var2.f22328a;
        if (i9 != 1) {
            return i9 != 2 ? i9 != 3 ? i9 == 4 && (str = i2Var2.f22332e) != null && (str2 = i2Var.f22332e) != null && str.compareTo(str2) >= i7 : i2Var2.f22331d - i2Var.f22331d >= ((double) i7) : i2Var2.f22330c - i2Var.f22330c >= ((long) i7);
        }
        gc.c("ADBrowserLogger", "bool 类型无法做大于或大于等于的比较，variable: " + u8.a(h2Var2) + " datum:" + i7);
        return false;
    }

    public final void a(@Nullable h2 h2Var) {
        h2 h2Var2;
        h2 h2Var3;
        if (b(h2Var)) {
            i2 i2Var = h2Var.f22231b;
            int i7 = i2Var.f22328a;
            if (i7 != 1) {
                if (i7 == 2) {
                    int i9 = h2Var.f22230a;
                    long j = i2Var.f22330c;
                    h2Var3 = new h2();
                    h2Var3.f22230a = i9;
                    i2 i2Var2 = new i2();
                    h2Var3.f22231b = i2Var2;
                    i2Var2.f22328a = 2;
                    i2Var2.f22330c = j;
                } else if (i7 == 3) {
                    int i10 = h2Var.f22230a;
                    double d9 = i2Var.f22331d;
                    h2Var3 = new h2();
                    h2Var3.f22230a = i10;
                    i2 i2Var3 = new i2();
                    h2Var3.f22231b = i2Var3;
                    i2Var3.f22328a = 3;
                    i2Var3.f22331d = d9;
                } else if (i7 != 4) {
                    gc.f("ADBrowserLogger", "putCopyValue 不支持的变量类型：" + h2Var.f22231b.f22328a);
                    h2Var2 = null;
                } else {
                    int i11 = h2Var.f22230a;
                    String str = i2Var.f22332e;
                    h2Var2 = new h2();
                    h2Var2.f22230a = i11;
                    i2 i2Var4 = new i2();
                    h2Var2.f22231b = i2Var4;
                    i2Var4.f22328a = 4;
                    i2Var4.f22332e = str;
                }
                h2Var2 = h2Var3;
            } else {
                int i12 = h2Var.f22230a;
                boolean z3 = i2Var.f22329b;
                h2Var2 = new h2();
                h2Var2.f22230a = i12;
                i2 i2Var5 = new i2();
                h2Var2.f22231b = i2Var5;
                i2Var5.f22328a = 1;
                i2Var5.f22329b = z3;
            }
        } else {
            h2Var2 = null;
        }
        if (h2Var2 != null) {
            this.f22546a.put(Integer.valueOf(h2Var2.f22230a), h2Var2);
        }
    }
}
