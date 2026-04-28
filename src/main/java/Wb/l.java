package Wb;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f8189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f8190b;

    public l(q qVar, u reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f8190b = qVar;
        this.f8189a = reader;
    }

    @Override // W9.a
    public final Object invoke() throws Throwable {
        EnumC0635b enumC0635b;
        Throwable th;
        q qVar = this.f8190b;
        u uVar = this.f8189a;
        EnumC0635b enumC0635b2 = EnumC0635b.INTERNAL_ERROR;
        IOException e2 = null;
        try {
            try {
                Intrinsics.checkNotNullParameter(this, "handler");
            } catch (IOException e10) {
                e2 = e10;
                enumC0635b = enumC0635b2;
            }
            if (!uVar.a(true, this)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            do {
                try {
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (uVar.a(false, this));
            enumC0635b = EnumC0635b.NO_ERROR;
            try {
                try {
                    qVar.a(enumC0635b, EnumC0635b.CANCEL, null);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e11) {
                e2 = e11;
                EnumC0635b enumC0635b3 = EnumC0635b.PROTOCOL_ERROR;
                qVar.a(enumC0635b3, enumC0635b3, e2);
            }
            Qb.c.c(uVar);
            return J9.A.f4453a;
        } catch (Throwable th4) {
            th = th4;
        }
        enumC0635b = enumC0635b2;
        qVar.a(enumC0635b, enumC0635b2, e2);
        Qb.c.c(uVar);
        throw th;
    }
}
