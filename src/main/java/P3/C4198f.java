package p3;

import J9.A;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: p3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4198f extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3.p f35938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35940c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4198f(o3.p pVar, MainActivity mainActivity, String str, N9.d dVar) {
        super(2, dVar);
        this.f35938a = pVar;
        this.f35939b = mainActivity;
        this.f35940c = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4198f(this.f35938a, this.f35939b, this.f35940c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4198f) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        MainActivity mainActivity = this.f35939b;
        String string = mainActivity.getString(R.string.chucker_share_all_transactions_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.f35939b.getString(R.string.chucker_share_all_transactions_subject);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return com.bumptech.glide.c.t(this.f35938a, mainActivity, this.f35940c, string, string2, "transactions");
    }
}
