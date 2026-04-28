package com.kwai.network.a;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.ri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class pi extends GestureDetector.SimpleOnGestureListener implements ri.c, ri.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ri.e f23033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public ri.b f23034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ri.c f23035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public List<ri.d> f23036d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public hj f23037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public si f23038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public bl f23039g;

    public pi() {
    }

    public void a(MotionEvent motionEvent) {
        if (this.f23035c != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f23035c.a(false);
            } else if (action == 1 || action == 3) {
                this.f23035c.b(false);
            }
        }
        ri.e eVar = this.f23033a;
        if (eVar != null) {
            ((pi) eVar).a(motionEvent);
        }
    }

    @Override // com.kwai.network.a.ri.c
    public void b(boolean z3) {
        u8.c(this.f23039g, "key = " + this.f23037e.f22310a + " onPressEnd");
        ri.c cVar = this.f23035c;
        if (cVar != null) {
            cVar.b(false);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        u8.c(this.f23039g, "key = " + this.f23037e.f22310a + " onDoubleTap");
        ri.b bVar = this.f23034b;
        if (bVar != null) {
            ni niVar = (ni) bVar;
            if (niVar.f22855a.f22028b != null && niVar.f22857c != null) {
                u8.c(niVar.f22858d, "key  = " + niVar.f22856b.f22310a + " invalid action =  onDoubleClick");
                niVar.f22857c.a(2, niVar.f22856b, niVar.f22855a.f22028b);
            }
        }
        return super.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f5, float f10) {
        float x3 = motionEvent.getX();
        float y10 = motionEvent.getY();
        float x7 = motionEvent2.getX();
        float y11 = motionEvent2.getY();
        if (x7 - x3 > 120.0f) {
            for (ri.d dVar : this.f23036d) {
                if (dVar != null) {
                    dVar.d();
                }
            }
        }
        if (x3 - x7 > 120.0f) {
            for (ri.d dVar2 : this.f23036d) {
                if (dVar2 != null) {
                    dVar2.b();
                }
            }
        }
        if (y11 - y10 > 120.0f) {
            for (ri.d dVar3 : this.f23036d) {
                if (dVar3 != null) {
                    dVar3.a();
                }
            }
        }
        if (y10 - y11 > 120.0f) {
            for (ri.d dVar4 : this.f23036d) {
                if (dVar4 != null) {
                    dVar4.c();
                }
            }
        }
        return super.onFling(motionEvent, motionEvent2, f5, f10);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        u8.c(this.f23039g, "key = " + this.f23037e.f22310a + " onLongPress");
        ri.b bVar = this.f23034b;
        if (bVar != null) {
            ni niVar = (ni) bVar;
            if (niVar.f22855a.f22029c != null && niVar.f22857c != null) {
                u8.c(niVar.f22858d, "key = " + niVar.f22856b.f22310a + " invalid action =  onLongPress");
                niVar.f22857c.a(1, niVar.f22856b, niVar.f22855a.f22029c);
            }
        }
        super.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ri.b bVar;
        u8.c(this.f23039g, "key = " + this.f23037e.f22310a + " onSingleTapConfirmed");
        si siVar = this.f23038f;
        if ((siVar == null || !siVar.a(motionEvent)) && (bVar = this.f23034b) != null) {
            ((ni) bVar).a();
        }
        return super.onSingleTapConfirmed(motionEvent);
    }

    public pi(@Nullable si siVar) {
        this.f23038f = siVar;
    }

    @Override // com.kwai.network.a.ri.c
    public void a(boolean z3) {
        u8.c(this.f23039g, "key = " + this.f23037e.f22310a + " onPressStart");
        ri.c cVar = this.f23035c;
        if (cVar != null) {
            cVar.a(false);
        }
    }
}
