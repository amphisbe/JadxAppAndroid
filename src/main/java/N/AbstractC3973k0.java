package n;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: n.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3973k0 {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) C3975l0.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
    }
}
