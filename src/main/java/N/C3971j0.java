package n;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: n.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3971j0 extends C3969i0 {
    @Override // n.C3969i0, n.AbstractC3973k0
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // n.AbstractC3973k0
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
