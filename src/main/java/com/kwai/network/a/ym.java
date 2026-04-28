package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ym {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Map<String, String> f23853a = new HashMap();

    public boolean a(@NonNull Map<String, String> map, int i7, boolean z3, @NonNull f1 f1Var) {
        boolean zA;
        boolean zA2;
        u0 u0Var = f1Var.f22047a;
        if (u0Var == null) {
            return false;
        }
        boolean zContainsKey = z3 & map.containsKey(u0Var.f23357a);
        switch (f1Var.f22048b) {
            case 1:
                if (i7 == 2 || i7 == 3) {
                    zA = a(map, u0Var);
                    return zContainsKey & zA;
                }
                zA2 = a(map, u0Var);
                return zContainsKey | zA2;
            case 2:
                if (i7 == 2 || i7 == 3) {
                    zA = !a(map, u0Var);
                    return zContainsKey & zA;
                }
                zA2 = !a(map, u0Var);
                return zContainsKey | zA2;
            case 3:
                if (i7 == 2 || i7 == 3) {
                    zA = b(map, u0Var, -1);
                    return zContainsKey & zA;
                }
                zA2 = b(map, u0Var, -1);
                return zContainsKey | zA2;
            case 4:
                if (i7 == 2 || i7 == 3) {
                    zA = a(map, u0Var, 1);
                    return zContainsKey & zA;
                }
                zA2 = a(map, u0Var, 1);
                return zContainsKey | zA2;
            case 5:
                if (i7 == 2 || i7 == 3) {
                    zA = b(map, u0Var, 0);
                    return zContainsKey & zA;
                }
                zA2 = b(map, u0Var, 0);
                return zContainsKey | zA2;
            case 6:
                if (i7 == 2 || i7 == 3) {
                    zA = a(map, u0Var, 0);
                    return zContainsKey & zA;
                }
                zA2 = a(map, u0Var, 0);
                return zContainsKey | zA2;
            default:
                return zContainsKey;
        }
    }

    public final boolean b(Map<String, String> map, u0 u0Var, int i7) {
        return u0Var.f23358b.compareTo(map.get(u0Var.f23357a)) <= i7;
    }

    public final boolean a(Map<String, String> map, u0 u0Var) {
        return TextUtils.equals(u0Var.f23358b, map.get(u0Var.f23357a));
    }

    public final boolean a(Map<String, String> map, u0 u0Var, int i7) {
        return u0Var.f23358b.compareTo(map.get(u0Var.f23357a)) >= i7;
    }

    public ym a(@Nullable u0[] u0VarArr) {
        this.f23853a.clear();
        if (u0VarArr != null) {
            for (u0 u0Var : u0VarArr) {
                if (u0Var != null) {
                    this.f23853a.put(u0Var.f23357a, u0Var.f23358b);
                }
            }
        }
        return this;
    }
}
