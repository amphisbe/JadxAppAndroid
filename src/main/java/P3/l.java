package p3;

import J9.A;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.formal.shortsky.R;
import java.io.ByteArrayInputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import o3.w;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EnumC4197e f35961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f35962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35963d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(EnumC4197e enumC4197e, List list, MainActivity mainActivity, N9.d dVar) {
        super(2, dVar);
        this.f35961b = enumC4197e;
        this.f35962c = list;
        this.f35963d = mainActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new l(this.f35961b, this.f35962c, this.f35963d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35960a;
        if (i7 == 0) {
            I4.d.u(obj);
            int iOrdinal = this.f35961b.ordinal();
            List list = this.f35962c;
            MainActivity mainActivity = this.f35963d;
            if (iOrdinal == 0) {
                return new w(list).a(mainActivity);
            }
            if (iOrdinal != 1) {
                throw new A0.f();
            }
            o3.k kVar = o3.k.f35395a;
            String string = mainActivity.getString(R.string.chucker_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = mainActivity.getString(R.string.chucker_version);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.f35960a = 1;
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
        byte[] bytes = ((String) obj).getBytes(AbstractC3930a.f34522a);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return U8.b.d(U8.b.P(new ByteArrayInputStream(bytes)));
    }
}
