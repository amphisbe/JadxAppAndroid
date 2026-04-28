package y4;

import android.app.Activity;
import androidx.fragment.app.N;
import c4.C1047L;
import com.example.shortsky.model.RewardTaskModel;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements y2.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f39392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f39393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RewardTaskModel f39394c;

    public v(B b8, N n10, RewardTaskModel rewardTaskModel) {
        this.f39392a = b8;
        this.f39393b = n10;
        this.f39394c = rewardTaskModel;
    }

    @Override // y2.s
    public final void a(Activity activity) {
        y2.t.f39290g.f39293b.remove(this);
        B b8 = this.f39392a;
        long j = b8.f39338r;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RewardTaskModel rewardTaskModel = this.f39394c;
        if (j <= jCurrentTimeMillis) {
            com.facebook.appevents.g.v(b8, new C4.e(b8, rewardTaskModel, null, 4));
            return;
        }
        String strA = com.example.shortsky.common.language.e.a("task_interact_fail");
        String strA2 = com.example.shortsky.common.language.e.a("task_interact_long");
        String strA3 = com.example.shortsky.common.language.e.a("button_retry");
        N n10 = this.f39393b;
        new C1047L(n10, strA, strA2, strA3, new B4.c(4, b8, n10, rewardTaskModel)).q();
    }
}
