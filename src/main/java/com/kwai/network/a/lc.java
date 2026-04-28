package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.pc;
import com.kwai.network.a.yf;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"AppCompatCustomView"})
public class lc extends ImageView {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f22600l = "lc";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rc<nc> f22601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rc<Throwable> f22602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pc f22603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Set<sc> f22609i;

    @Nullable
    public wc<nc> j;

    @Nullable
    public nc k;

    public class a implements rc<nc> {
        public a() {
        }

        @Override // com.kwai.network.a.rc
        public void a(nc ncVar) {
            lc.this.setComposition(ncVar);
        }
    }

    public class b implements rc<Throwable> {
        public b(lc lcVar) {
        }

        @Override // com.kwai.network.a.rc
        public void a(Throwable th) {
            Log.e(lc.f22600l, "Unable to parse composition" + th.getMessage());
        }
    }

    public static class c extends View.BaseSavedState {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f22613c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f22614d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f22615e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f22616f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f22617g;

        public static class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public c[] newArray(int i7) {
                return new c[i7];
            }
        }

        public c(Parcel parcel) {
            super(parcel);
            this.f22611a = parcel.readString();
            this.f22613c = parcel.readFloat();
            this.f22614d = parcel.readInt() == 1;
            this.f22615e = parcel.readString();
            this.f22616f = parcel.readInt();
            this.f22617g = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.f22611a);
            parcel.writeFloat(this.f22613c);
            parcel.writeInt(this.f22614d ? 1 : 0);
            parcel.writeString(this.f22615e);
            parcel.writeInt(this.f22616f);
            parcel.writeInt(this.f22617g);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public lc(Context context) {
        super(context);
        this.f22601a = new a();
        this.f22602b = new b(this);
        this.f22603c = new pc();
        this.f22606f = false;
        this.f22607g = false;
        this.f22608h = false;
        this.f22609i = new HashSet();
        c();
    }

    private void setCompositionTask(wc<nc> wcVar) {
        this.k = null;
        this.f22603c.a();
        a();
        this.j = wcVar.b(this.f22601a).a(this.f22602b);
    }

    public final void a() {
        wc<nc> wcVar = this.j;
        if (wcVar != null) {
            wcVar.d(this.f22601a);
            this.j.c(this.f22602b);
        }
    }

    public final void b() {
        setLayerType((this.f22608h && this.f22603c.f22993c.k) ? 2 : 1, null);
    }

    public final void c() {
        b();
    }

    public void d() {
        this.f22603c.c();
        b();
    }

    public void e() {
        he heVar = this.f22603c.f22996f;
        if (heVar != null) {
            heVar.a();
        }
    }

    @Nullable
    public nc getComposition() {
        return this.k;
    }

    public long getDuration() {
        nc ncVar = this.k;
        if (ncVar != null) {
            return (long) ncVar.a();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f22603c.f22993c.f23505f;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f22603c.f22997g;
    }

    public float getMaxFrame() {
        return this.f22603c.f22993c.b();
    }

    public float getMinFrame() {
        return this.f22603c.f22993c.c();
    }

    @Nullable
    public xc getPerformanceTracker() {
        nc ncVar = this.f22603c.f22992b;
        if (ncVar != null) {
            return ncVar.f22833a;
        }
        return null;
    }

    public float getProgress() {
        return this.f22603c.f22993c.a();
    }

    public int getRepeatCount() {
        return this.f22603c.f22993c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f22603c.f22993c.getRepeatMode();
    }

    public float getScale() {
        return this.f22603c.f22994d;
    }

    public float getSpeed() {
        return this.f22603c.f22993c.f23502c;
    }

    public boolean getUseHardwareAcceleration() {
        return this.f22608h;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        pc pcVar = this.f22603c;
        if (drawable2 == pcVar) {
            super.invalidateDrawable(pcVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22607g && this.f22606f) {
            d();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        pc pcVar = this.f22603c;
        if (pcVar.f22993c.k) {
            pcVar.f22995e.clear();
            pcVar.f22993c.cancel();
            b();
            this.f22606f = true;
        }
        e();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        String str = cVar.f22611a;
        this.f22604d = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.f22604d);
        }
        int i7 = cVar.f22612b;
        this.f22605e = i7;
        if (i7 != 0) {
            setAnimation(i7);
        }
        setProgress(cVar.f22613c);
        if (cVar.f22614d) {
            d();
        }
        this.f22603c.f22997g = cVar.f22615e;
        setRepeatMode(cVar.f22616f);
        setRepeatCount(cVar.f22617g);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f22611a = this.f22604d;
        cVar.f22612b = this.f22605e;
        cVar.f22613c = this.f22603c.f22993c.a();
        pc pcVar = this.f22603c;
        vg vgVar = pcVar.f22993c;
        cVar.f22614d = vgVar.k;
        cVar.f22615e = pcVar.f22997g;
        cVar.f22616f = vgVar.getRepeatMode();
        cVar.f22617g = this.f22603c.f22993c.getRepeatCount();
        return cVar;
    }

    public void setAnimation(int i7) {
        this.f22605e = i7;
        this.f22604d = null;
        setCompositionTask(oc.a(getContext(), i7));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(oc.a(new JsonReader(new StringReader(str)), (String) null));
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(oc.b(getContext(), str));
    }

    public void setComposition(@NonNull nc ncVar) {
        nc ncVar2;
        if (kc.f22498a) {
            Log.v(f22600l, "Set Composition \n" + ncVar);
        }
        this.f22603c.setCallback(this);
        this.k = ncVar;
        pc pcVar = this.f22603c;
        if (pcVar.f22992b == ncVar) {
            ncVar2 = ncVar;
        } else {
            pcVar.a();
            pcVar.f22992b = ncVar;
            Rect rect = ncVar.f22841i;
            ncVar2 = ncVar;
            yf yfVar = new yf(Collections.emptyList(), ncVar, "__container", -1L, yf.a.PreComp, -1L, null, Collections.emptyList(), new bf(new ue(), new ue(), new we(), new re(), new te(), new re(), new re()), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), yf.b.None, null);
            nc ncVar3 = pcVar.f22992b;
            pcVar.f23000l = new wf(pcVar, yfVar, ncVar3.f22840h, ncVar3);
            vg vgVar = pcVar.f22993c;
            z = vgVar.j == null;
            vgVar.j = ncVar2;
            if (z) {
                vgVar.a((int) Math.max(vgVar.f23507h, ncVar2.j), (int) Math.min(vgVar.f23508i, ncVar2.k));
            } else {
                vgVar.a((int) ncVar2.j, (int) ncVar2.k);
            }
            vgVar.a((int) vgVar.f23505f);
            vgVar.f23504e = System.nanoTime();
            pcVar.c(pcVar.f22993c.getAnimatedFraction());
            pcVar.f22994d = pcVar.f22994d;
            pcVar.d();
            pcVar.d();
            Iterator it = new ArrayList(pcVar.f22995e).iterator();
            while (it.hasNext()) {
                ((pc.j) it.next()).a(ncVar2);
                it.remove();
            }
            pcVar.f22995e.clear();
            ncVar2.f22833a.f23692a = pcVar.f23002n;
            z = true;
        }
        b();
        nc ncVar4 = ncVar2;
        if (getDrawable() != this.f22603c || z) {
            setImageDrawable(null);
            setImageDrawable(this.f22603c);
            requestLayout();
            Iterator<sc> it2 = this.f22609i.iterator();
            while (it2.hasNext()) {
                it2.next().a(ncVar4);
            }
        }
    }

    public void setFontAssetDelegate(ic icVar) {
        pc pcVar = this.f22603c;
        pcVar.j = icVar;
        ge geVar = pcVar.f22999i;
        if (geVar != null) {
            geVar.f22172e = icVar;
        }
    }

    public void setFrame(int i7) {
        this.f22603c.a(i7);
    }

    public void setImageAssetDelegate(jc jcVar) {
        pc pcVar = this.f22603c;
        pcVar.f22998h = jcVar;
        he heVar = pcVar.f22996f;
        if (heVar != null) {
            heVar.f22273c = jcVar;
        }
    }

    public void setImageAssetsFolder(String str) {
        this.f22603c.f22997g = str;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        e();
        a();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable != this.f22603c) {
            e();
        }
        a();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        e();
        a();
        super.setImageResource(i7);
    }

    public void setMaxFrame(int i7) {
        this.f22603c.b(i7);
    }

    public void setMaxProgress(float f5) {
        this.f22603c.a(f5);
    }

    public void setMinFrame(int i7) {
        this.f22603c.c(i7);
    }

    public void setMinProgress(float f5) {
        this.f22603c.b(f5);
    }

    public void setPerformanceTrackingEnabled(boolean z3) {
        pc pcVar = this.f22603c;
        pcVar.f23002n = z3;
        nc ncVar = pcVar.f22992b;
        if (ncVar != null) {
            ncVar.f22833a.f23692a = z3;
        }
    }

    public void setProgress(float f5) {
        this.f22603c.c(f5);
    }

    public void setRepeatCount(int i7) {
        this.f22603c.f22993c.setRepeatCount(i7);
    }

    public void setRepeatMode(int i7) {
        this.f22603c.f22993c.setRepeatMode(i7);
    }

    public void setScale(float f5) {
        pc pcVar = this.f22603c;
        pcVar.f22994d = f5;
        pcVar.d();
        if (getDrawable() == this.f22603c) {
            a(null, false);
            a(this.f22603c, false);
        }
    }

    public void setSpeed(float f5) {
        this.f22603c.f22993c.f23502c = f5;
    }

    public void setTextDelegate(yc ycVar) {
        this.f22603c.k = ycVar;
    }

    public final void a(Drawable drawable, boolean z3) {
        if (z3 && drawable != this.f22603c) {
            e();
        }
        a();
        super.setImageDrawable(drawable);
    }

    public void setAnimation(String str) {
        this.f22604d = str;
        this.f22605e = 0;
        setCompositionTask(oc.a(getContext(), str));
    }
}
