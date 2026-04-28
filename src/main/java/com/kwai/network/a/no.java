package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class no extends mo<v0> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final v0 f22869e;

    public no(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull v0 v0Var) {
        super(ulVar, map, v0Var);
        this.f22869e = v0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.kwai.network.a.so
    public boolean a() {
        t0[] t0VarArr;
        int i7;
        Boolean boolValueOf;
        f1[] f1VarArr;
        String str;
        gc.a("ADBrowserLogger", "触发器将要执行了execute 触发器类型：ADConditionTrigger 触发器key: " + e());
        t0[] t0VarArr2 = this.f22869e.f23444b;
        int i9 = 0;
        if (t0VarArr2 == null) {
            return false;
        }
        ul ulVar = this.f22757d;
        ym ymVar = ulVar.f23422f;
        kn knVar = ulVar.f23423g;
        Map<String, String> map = ymVar.f23853a;
        Map<Integer, h2> map2 = knVar.f22546a;
        int length = t0VarArr2.length;
        int i10 = 0;
        while (i10 < length) {
            t0 t0Var = t0VarArr2[i10];
            if (t0Var.f23280c == null || (f1VarArr = t0Var.f23279b) == null) {
                t0VarArr = t0VarArr2;
                i7 = length;
                gc.f("ADBrowserLogger", "LogicOperator 逻辑单元组或执行Action为空");
                boolValueOf = null;
            } else {
                int i11 = t0Var.f23278a;
                int i12 = i11 != 1 ? 1 : i9;
                int length2 = f1VarArr.length;
                boolean zA = i12;
                while (i9 < length2) {
                    f1 f1Var = f1VarArr[i9];
                    t0[] t0VarArr3 = t0VarArr2;
                    u0 u0Var = f1Var.f22047a;
                    int i13 = length;
                    h2 h2Var = f1Var.f22049c;
                    if (u0Var == null && h2Var == null) {
                        str = "LogicOperator 条件和变量都为空";
                    } else if (u0Var == null || h2Var == null) {
                        if (u0Var != null) {
                            zA = ymVar.a(map, i11, zA, f1Var);
                        }
                        if (h2Var != null) {
                            zA = knVar.a(map2, i11, zA, f1Var);
                        }
                        i9++;
                        t0VarArr2 = t0VarArr3;
                        length = i13;
                        zA = zA;
                    } else {
                        str = "LogicOperator 条件和变量都不为空，两者只能有一个不为空";
                    }
                    gc.f("ADBrowserLogger", str);
                    i9++;
                    t0VarArr2 = t0VarArr3;
                    length = i13;
                    zA = zA;
                }
                t0VarArr = t0VarArr2;
                i7 = length;
                boolean z3 = zA;
                if (i11 == 3) {
                    z3 = !zA;
                }
                boolValueOf = Boolean.valueOf(z3);
            }
            if (boolValueOf != null && boolValueOf.booleanValue()) {
                a(t0Var.f23280c);
                d();
                return true;
            }
            i10++;
            t0VarArr2 = t0VarArr;
            length = i7;
            i9 = 0;
        }
        return i9;
    }

    @Override // com.kwai.network.a.so
    public void b() {
        c();
    }
}
