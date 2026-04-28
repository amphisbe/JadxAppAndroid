package org.libpag;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.libpag.PAGAnimator;
import org.libpag.PAGFile;
import org.libpag.c;

/* JADX INFO: loaded from: classes4.dex */
public class PAGImageView extends View implements PAGAnimator.Listener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile int f35704A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private volatile int f35705B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    Paint f35706C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile boolean f35707D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private volatile boolean f35708E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private AtomicBoolean f35709F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f35710G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PAGAnimator f35711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f35712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f35713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile c.a f35714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f35715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Bitmap f35716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile Bitmap f35717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile HardwareBuffer f35718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Bitmap f35719i;
    private volatile HardwareBuffer j;
    private Matrix k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ConcurrentHashMap f35720l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f35721m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private PAGComposition f35722n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f35723o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile Matrix f35724p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f35725q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f35726r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f35727s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f35728t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f35729u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f35730v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    long f35731w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ArrayList f35732x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile int f35733y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private volatile int f35734z;

    public interface PAGImageViewListener {
        void onAnimationCancel(PAGImageView pAGImageView);

        void onAnimationEnd(PAGImageView pAGImageView);

        void onAnimationRepeat(PAGImageView pAGImageView);

        void onAnimationStart(PAGImageView pAGImageView);

        void onAnimationUpdate(PAGImageView pAGImageView);
    }

    static {
        com.bumptech.glide.d.m("pag");
    }

    public PAGImageView(Context context) {
        super(context);
        this.f35712b = 30.0f;
        this.f35713c = new AtomicBoolean(false);
        this.f35714d = new c.a();
        this.f35715e = new Object();
        this.f35720l = new ConcurrentHashMap();
        this.f35723o = 2;
        this.f35725q = 1.0f;
        this.f35726r = false;
        this.f35727s = false;
        this.f35729u = 0;
        this.f35730v = -1;
        this.f35731w = 0L;
        this.f35732x = new ArrayList();
        this.f35706C = null;
        this.f35707D = false;
        this.f35708E = false;
        this.f35709F = new AtomicBoolean(true);
        this.f35710G = false;
        e();
    }

    private static native int ContentVersion(PAGComposition pAGComposition);

    @Deprecated
    public static long MaxDiskCache() {
        return PAGDiskCache.MaxDiskSize();
    }

    @Deprecated
    public static void SetMaxDiskCache(long j) {
        PAGDiskCache.SetMaxDiskSize(j);
    }

    private void b() {
        PAGComposition pAGComposition;
        boolean z3 = false;
        if (this.f35727s) {
            this.f35727s = false;
            z3 = true;
        }
        if (this.f35721m == null && (pAGComposition = this.f35722n) != null) {
            int iContentVersion = ContentVersion(pAGComposition);
            int i7 = this.f35730v;
            boolean z7 = (i7 < 0 || i7 == iContentVersion) ? z3 : true;
            this.f35730v = iContentVersion;
            z3 = z7;
        }
        if (z3) {
            this.f35720l.clear();
            if (this.f35714d.a()) {
                return;
            }
            PAGComposition pAGCompositionA = this.f35722n;
            if (pAGCompositionA == null) {
                pAGCompositionA = a(this.f35721m);
            }
            this.f35714d.a(pAGCompositionA, this.f35733y, this.f35734z, this.f35712b);
        }
    }

    private void c() {
        boolean z3 = this.f35707D && isShown() && d();
        if (this.f35710G == z3) {
            return;
        }
        this.f35710G = z3;
        if (!z3) {
            this.f35711a.setDuration(0L);
            return;
        }
        PAGComposition pAGComposition = this.f35722n;
        this.f35711a.setDuration(pAGComposition != null ? pAGComposition.duration() : this.f35731w);
        this.f35711a.update();
    }

    private boolean d() {
        return this.f35733y > 0 && this.f35734z > 0;
    }

    private void e() {
        this.f35706C = new Paint(6);
        this.f35711a = PAGAnimator.a(getContext(), this);
    }

    private void g() {
        int i7 = this.f35723o;
        if (i7 == 0) {
            return;
        }
        this.f35724p = c.a(i7, this.f35714d.f35752a, this.f35714d.f35753b, this.f35733y, this.f35734z);
    }

    private void h() {
        if (!this.f35714d.b() && this.f35729u == 0 && this.f35733y > 0) {
            f();
        }
        if (this.f35714d.b() && this.f35714d.a()) {
            this.f35729u = this.f35714d.c();
        }
    }

    private void i() {
        synchronized (this.f35715e) {
            try {
                this.f35716f = null;
                this.f35717g = null;
                this.f35719i = null;
                if (this.f35718h != null) {
                    this.f35718h.close();
                    this.f35718h = null;
                }
                if (this.j != null) {
                    this.j.close();
                    this.j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void j() {
        if (a()) {
            this.f35714d.d();
        }
    }

    public void addListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f35732x.add(pAGImageViewListener);
        }
    }

    public boolean cacheAllFramesInMemory() {
        return this.f35726r;
    }

    public int currentFrame() {
        return this.f35728t;
    }

    public Bitmap currentImage() {
        return this.f35716f;
    }

    public void f() {
        synchronized (this.f35714d) {
            try {
                if (!this.f35714d.b()) {
                    if (this.f35722n == null) {
                        this.f35722n = a(this.f35721m);
                    }
                    if (this.f35714d.a(this.f35722n, this.f35733y, this.f35734z, this.f35712b) && this.f35721m != null) {
                        this.f35722n = null;
                    }
                    if (!this.f35714d.b()) {
                        return;
                    }
                }
                g();
                this.f35713c.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public boolean flush() {
        if (!this.f35714d.b()) {
            f();
            if (!this.f35714d.b()) {
                postInvalidate();
                return false;
            }
        }
        if (this.f35714d.a()) {
            this.f35729u = this.f35714d.c();
        }
        int iA = c.a(this.f35711a.progress(), this.f35729u);
        this.f35728t = iA;
        if (!a(iA)) {
            this.f35708E = false;
            return false;
        }
        this.f35708E = false;
        postInvalidate();
        return true;
    }

    public PAGComposition getComposition() {
        if (this.f35721m != null) {
            return null;
        }
        return this.f35722n;
    }

    public String getPath() {
        return this.f35721m;
    }

    public boolean isPlaying() {
        return this.f35711a.isRunning();
    }

    public Matrix matrix() {
        return this.f35724p;
    }

    public int numFrames() {
        h();
        return this.f35729u;
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f35732x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f35732x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f35732x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f35732x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        PAGComposition pAGComposition;
        if (this.f35707D) {
            if (this.f35710G && (pAGComposition = this.f35722n) != null) {
                pAGAnimator.setDuration(pAGComposition.duration());
            }
            flush();
            synchronized (this) {
                arrayList = new ArrayList(this.f35732x);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((PAGImageViewListener) it.next()).onAnimationUpdate(this);
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        this.f35707D = true;
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f35707D = false;
        super.onDetachedFromWindow();
        c();
        this.f35714d.e();
        if (this.f35711a.isRunning()) {
            i();
        }
        this.f35720l.clear();
        this.f35730v = -1;
        this.f35727s = false;
        this.f35713c.set(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f35713c.get() || this.f35716f == null || this.f35716f.isRecycled()) {
            return;
        }
        super.onDraw(canvas);
        int saveCount = canvas.getSaveCount();
        canvas.save();
        Matrix matrix = this.k;
        if (matrix != null) {
            canvas.concat(matrix);
        }
        if (this.f35724p != null) {
            canvas.concat(this.f35724p);
        }
        try {
            canvas.drawBitmap(this.f35716f, 0.0f, 0.0f, this.f35706C);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        canvas.restoreToCount(saveCount);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.f35713c.set(true);
        this.f35714d.e();
        this.f35704A = i7;
        this.f35705B = i9;
        this.f35733y = (int) (this.f35725q * i7);
        this.f35734z = (int) (this.f35725q * i9);
        i();
        this.f35708E = true;
        c();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z3) {
        super.onVisibilityAggregated(z3);
        c();
    }

    public void pause() {
        this.f35711a.cancel();
    }

    public void play() {
        this.f35711a.a();
    }

    public void removeListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f35732x.remove(pAGImageViewListener);
        }
    }

    public float renderScale() {
        return this.f35725q;
    }

    public int repeatCount() {
        return this.f35711a.repeatCount();
    }

    public int scaleMode() {
        return this.f35723o;
    }

    public void setCacheAllFramesInMemory(boolean z3) {
        this.f35727s = z3 != this.f35726r;
        this.f35726r = z3;
    }

    public void setComposition(PAGComposition pAGComposition) {
        setComposition(pAGComposition, 30.0f);
    }

    public void setCurrentFrame(int i7) {
        int i9;
        h();
        if (this.f35729u == 0 || !this.f35714d.b() || i7 < 0 || i7 >= (i9 = this.f35729u)) {
            return;
        }
        this.f35728t = i7;
        this.f35711a.setProgress(c.a(i7, i9));
        this.f35711a.update();
    }

    public void setMatrix(Matrix matrix) {
        this.f35724p = matrix;
        this.f35723o = 0;
        if (d()) {
            postInvalidate();
        }
    }

    public boolean setPath(String str) {
        return setPath(str, 30.0f);
    }

    public void setPathAsync(String str, PAGFile.LoadListener loadListener) {
        setPathAsync(str, 30.0f, loadListener);
    }

    public void setRenderScale(float f5) {
        if (this.f35725q == f5) {
            return;
        }
        if (f5 < 0.0f || f5 > 1.0f) {
            f5 = 1.0f;
        }
        this.f35725q = f5;
        this.f35733y = (int) (this.f35704A * f5);
        this.f35734z = (int) (this.f35705B * f5);
        g();
        if (f5 < 1.0f) {
            Matrix matrix = new Matrix();
            this.k = matrix;
            float f10 = 1.0f / f5;
            matrix.setScale(f10, f10);
        }
    }

    public void setRepeatCount(int i7) {
        this.f35711a.setRepeatCount(i7);
    }

    public void setScaleMode(int i7) {
        if (i7 == this.f35723o) {
            return;
        }
        this.f35723o = i7;
        if (!d()) {
            this.f35724p = null;
        } else {
            g();
            postInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, float f5, PAGFile.LoadListener loadListener) {
        setPath(str, f5);
        if (loadListener != null) {
            loadListener.onLoad((PAGFile) this.f35722n);
        }
    }

    public void setComposition(PAGComposition pAGComposition, float f5) {
        a((String) null, pAGComposition, f5);
    }

    public boolean setPath(String str, float f5) {
        PAGComposition pAGCompositionA = a(str);
        a(str, pAGCompositionA, f5);
        return pAGCompositionA != null;
    }

    public void setPathAsync(final String str, final float f5, final PAGFile.LoadListener loadListener) {
        NativeTask.Run(new Runnable() { // from class: org.libpag.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f35759a.a(str, f5, loadListener);
            }
        });
    }

    private PAGComposition a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("assets://")) {
            return PAGFile.Load(getContext().getAssets(), str.substring(9));
        }
        return PAGFile.Load(str);
    }

    private void a(String str, PAGComposition pAGComposition, float f5) {
        this.f35713c.set(true);
        this.f35714d.e();
        this.f35712b = f5;
        this.f35724p = null;
        i();
        this.f35721m = str;
        this.f35722n = pAGComposition;
        this.f35728t = 0;
        this.f35711a.setProgress(pAGComposition == null ? 0.0d : pAGComposition.getProgress());
        PAGComposition pAGComposition2 = this.f35722n;
        long jDuration = pAGComposition2 == null ? 0L : pAGComposition2.duration();
        this.f35731w = jDuration;
        if (this.f35710G) {
            this.f35711a.setDuration(jDuration);
        }
        this.f35711a.update();
    }

    private boolean a() {
        if (this.f35714d.b() && this.f35714d.a()) {
            this.f35729u = this.f35714d.c();
        }
        return this.f35720l.size() == this.f35729u;
    }

    public PAGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f35712b = 30.0f;
        this.f35713c = new AtomicBoolean(false);
        this.f35714d = new c.a();
        this.f35715e = new Object();
        this.f35720l = new ConcurrentHashMap();
        this.f35723o = 2;
        this.f35725q = 1.0f;
        this.f35726r = false;
        this.f35727s = false;
        this.f35729u = 0;
        this.f35730v = -1;
        this.f35731w = 0L;
        this.f35732x = new ArrayList();
        this.f35706C = null;
        this.f35707D = false;
        this.f35708E = false;
        this.f35709F = new AtomicBoolean(true);
        this.f35710G = false;
        e();
    }

    private boolean a(int i7) {
        HardwareBuffer hardwareBuffer;
        Bitmap bitmap;
        if (!this.f35714d.b() || this.f35713c.get()) {
            return false;
        }
        b();
        j();
        Bitmap bitmap2 = (Bitmap) this.f35720l.get(Integer.valueOf(i7));
        if (bitmap2 != null) {
            this.f35716f = bitmap2;
            return true;
        }
        if (this.f35713c.get() || !this.f35714d.a()) {
            return false;
        }
        if (!this.f35708E && !this.f35714d.a(i7)) {
            return true;
        }
        synchronized (this.f35715e) {
            try {
                if (this.f35717g == null || this.f35726r) {
                    Pair pairA = a.a(this.f35714d.f35752a, this.f35714d.f35753b, false);
                    Object obj = pairA.first;
                    if (obj == null) {
                        return false;
                    }
                    this.f35717g = (Bitmap) obj;
                    this.f35718h = (HardwareBuffer) pairA.second;
                }
                if (this.f35717g == null) {
                    return false;
                }
                if (!this.f35726r) {
                    if (this.f35719i == null) {
                        Pair pairA2 = a.a(this.f35714d.f35752a, this.f35714d.f35753b, false);
                        if (pairA2.first == null) {
                            return false;
                        }
                        this.j = (HardwareBuffer) pairA2.second;
                        this.f35719i = (Bitmap) pairA2.first;
                    }
                    if (this.f35709F.get()) {
                        bitmap = this.f35717g;
                        hardwareBuffer = this.f35718h;
                    } else {
                        bitmap = this.f35719i;
                        hardwareBuffer = this.j;
                    }
                    this.f35709F.set(!r5.get());
                } else {
                    hardwareBuffer = this.f35718h;
                    bitmap = this.f35717g;
                }
                if (hardwareBuffer != null) {
                    if (!this.f35714d.a(i7, hardwareBuffer)) {
                        return false;
                    }
                } else {
                    if (!this.f35714d.a(bitmap, i7)) {
                        return false;
                    }
                    bitmap.prepareToDraw();
                }
                this.f35716f = bitmap;
                if (this.f35726r && this.f35716f != null) {
                    this.f35720l.put(Integer.valueOf(i7), this.f35716f);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PAGImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f35712b = 30.0f;
        this.f35713c = new AtomicBoolean(false);
        this.f35714d = new c.a();
        this.f35715e = new Object();
        this.f35720l = new ConcurrentHashMap();
        this.f35723o = 2;
        this.f35725q = 1.0f;
        this.f35726r = false;
        this.f35727s = false;
        this.f35729u = 0;
        this.f35730v = -1;
        this.f35731w = 0L;
        this.f35732x = new ArrayList();
        this.f35706C = null;
        this.f35707D = false;
        this.f35708E = false;
        this.f35709F = new AtomicBoolean(true);
        this.f35710G = false;
        e();
    }
}
