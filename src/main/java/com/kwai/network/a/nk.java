package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.qj;
import com.kwai.network.a.uj;

/* JADX INFO: loaded from: classes3.dex */
public class nk extends pk<uj.a, uj> {
    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a() {
        return new uj.a();
    }

    @Override // com.kwai.network.a.jk
    public int b() {
        return 4;
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public qj a(@NonNull qj.b bVar) {
        return new uj(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    @Override // com.kwai.network.a.jk
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.kwai.network.a.aj a(@androidx.annotation.NonNull com.kwai.network.a.hj r7, @androidx.annotation.NonNull com.kwai.network.a.wi r8, @androidx.annotation.NonNull com.kwai.network.a.aj r9, @androidx.annotation.Nullable com.kwai.network.a.g2 r10, @androidx.annotation.NonNull java.util.Map r11) {
        /*
            r6 = this;
            r3 = r9
            com.kwai.network.a.uj$a r3 = (com.kwai.network.a.uj.a) r3
            if (r10 == 0) goto Lbb
            com.kwai.network.a.g3 r9 = r10.f22113b
            if (r9 == 0) goto Lbb
            android.content.Context r0 = r7.f22311b
            com.kwai.network.a.p2 r1 = r9.f22121b
            if (r1 == 0) goto L12
            float r1 = r1.f22975a
            goto L14
        L12:
            r1 = 1097859072(0x41700000, float:15.0)
        L14:
            r3.f23406g = r1
            com.kwai.network.a.u2 r1 = r9.f22124e
            if (r1 == 0) goto L1d
            int r1 = r1.f23360a
            goto L20
        L1d:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L20:
            r3.f23408i = r1
            com.kwai.network.a.j2 r1 = r9.f22127h
            r2 = 0
            r4 = 1
            if (r1 == 0) goto L2e
            boolean r1 = r1.f22407a
            if (r1 == 0) goto L2e
            r1 = r4
            goto L2f
        L2e:
            r1 = r2
        L2f:
            r3.f23409l = r1
            com.kwai.network.a.j2 r1 = r9.f22128i
            if (r1 == 0) goto L3a
            boolean r1 = r1.f22407a
            if (r1 == 0) goto L3a
            r2 = r4
        L3a:
            r3.f23410m = r2
            java.lang.String r1 = r9.f22122c
            r3.f23411n = r1
            com.kwai.network.a.g3$a r1 = r9.f22126g
            int r1 = com.kwai.network.a.u8.a(r1)
            r3.k = r1
            int r1 = r9.j
            r2 = 2
            if (r1 == r2) goto L54
            r2 = 3
            if (r1 == r2) goto L51
            goto L56
        L51:
            r4 = 16
            goto L56
        L54:
            r4 = 8
        L56:
            r3.j = r4
            java.lang.String r1 = r9.f22129l
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L6d
            int r1 = android.graphics.Color.parseColor(r1)     // Catch: java.lang.Exception -> L69
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L69
            goto L6e
        L69:
            r1 = move-exception
            r1.printStackTrace()
        L6d:
            r1 = 0
        L6e:
            java.lang.String r2 = r9.f22123d
            int r4 = com.kwai.network.a.hl.f22315b
            int r2 = com.kwai.network.a.u8.a(r8, r2, r4)
            r3.f23405f = r2
            if (r1 == 0) goto L7c
            r3.f23414q = r1
        L7c:
            int r1 = r9.f22125f
            android.text.TextUtils$TruncateAt r1 = com.kwai.network.a.u8.c(r1)
            r3.f23415r = r1
            r1 = r8
            com.kwai.network.a.yk r1 = (com.kwai.network.a.yk) r1
            java.lang.Class<com.kwai.network.a.zk> r2 = com.kwai.network.a.zk.class
            java.lang.Object r2 = r1.a(r2)
            com.kwai.network.a.zk r2 = (com.kwai.network.a.zk) r2
            java.lang.String r4 = r9.f22120a
            java.lang.String r2 = com.kwai.network.a.u8.a(r2, r4)
            r3.f23407h = r2
            com.kwai.network.a.p2 r2 = r9.k
            if (r2 == 0) goto La3
            float r2 = r2.f22975a
            int r2 = com.kwai.network.a.u8.a(r0, r2)
            r3.f23412o = r2
        La3:
            com.kwai.network.a.p2 r2 = r9.f22131n
            if (r2 == 0) goto Laf
            float r2 = r2.f22975a
            int r2 = com.kwai.network.a.u8.a(r0, r2)
            r3.f23413p = r2
        Laf:
            com.kwai.network.a.g3$b[] r9 = r9.f22130m
            java.util.List r9 = java.util.Arrays.asList(r9)
            java.util.List r9 = com.kwai.network.a.u8.a(r0, r1, r9)
            r3.f23416s = r9
        Lbb:
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            com.kwai.network.a.aj r7 = super.a(r1, r2, r3, r4, r5)
            com.kwai.network.a.uj$a r7 = (com.kwai.network.a.uj.a) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.nk.a(com.kwai.network.a.hj, com.kwai.network.a.wi, com.kwai.network.a.aj, com.kwai.network.a.g2, java.util.Map):com.kwai.network.a.aj");
    }
}
