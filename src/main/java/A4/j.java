package A4;

import J9.A;
import androidx.fragment.app.N;
import c4.C1054b;
import c4.y;
import com.example.shortsky.model.LanguageModel;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.VipItemModel;
import com.example.shortsky.modules.hd.HdActivity;
import com.example.shortsky.modules.point.PointTaskActivity;
import rb.InterfaceC4369f;
import w4.E;
import y4.B;
import y4.s;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f158e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(W9.q qVar, N9.d dVar) {
        super(3, dVar);
        this.f154a = 4;
        this.f156c = (P9.j) qVar;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [P9.j, W9.q] */
    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f154a) {
            case 0:
                r3.b bVar = (r3.b) this.f156c;
                return new j((LanguageModel) this.f157d, (r3.d) this.f158e, bVar, (N9.d) obj3, 0).invokeSuspend(A.f4453a);
            case 1:
                r3.b bVar2 = (r3.b) this.f156c;
                return new j((C4.k) this.f157d, (VipItemModel) this.f158e, bVar2, (N9.d) obj3, 1).invokeSuspend(A.f4453a);
            case 2:
                C1054b c1054b = (C1054b) this.f156c;
                return new j((String) this.f157d, (String) this.f158e, c1054b, (N9.d) obj3, 2).invokeSuspend(A.f4453a);
            case 3:
                return new j((HdActivity) this.f156c, (N9.d) obj3).invokeSuspend(A.f4453a);
            case 4:
                j jVar = new j((W9.q) this.f156c, (N9.d) obj3);
                jVar.f157d = (InterfaceC4369f) obj;
                jVar.f158e = (Object[]) obj2;
                return jVar.invokeSuspend(A.f4453a);
            case 5:
                t8.f fVar = (t8.f) this.f156c;
                return new j((PointTaskActivity) this.f157d, (RewardTaskModel) this.f158e, fVar, (N9.d) obj3, 5).invokeSuspend(A.f4453a);
            case 6:
                t8.f fVar2 = (t8.f) this.f156c;
                return new j((String) this.f157d, (E) this.f158e, fVar2, (N9.d) obj3, 6).invokeSuspend(A.f4453a);
            case 7:
                t8.f fVar3 = (t8.f) this.f156c;
                return new j((s) this.f157d, (RewardTaskModel) this.f158e, fVar3, (N9.d) obj3, 7).invokeSuspend(A.f4453a);
            case 8:
                s sVar = (s) this.f156c;
                return new j((String) this.f157d, (y) this.f158e, sVar, (N9.d) obj3, 8).invokeSuspend(A.f4453a);
            case 9:
                return new j((s) this.f158e, (N) this.f156c, (N9.d) obj3).invokeSuspend(A.f4453a);
            default:
                t8.f fVar4 = (t8.f) this.f156c;
                return new j((String) this.f157d, (B) this.f158e, fVar4, (N9.d) obj3, 10).invokeSuspend(A.f4453a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0365, code lost:
    
        if (r15 != r7) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b5, code lost:
    
        if (y4.B.i((y4.B) r32.f158e, r32) != r7) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0177  */
    /* JADX WARN: Type inference failed for: r0v17, types: [P9.j, W9.q] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 1444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: A4.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(HdActivity hdActivity, N9.d dVar) {
        super(3, dVar);
        this.f154a = 3;
        this.f156c = hdActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, Object obj2, Object obj3, N9.d dVar, int i7) {
        super(3, dVar);
        this.f154a = i7;
        this.f157d = obj;
        this.f158e = obj2;
        this.f156c = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(s sVar, N n10, N9.d dVar) {
        super(3, dVar);
        this.f154a = 9;
        this.f158e = sVar;
        this.f156c = n10;
    }
}
