package f4;

import E4.C0417o;
import E4.C0418p;
import E4.C0419q;
import androidx.view.LifecycleOwnerKt;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.x0;

/* JADX INFO: renamed from: f4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3450a implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31856b;

    public /* synthetic */ C3450a(DramaPlayActivity dramaPlayActivity, int i7) {
        this.f31855a = i7;
        this.f31856b = dramaPlayActivity;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        J9.A a3 = J9.A.f4453a;
        DramaPlayActivity this$0 = this.f31856b;
        switch (this.f31855a) {
            case 0:
                StateLayout onRefresh = (StateLayout) obj;
                Z5.e eVar = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new C3459j(this$0, onRefresh, null), 3);
                break;
            default:
                y3.f finish = (y3.f) obj;
                ((Long) obj2).getClass();
                Z5.e eVar2 = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(finish, "$this$finish");
                this$0.f19283v = null;
                C3444J c3444jL = this$0.l();
                int i7 = this$0.f19273l;
                VideoModel videoModel = c3444jL.f31829d;
                if (videoModel != null) {
                    C0419q c0419q = (C0419q) c3444jL.f31828c.getValue();
                    long id = videoModel.getId();
                    c0419q.getClass();
                    C0418p c0418p = new C0418p(id, i7, null);
                    LinkedHashMap linkedHashMap = c0419q.f2309b;
                    if (linkedHashMap.get("play_task") != null) {
                        y2.g.a("reportHandler: 上一次上报未结束");
                    } else if (!Intrinsics.areEqual(c0419q.f2308a.get("play_task"), Boolean.TRUE)) {
                        x0 x0VarW = AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new C0417o(c0418p, false, c0419q, null), 3);
                        linkedHashMap.put("play_task", x0VarW);
                        x0VarW.k(new A4.a(c0419q, 3));
                    } else {
                        y2.g.a("reportHandler: 上一次上报成功，并且不允许重复上报");
                    }
                }
                break;
        }
        return a3;
    }
}
