package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qj;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ik {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<jk<?, ?>> f22366a;

    public ik() {
        ArrayList arrayList = new ArrayList();
        this.f22366a = arrayList;
        arrayList.add(new kk());
        arrayList.add(new lk());
        arrayList.add(new mk());
        arrayList.add(new nk());
        arrayList.add(new ok());
        arrayList.add(new qk());
        arrayList.add(new rk());
        arrayList.add(new tk());
        arrayList.add(new sk());
        arrayList.add(new uk());
        arrayList.add(new wk());
        arrayList.add(new vk());
    }

    @Nullable
    public qj<?> a(@NonNull Context context, @NonNull wi wiVar, @NonNull nj njVar, @Nullable y2 y2Var, @NonNull Map<Integer, qj<?>> map) {
        fj fjVar;
        pj pjVar;
        q2[] q2VarArr;
        gj gjVar = null;
        if (y2Var == null) {
            u8.d((bl) ((yk) wiVar).a(bl.class), "解析的PB数据源异常，为空 null");
            return null;
        }
        if (y2Var.f23730a == 0) {
            return null;
        }
        for (jk<?, ?> jkVar : this.f22366a) {
            if (y2Var.f23730a == jkVar.b()) {
                int i7 = y2Var.f23731b;
                hj hjVar = new hj(y2Var, context, njVar);
                hjVar.f22310a = i7;
                v2 v2Var = y2Var.f23732c;
                if (v2Var != null) {
                    fjVar = new fj();
                    fjVar.f22088b = v2Var.f23455b;
                    fjVar.f22087a = v2Var.f23454a;
                    u8.a(context, fjVar.f22089c, v2Var.f23456c);
                    u8.a(context, fjVar.f22090d, v2Var.f23457d);
                    fjVar.f22092f = u8.b(context, v2Var.f23458e);
                    fjVar.f22091e = u8.b(context, v2Var.f23459f);
                    p2 p2Var = v2Var.f23460g;
                    fjVar.f22094h = p2Var == null ? Integer.MAX_VALUE : u8.b(context, p2Var.f22975a);
                    p2 p2Var2 = v2Var.f23461h;
                    fjVar.f22093g = p2Var2 != null ? u8.b(context, p2Var2.f22975a) : Integer.MAX_VALUE;
                } else {
                    fjVar = new fj();
                }
                qj.b<T> bVar = new qj.b<>(jkVar.a(hjVar, wiVar, jkVar.a(), y2Var.f23734e, map), fjVar, hjVar, wiVar);
                s2 s2Var = y2Var.f23733d;
                bVar.f23127c = s2Var != null ? u8.a(s2Var) : null;
                i3 i3Var = y2Var.f23736g;
                if (i3Var != null) {
                    pjVar = new pj();
                    pjVar.f23040a = u8.a(i3Var.f22333a);
                    pjVar.f23041b = u8.a(i3Var.f22334b);
                    pjVar.f23042c = u8.a(i3Var.f22335c);
                    pjVar.f23043d = u8.a(i3Var.f22336d);
                    pjVar.f23044e = u8.a(i3Var.f22337e);
                } else {
                    pjVar = null;
                }
                bVar.f23128d = pjVar;
                x2 x2Var = y2Var.f23737h;
                if (x2Var != null) {
                    gjVar = new gj();
                    gjVar.f22210a = u8.a(x2Var.f23664a);
                    gjVar.f22211b = u8.a(x2Var.f23665b);
                    gjVar.f22212c = u8.a(x2Var.f23666c);
                    gjVar.f22213d = u8.a(x2Var.f23667d);
                }
                bVar.f23129e = gjVar;
                q2[] q2VarArr2 = y2Var.f23738i;
                List<dj> list = bVar.f23133i;
                if (q2VarArr2 != null) {
                    int length = q2VarArr2.length;
                    int i9 = 0;
                    while (i9 < length) {
                        q2 q2Var = q2VarArr2[i9];
                        dj djVar = new dj();
                        list.add(djVar);
                        if (q2Var == null || q2Var.f23059a == null) {
                            q2VarArr = q2VarArr2;
                        } else {
                            oj ojVar = new oj();
                            djVar.f21960a = ojVar;
                            f3 f3Var = q2Var.f23059a;
                            q2VarArr = q2VarArr2;
                            ojVar.f22949a = f3Var.f22055b;
                            int[] iArr = f3Var.f22054a;
                            if (iArr != null && iArr.length > 0) {
                                jj jjVar = new jj();
                                jjVar.f22451a = q2Var.f23059a.f22054a;
                                djVar.f21960a.f22950b = jjVar;
                            }
                        }
                        i9++;
                        q2VarArr2 = q2VarArr;
                    }
                }
                qj<?> qjVarA = jkVar.a(bVar);
                int i10 = hjVar.f22310a;
                if (i10 != 0) {
                    map.put(Integer.valueOf(i10), qjVarA);
                }
                bVar.f23131g.f22313d = qjVarA;
                jkVar.a(context, wiVar, njVar, y2Var, qjVarA, map);
                return qjVarA;
            }
        }
        return null;
    }
}
