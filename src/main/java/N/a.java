package N;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f5829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5830c;

    public a(int i7, i iVar, int i9) {
        this.f5828a = i7;
        this.f5829b = iVar;
        this.f5830c = i9;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f5828a);
        this.f5829b.f5843a.performAction(this.f5830c, bundle);
    }
}
