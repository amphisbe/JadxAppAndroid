package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ri {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final hj f23196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final bl f23197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GestureDetector f23198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public b f23199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public c f23200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final List<d> f23201f = new ArrayList();

    public class a extends GestureDetector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ pi f23202a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ri riVar, Context context, GestureDetector.OnGestureListener onGestureListener, pi piVar) {
            super(context, onGestureListener);
            this.f23202a = piVar;
        }

        @Override // android.view.GestureDetector
        public boolean onTouchEvent(MotionEvent motionEvent) {
            this.f23202a.a(motionEvent);
            return super.onTouchEvent(motionEvent);
        }
    }

    public interface b {
    }

    public interface c {
        default void a(boolean z3) {
        }

        default void b(boolean z3) {
        }
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();
    }

    public interface e {
    }

    public ri(@NonNull hj hjVar, @Nullable bl blVar) {
        this.f23196a = hjVar;
        this.f23197b = blVar;
    }

    public void a(@Nullable d dVar) {
        if (dVar != null) {
            this.f23201f.add(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        this.f23198c.onTouchEvent(motionEvent);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@NonNull View view, pi piVar) {
        piVar.f23037e = this.f23196a;
        piVar.f23033a = null;
        piVar.f23035c = this.f23200e;
        piVar.f23034b = this.f23199d;
        piVar.f23036d.addAll(this.f23201f);
        this.f23198c = new a(this, this.f23196a.f22311b, piVar, piVar);
        view.setOnTouchListener(new C(this, 0));
    }

    public void a(@NonNull View view) {
        pi piVar = new pi();
        piVar.f23039g = this.f23197b;
        a(view, piVar);
    }
}
