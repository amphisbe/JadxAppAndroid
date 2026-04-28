package A4;

import android.widget.TextView;
import com.example.shortsky.modules.settings.SettingsActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SettingsActivity f167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(SettingsActivity settingsActivity, P9.c cVar) {
        super(cVar);
        this.f167c = settingsActivity;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f166b = obj;
        this.f168d |= Integer.MIN_VALUE;
        return SettingsActivity.s(this.f167c, this);
    }
}
