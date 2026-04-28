package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;

/* JADX INFO: loaded from: classes3.dex */
public class yo implements e0 {
    @Override // com.kwai.network.a.e0
    public int a(@NonNull h0 h0Var, int i7) {
        AllianceSwitchModel.SwitchItemModel switchItemModelE = e(h0Var.a());
        if (switchItemModelE != null) {
            Object obj = switchItemModelE.f24166d;
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i7;
    }

    @Nullable
    public final AllianceSwitchModel.SwitchItemModel e(String str) {
        xo xoVar = xo.f23716b;
        if (xoVar.f23717a.containsKey(str)) {
            return xoVar.f23717a.get(str);
        }
        return null;
    }

    @Override // com.kwai.network.a.e0
    public long a(@NonNull h0 h0Var, long j) {
        AllianceSwitchModel.SwitchItemModel switchItemModelE = e(h0Var.a());
        if (switchItemModelE != null) {
            Object obj = switchItemModelE.f24166d;
            if (obj instanceof Long) {
                return ((Long) obj).longValue();
            }
        }
        if (switchItemModelE != null) {
            if (switchItemModelE.f24166d instanceof Integer) {
                return ((Integer) r3).intValue();
            }
        }
        return j;
    }

    @Override // com.kwai.network.a.e0
    @Nullable
    public String a(@NonNull h0 h0Var, @Nullable String str) {
        AllianceSwitchModel.SwitchItemModel switchItemModelE = e(h0Var.a());
        if (switchItemModelE != null) {
            Object obj = switchItemModelE.f24166d;
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return str;
    }

    @Override // com.kwai.network.a.e0
    public boolean a(@NonNull h0 h0Var, boolean z3) {
        AllianceSwitchModel.SwitchItemModel switchItemModelE = e(h0Var.a());
        if (switchItemModelE != null) {
            Object obj = switchItemModelE.f24166d;
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // com.kwai.network.a.e0
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T a(@androidx.annotation.NonNull com.kwai.network.a.h0 r3, @androidx.annotation.NonNull java.lang.reflect.Type r4, @androidx.annotation.Nullable T r5) {
        /*
            r2 = this;
            java.lang.String r3 = r3.a()
            com.kwai.network.library.switchconfig.model.AllianceSwitchModel$SwitchItemModel r3 = r2.e(r3)
            if (r3 == 0) goto L50
            java.lang.Object r0 = r3.f24166d
            boolean r0 = r0 instanceof org.json.JSONObject
            if (r0 != 0) goto L11
            goto L50
        L11:
            com.kwai.network.a.t7 r0 = r3.f24167e     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L29
            boolean r1 = r4 instanceof java.lang.Class     // Catch: java.lang.Exception -> L4e
            if (r1 == 0) goto L29
            r1 = r4
            java.lang.Class r1 = (java.lang.Class) r1     // Catch: java.lang.Exception -> L4e
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> L4e
            boolean r0 = r1.isAssignableFrom(r0)     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L29
            com.kwai.network.a.t7 r5 = r3.f24167e     // Catch: java.lang.Exception -> L4e
            goto L4e
        L29:
            java.lang.Object r0 = r3.f24166d     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L4b
            boolean r0 = r0 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L4b
            java.lang.Class r4 = (java.lang.Class) r4     // Catch: java.lang.Exception -> L4e
            java.lang.Object r4 = r4.newInstance()     // Catch: java.lang.Exception -> L4e
            boolean r0 = r4 instanceof com.kwai.network.a.t7     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L4b
            r0 = r4
            com.kwai.network.a.t7 r0 = (com.kwai.network.a.t7) r0     // Catch: java.lang.Exception -> L4e
            java.lang.Object r1 = r3.f24166d     // Catch: java.lang.Exception -> L4e
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L4e
            r0.parseJson(r1)     // Catch: java.lang.Exception -> L4e
            r0 = r4
            com.kwai.network.a.t7 r0 = (com.kwai.network.a.t7) r0     // Catch: java.lang.Exception -> L4e
            r3.f24167e = r0     // Catch: java.lang.Exception -> L4e
            goto L4c
        L4b:
            r4 = 0
        L4c:
            if (r4 != 0) goto L4f
        L4e:
            r4 = r5
        L4f:
            return r4
        L50:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.yo.a(com.kwai.network.a.h0, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
