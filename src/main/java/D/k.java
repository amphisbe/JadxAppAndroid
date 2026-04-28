package D;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f1124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f1125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1126c;

    public k(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f1124a = colorStateList;
        this.f1125b = configuration;
        this.f1126c = theme == null ? 0 : theme.hashCode();
    }
}
