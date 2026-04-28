package u9;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import com.zhpan.bannerview.provider.ScrollDurationManger;

/* JADX INFO: renamed from: u9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4508a extends LinearSmoothScroller {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrollDurationManger f37866a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4508a(ScrollDurationManger scrollDurationManger, Context context) {
        super(context);
        this.f37866a = scrollDurationManger;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateTimeForDeceleration(int i7) {
        return this.f37866a.f30894b;
    }
}
