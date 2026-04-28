package l;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* JADX INFO: renamed from: l.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3836e extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f34044f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f34046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f34047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f34048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f34049e;

    public C3836e(Context context, int i7) {
        super(context);
        this.f34045a = i7;
    }

    public final void a(Configuration configuration) {
        if (this.f34049e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f34048d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f34048d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f34046b == null) {
            this.f34046b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f34046b.setTo(theme);
            }
        }
        this.f34046b.applyStyle(this.f34045a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // android.content.ContextWrapper, android.content.Context
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.res.Resources getResources() {
        /*
            r3 = this;
            android.content.res.Resources r0 = r3.f34049e
            if (r0 != 0) goto L32
            android.content.res.Configuration r0 = r3.f34048d
            if (r0 == 0) goto L2c
            android.content.res.Configuration r1 = l.C3836e.f34044f
            if (r1 != 0) goto L16
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            r2 = 0
            r1.fontScale = r2
            l.C3836e.f34044f = r1
        L16:
            android.content.res.Configuration r1 = l.C3836e.f34044f
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1f
            goto L2c
        L1f:
            android.content.res.Configuration r0 = r3.f34048d
            android.content.Context r0 = l.AbstractC3835d.a(r3, r0)
            android.content.res.Resources r0 = r0.getResources()
            r3.f34049e = r0
            goto L32
        L2c:
            android.content.res.Resources r0 = super.getResources()
            r3.f34049e = r0
        L32:
            android.content.res.Resources r0 = r3.f34049e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l.C3836e.getResources():android.content.res.Resources");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f34047c == null) {
            this.f34047c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f34047c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f34046b;
        if (theme != null) {
            return theme;
        }
        if (this.f34045a == 0) {
            this.f34045a = 2131952191;
        }
        b();
        return this.f34046b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i7) {
        if (this.f34045a != i7) {
            this.f34045a = i7;
            b();
        }
    }
}
