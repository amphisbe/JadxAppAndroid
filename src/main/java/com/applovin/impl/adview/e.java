package com.applovin.impl.adview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f13625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f13626b;

    public enum a {
        WHITE_ON_BLACK(0),
        WHITE_ON_TRANSPARENT(1),
        INVISIBLE(2),
        TRANSPARENT_SKIP(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13632a;

        a(int i7) {
            this.f13632a = i7;
        }

        public int b() {
            return this.f13632a;
        }
    }

    public e(Context context) {
        super(context);
        this.f13625a = 1.0f;
        this.f13626b = context;
    }

    public void a(int i7) {
        setViewScale(i7 / 30.0f);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) getSize();
            layoutParams.height = (int) getSize();
        }
    }

    public float getSize() {
        return this.f13625a * 30.0f;
    }

    public abstract a getStyle();

    public void setViewScale(float f5) {
        this.f13625a = f5;
    }

    public static e a(a aVar, Context context) {
        if (aVar.equals(a.INVISIBLE)) {
            return new h(context);
        }
        if (aVar.equals(a.WHITE_ON_TRANSPARENT)) {
            return new i(context);
        }
        if (aVar.equals(a.TRANSPARENT_SKIP)) {
            return new j(context);
        }
        return new n(context);
    }
}
