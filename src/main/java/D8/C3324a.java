package d8;

import Pb.E;
import Pb.F;
import Pb.I;
import Pb.InterfaceC0602j;
import Pb.InterfaceC0603k;
import Pb.J;
import Pb.M;
import Pb.N;
import Pb.P;
import Pb.V;
import Pb.X;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.kwai.network.a.a6;
import com.kwai.network.a.c0;
import com.kwai.network.a.u5;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3324a implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f31164a = new N(new M());

    @Override // com.kwai.network.a.c0
    public final void a(final c0.c cVar, final c0.b bVar) {
        F fA;
        String strA = a6.a(cVar);
        String strA2 = a6.a(strA, cVar);
        Pattern pattern = J.f6422d;
        J jB = I.b("application/json;charset=UTF-8");
        Intrinsics.checkNotNullParameter(strA, "<this>");
        V vCreate = null;
        F fA2 = null;
        try {
            Intrinsics.checkNotNullParameter(strA, "<this>");
            E e2 = new E();
            e2.d(strA, null);
            fA = e2.a();
        } catch (IllegalArgumentException unused) {
            fA = null;
        }
        E eF = fA.f();
        u5 u5Var = (u5) cVar;
        if ("POST".equals(u5Var.f23371g)) {
            if (u5Var.f23370f != null) {
                Intrinsics.checkNotNullParameter(strA2, "<this>");
                try {
                    Intrinsics.checkNotNullParameter(strA2, "<this>");
                    E e10 = new E();
                    e10.d(strA2, null);
                    fA2 = e10.a();
                } catch (IllegalArgumentException unused2) {
                }
                eF = fA2.f();
                vCreate = V.create(jB, u5Var.f23370f);
            } else {
                vCreate = V.create(jB, TextUtils.isEmpty(cVar.c()) ? "" : cVar.c());
            }
        }
        P p7 = new P();
        F url = eF.a();
        Intrinsics.checkNotNullParameter(url, "url");
        p7.f6499a = url;
        p7.f(u5Var.f23371g, vCreate);
        for (Map.Entry<String, String> entry : u5Var.f23365a.entrySet()) {
            p7.d(entry.getKey(), entry.getValue());
        }
        this.f31164a.b(p7.b()).c(new InterfaceC0603k() { // from class: com.kwai.network.library.adnet.service.net.OkHttpNetWorkService$1
            @Override // Pb.InterfaceC0603k
            @Keep
            public void onFailure(@NonNull InterfaceC0602j interfaceC0602j, @NonNull IOException iOException) {
                c0.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(cVar, (Exception) iOException, new c0.b.a(-1));
                }
            }

            @Override // Pb.InterfaceC0603k
            @Keep
            public void onResponse(@NonNull InterfaceC0602j interfaceC0602j, @NonNull X x3) throws IOException {
                c0.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(cVar, x3.f6534g.string(), new c0.b.a(x3.f6531d));
                }
            }
        });
    }
}
