package com.kwai.network.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c0.RunnableC1022d;
import com.kwai.network.a.ln;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mn implements ln {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f22747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public View f22748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ul f22749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final m1 f22750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22751f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22752g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22753h = true;

    public mn(@NonNull ul ulVar, @NonNull m1 m1Var) {
        Context contextB = ulVar.b();
        this.f22746a = contextB;
        this.f22749d = ulVar;
        this.f22750e = m1Var;
        FrameLayout frameLayout = new FrameLayout(contextB);
        this.f22747b = frameLayout;
        frameLayout.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ln.a aVar) {
        gc.a("ADBrowserLogger", "listenSceneWindowInfo sceneKey" + this.f22750e.f22675a + " mSceneContainer.getY()" + this.f22747b.getY() + " mSceneContainer.getX(): " + this.f22747b.getX() + " mSceneContainer.getWidth(): " + this.f22747b.getWidth() + " mSceneContainer.getHeight():" + this.f22747b.getHeight());
        aVar.a(this.f22747b.getX(), this.f22747b.getY(), this.f22747b.getWidth(), this.f22747b.getHeight());
    }

    @Override // com.kwai.network.a.ln
    @NonNull
    public View c() {
        return this.f22747b;
    }

    @Override // com.kwai.network.a.ln
    @Nullable
    public View h() {
        return this.f22748c;
    }

    @Override // com.kwai.network.a.ln
    public String i() {
        return this.f22750e.f22677c;
    }

    @Override // com.kwai.network.a.ln
    public int k() {
        return this.f22750e.f22675a;
    }

    @Override // com.kwai.network.a.ln
    public int o() {
        if (this.f22751f == -1) {
            int iGenerateViewId = View.generateViewId();
            this.f22751f = iGenerateViewId;
            this.f22747b.setId(iGenerateViewId);
        }
        return this.f22747b.getId();
    }

    public final void p() {
        View view;
        q();
        if (this.f22747b.getChildCount() > 0 || (view = this.f22748c) == null) {
            return;
        }
        if (view.getParent() != null && (this.f22748c.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.f22748c.getParent()).removeView(this.f22748c);
        }
        this.f22747b.addView(this.f22748c);
    }

    public void q() {
        y2 y2Var;
        if (this.f22748c != null) {
            return;
        }
        nn nnVar = (nn) this;
        k1 k1Var = nnVar.f22750e.f22676b;
        View viewA = null;
        if (k1Var == null || (y2Var = k1Var.f22474a) == null) {
            y2Var = null;
        }
        if (y2Var != null) {
            ul ulVar = nnVar.f22749d;
            vn vnVar = ulVar.f23420d;
            int canvasWidth = ulVar.f23418b.getCanvasWidth();
            int canvasHeight = nnVar.f22749d.f23418b.getCanvasHeight();
            xh xhVar = new xh();
            xhVar.f23705a = y2Var;
            xhVar.f23707c = canvasWidth;
            xhVar.f23708d = canvasHeight;
            ((yk) xhVar.f23709e).a(el.class, vnVar.f23527a);
            ((yk) xhVar.f23709e).a(zk.class, vnVar.f23528b);
            ((yk) xhVar.f23709e).a(al.class, vnVar.f23529c);
            ((yk) xhVar.f23709e).a(dl.class, vnVar.f23530d);
            ((yk) xhVar.f23709e).a(cl.class, vnVar.f23531e);
            ((yk) xhVar.f23709e).a(bl.class, vnVar.f23532f);
            nnVar.f22868i = xhVar;
            Context context = nnVar.f22746a;
            if (xhVar.f23705a == null) {
                u8.d((bl) ((yk) xhVar.f23709e).a(bl.class), "mData == null，上层传递的数据有问题");
            } else {
                nj njVar = new nj();
                njVar.f22859a = xhVar.f23707c;
                njVar.f22860b = xhVar.f23708d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                HashMap map = new HashMap();
                xhVar.f23706b = new ik().a(context, xhVar.f23709e, njVar, xhVar.f23705a, map);
                ((yk) xhVar.f23709e).a(fl.class, new ci(map));
                ((yk) xhVar.f23709e).a(gl.class, new di());
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                u8.a("RENDER_BUILD_DURATION", (dl) ((yk) xhVar.f23709e).a(dl.class), jCurrentTimeMillis2);
                u8.a(xhVar.f23706b, jCurrentTimeMillis2);
                viewA = new wh().a(context, xhVar.f23706b);
            }
            StringBuilder sb2 = new StringBuilder("render 渲染view renderView: ");
            sb2.append(viewA != null);
            gc.a("ADBrowserLogger", sb2.toString());
        }
        this.f22748c = viewA;
    }

    @Override // com.kwai.network.a.ln
    public void a(@NonNull ln.a aVar) {
        p();
        this.f22747b.post(new RunnableC1022d(18, this, aVar));
    }

    @Override // com.kwai.network.a.ln
    public void a(int i7) {
        int[] iArr;
        int[] iArr2;
        if (this.f22752g == i7) {
            return;
        }
        if (i7 == 0) {
            this.f22749d.f23421e.b(this.f22750e.f22675a);
        }
        if (i7 == 0) {
            a();
        } else {
            e();
        }
        this.f22747b.setVisibility(i7);
        x1 x1Var = null;
        if (i7 == 0) {
            super.n();
            l1 l1Var = this.f22750e.f22678d;
            if (l1Var != null && (iArr2 = l1Var.f22562a) != null && iArr2.length > 0) {
                om omVar = this.f22749d.f23419c;
                if (iArr2.length > 0) {
                    x1Var = new x1();
                    x1Var.f23663a = iArr2;
                }
                omVar.a(x1.class, x1Var);
            }
        } else {
            super.b();
            l1 l1Var2 = this.f22750e.f22678d;
            if (l1Var2 != null && (iArr = l1Var2.f22563b) != null && iArr.length > 0) {
                om omVar2 = this.f22749d.f23419c;
                if (iArr.length > 0) {
                    x1Var = new x1();
                    x1Var.f23663a = iArr;
                }
                omVar2.a(x1.class, x1Var);
            }
        }
        if (i7 == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            gc.a("ADBrowserLogger", "BaseADScene" + this.f22750e.f22675a + " 首帧时长，要展示，展示前 ：" + jCurrentTimeMillis);
            p();
            gc.a("ADBrowserLogger", "BaseADScene" + this.f22750e.f22675a + " 首帧时长，要展示，展示后 ：" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (this.f22753h && this.f22748c != null) {
                this.f22749d.f23421e.a(this.f22750e.f22675a);
                this.f22753h = false;
            }
        }
        this.f22752g = i7;
    }
}
