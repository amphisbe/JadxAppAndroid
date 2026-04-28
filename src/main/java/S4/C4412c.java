package s4;

import E4.C0415m;
import J9.A;
import P9.j;
import W9.p;
import com.example.shortsky.modules.login.LoginActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: s4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4412c extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoginActivity f37248b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4412c(LoginActivity loginActivity, N9.d dVar) {
        super(2, dVar);
        this.f37248b = loginActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4412c(this.f37248b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4412c) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37247a;
        if (i7 == 0) {
            I4.d.u(obj);
            C0415m c0415m = C0415m.f2297a;
            LoginActivity loginActivity = this.f37248b;
            C4410a c4410a = new C4410a(loginActivity, 10);
            this.f37247a = 1;
            if (c0415m.a(loginActivity, c4410a, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return A.f4453a;
    }
}
