package A4;

import J9.A;
import c4.C1036A;
import com.example.shortsky.modules.help.FeedbackDetailsActivity;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import com.example.shortsky.modules.settings.SettingsActivity;
import com.example.shortsky.modules.vip.BuyVipActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f139c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i7, N9.d dVar) {
        super(i7, dVar);
        this.f137a = 0;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        t8.f fVar = (t8.f) obj2;
        N9.d dVar = (N9.d) obj3;
        switch (this.f137a) {
            case 0:
                b bVar = new b(3, dVar);
                bVar.f139c = fVar;
                return bVar.invokeSuspend(A.f4453a);
            case 1:
                return new b((SettingsActivity) this.f139c, dVar, 1).invokeSuspend(A.f4453a);
            case 2:
                return new b((BuyVipActivity) this.f139c, dVar, 2).invokeSuspend(A.f4453a);
            case 3:
                return new b((C1036A) this.f139c, dVar, 3).invokeSuspend(A.f4453a);
            case 4:
                return new b((FeedbackDetailsActivity) this.f139c, dVar, 4).invokeSuspend(A.f4453a);
            case 5:
                return new b((SubmitFeedbackActivity) this.f139c, dVar, 5).invokeSuspend(A.f4453a);
            default:
                return new b((u4.j) this.f139c, dVar, 6).invokeSuspend(A.f4453a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x02b5, code lost:
    
        if (com.example.shortsky.modules.settings.SettingsActivity.s(r3, r20) == r1) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0314, code lost:
    
        if (ob.AbstractC4133C.k(1000, r20) == r1) goto L120;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 812
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: A4.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, N9.d dVar, int i7) {
        super(3, dVar);
        this.f137a = i7;
        this.f139c = obj;
    }
}
