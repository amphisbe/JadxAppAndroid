package s4;

import E4.b0;
import J9.A;
import P9.j;
import W9.q;
import com.example.shortsky.data.LoginGuestData;
import com.example.shortsky.modules.login.LoginActivity;

/* JADX INFO: renamed from: s4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4411b extends j implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LoginActivity f37243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginActivity f37245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4411b(LoginActivity loginActivity, String str, N9.d dVar, int i7) {
        super(3, dVar);
        this.f37242a = i7;
        this.f37245d = loginActivity;
        this.f37246e = str;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        N9.d dVar = (N9.d) obj3;
        switch (this.f37242a) {
            case 0:
                return new C4411b(this.f37245d, this.f37246e, dVar, 0).invokeSuspend(A.f4453a);
            default:
                return new C4411b(this.f37245d, this.f37246e, dVar, 1).invokeSuspend(A.f4453a);
        }
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        LoginActivity loginActivity;
        LoginActivity loginActivity2;
        switch (this.f37242a) {
            case 0:
                O9.a aVar = O9.a.f6161a;
                int i7 = this.f37244c;
                if (i7 == 0) {
                    I4.d.u(obj);
                    b0 b0Var = b0.f2232a;
                    LoginActivity loginActivity3 = this.f37245d;
                    this.f37243b = loginActivity3;
                    this.f37244c = 1;
                    obj = b0Var.h(this.f37246e, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    loginActivity = loginActivity3;
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    loginActivity = this.f37243b;
                    I4.d.u(obj);
                }
                LoginActivity.s(loginActivity, (LoginGuestData) obj);
                return A.f4453a;
            default:
                O9.a aVar2 = O9.a.f6161a;
                int i9 = this.f37244c;
                if (i9 == 0) {
                    I4.d.u(obj);
                    b0 b0Var2 = b0.f2232a;
                    LoginActivity loginActivity4 = this.f37245d;
                    this.f37243b = loginActivity4;
                    this.f37244c = 1;
                    obj = b0Var2.d(this.f37246e, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                    loginActivity2 = loginActivity4;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    loginActivity2 = this.f37243b;
                    I4.d.u(obj);
                }
                LoginActivity.s(loginActivity2, (LoginGuestData) obj);
                return A.f4453a;
        }
    }
}
