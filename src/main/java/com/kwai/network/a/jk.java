package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.aj;
import com.kwai.network.a.qj;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jk<T extends aj, R extends qj<T>> {
    @NonNull
    public abstract T a();

    @NonNull
    public T a(@NonNull hj hjVar, @NonNull wi wiVar, @NonNull T t10, @Nullable g2 g2Var, @NonNull Map<Integer, qj<?>> map) {
        l2 l2Var;
        if (g2Var != null && (l2Var = g2Var.f22112a) != null) {
            Context context = hjVar.f22311b;
            p2 p2Var = l2Var.f22570g;
            t10.f21748b = p2Var != null ? p2Var.f22975a : 1.0f;
            if (l2Var.f22569f != null) {
                t10.f21749c = u8.b(wiVar, context, l2Var);
            }
            j2 j2Var = l2Var.f22571h;
            if (j2Var != null) {
                t10.f21751e = j2Var.f22407a;
            }
            t10.f21750d = u8.a(wiVar, context, l2Var);
            if (l2Var.f22565b != null) {
                bj bjVar = new bj();
                t10.f21747a = bjVar;
                u8.a(wiVar, context, bjVar, l2Var.f22565b);
            }
        }
        return t10;
    }

    @NonNull
    public abstract R a(@NonNull qj.b<T> bVar);

    public abstract void a(@NonNull Context context, @NonNull wi wiVar, @NonNull nj njVar, @NonNull y2 y2Var, @NonNull R r7, @NonNull Map<Integer, qj<?>> map);

    public abstract int b();
}
