package p3;

import J9.A;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.formal.shortsky.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import o3.w;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35949c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MainActivity mainActivity, N9.d dVar) {
        super(2, dVar);
        this.f35949c = mainActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        i iVar = new i(this.f35949c, dVar);
        iVar.f35948b = obj;
        return iVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((List) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35947a;
        if (i7 == 0) {
            I4.d.u(obj);
            List list = (List) this.f35948b;
            o3.k kVar = o3.k.f35395a;
            MainActivity mainActivity = this.f35949c;
            String string = mainActivity.getString(R.string.chucker_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = mainActivity.getString(R.string.chucker_version);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.f35947a = 1;
            obj = kVar.a(this, string, string2, list);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return new w((String) obj);
    }
}
