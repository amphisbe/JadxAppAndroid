package org.libpag;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.opengl.EGLContext;
import android.util.AttributeSet;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.Iterator;
import org.libpag.PAGAnimator;
import org.libpag.PAGFile;

/* JADX INFO: loaded from: classes4.dex */
public class PAGView extends TextureView implements TextureView.SurfaceTextureListener, hc.c, PAGAnimator.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextureView.SurfaceTextureListener f35739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PAGPlayer f35740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PAGSurface f35741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PAGAnimator f35742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f35743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EGLContext f35745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f35746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f35747i;
    private boolean j;

    @Deprecated
    public interface PAGFlushListener {
        void onFlush();
    }

    public interface PAGViewListener {
        void onAnimationCancel(PAGView pAGView);

        void onAnimationEnd(PAGView pAGView);

        void onAnimationRepeat(PAGView pAGView);

        void onAnimationStart(PAGView pAGView);

        void onAnimationUpdate(PAGView pAGView);
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsOpaque = PAGView.this.isOpaque();
            PAGView.this.setOpaque(!zIsOpaque);
            PAGView.this.setOpaque(zIsOpaque);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f35749a;

        public b(SurfaceTexture surfaceTexture) {
            this.f35749a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f35749a.release();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            synchronized (PAGView.this) {
                arrayList = new ArrayList(PAGView.this.f35747i);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((PAGFlushListener) it.next()).onFlush();
            }
        }
    }

    public PAGView(Context context) {
        super(context);
        this.f35743e = "";
        this.f35744f = false;
        this.f35745g = null;
        this.f35746h = new ArrayList();
        this.f35747i = new ArrayList();
        this.j = false;
        b();
    }

    private void b() {
        hc.a aVar = hc.a.f32945c;
        aVar.getClass();
        if (getContext() instanceof Activity) {
            Activity activity = (Activity) getContext();
            if (!activity.isDestroyed()) {
                FragmentManager fragmentManager = activity.getFragmentManager();
                hc.b bVar = (hc.b) aVar.f32947b.get(fragmentManager);
                if (bVar == null && (bVar = (hc.b) fragmentManager.findFragmentByTag("io.pag.manager")) == null) {
                    bVar = new hc.b();
                    aVar.f32947b.put(fragmentManager, bVar);
                    fragmentManager.beginTransaction().add(bVar, "io.pag.manager").commitAllowingStateLoss();
                    aVar.f32946a.obtainMessage(1, fragmentManager).sendToTarget();
                }
                synchronized (bVar.f32949b) {
                    bVar.f32948a.add(this);
                }
            }
        }
        setOpaque(false);
        this.f35740b = new PAGPlayer();
        setSurfaceTextureListener(this);
        this.f35742d = PAGAnimator.a(getContext(), this);
    }

    private void c() {
        post(new a());
    }

    public void addListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f35746h.add(pAGViewListener);
        }
    }

    @Deprecated
    public void addPAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f35747i.add(pAGFlushListener);
        }
    }

    public boolean cacheEnabled() {
        return this.f35740b.cacheEnabled();
    }

    public float cacheScale() {
        return this.f35740b.cacheScale();
    }

    public long currentFrame() {
        return this.f35740b.currentFrame();
    }

    public long duration() {
        return this.f35740b.duration();
    }

    public boolean flush() {
        return this.f35740b.flush();
    }

    public void freeCache() {
        PAGSurface pAGSurface = this.f35741c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
    }

    public RectF getBounds(PAGLayer pAGLayer) {
        return pAGLayer != null ? this.f35740b.getBounds(pAGLayer) : new RectF();
    }

    public PAGComposition getComposition() {
        return this.f35740b.getComposition();
    }

    public PAGLayer[] getLayersUnderPoint(float f5, float f10) {
        return this.f35740b.getLayersUnderPoint(f5, f10);
    }

    public String getPath() {
        return this.f35743e;
    }

    public double getProgress() {
        return this.f35740b.getProgress();
    }

    public boolean isPlaying() {
        return this.f35742d.isRunning();
    }

    public boolean isSync() {
        return this.f35742d.isSync();
    }

    public Bitmap makeSnapshot() {
        PAGSurface pAGSurface = this.f35741c;
        if (pAGSurface != null) {
            return pAGSurface.makeSnapshot();
        }
        return null;
    }

    public Matrix matrix() {
        return this.f35740b.matrix();
    }

    public float maxFrameRate() {
        return this.f35740b.maxFrameRate();
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f35746h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f35746h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f35746h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f35746h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        this.f35740b.setProgress(pAGAnimator.progress());
        synchronized (this) {
            try {
                if (this.f35744f) {
                    if (this.j) {
                        pAGAnimator.setDuration(this.f35740b.duration());
                    }
                    if (flush()) {
                        c();
                    }
                    synchronized (this) {
                        arrayList = new ArrayList(this.f35746h);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((PAGViewListener) it.next()).onAnimationUpdate(this);
                    }
                    if (this.f35747i.isEmpty()) {
                        return;
                    }
                    post(new c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        this.f35744f = true;
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f35744f = false;
        super.onDetachedFromWindow();
        PAGSurface pAGSurface = this.f35741c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.f35741c = null;
        }
        a();
    }

    @Override // hc.c
    public void onResume() {
        if (this.j) {
            setVisibility(4);
            setVisibility(0);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i9) {
        PAGSurface pAGSurface = this.f35741c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.f35741c = null;
        }
        PAGSurface pAGSurfaceFromSurfaceTexture = PAGSurface.FromSurfaceTexture(surfaceTexture, this.f35745g);
        this.f35741c = pAGSurfaceFromSurfaceTexture;
        this.f35740b.setSurface(pAGSurfaceFromSurfaceTexture);
        PAGSurface pAGSurface2 = this.f35741c;
        if (pAGSurface2 == null) {
            return;
        }
        pAGSurface2.clearAll();
        this.f35742d.update();
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f35739a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i7, i9);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f35740b.setSurface(null);
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f35739a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        PAGSurface pAGSurface = this.f35741c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
        post(new b(surfaceTexture));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i9) {
        PAGSurface pAGSurface = this.f35741c;
        if (pAGSurface != null) {
            pAGSurface.updateSize();
            this.f35741c.clearAll();
            this.f35742d.update();
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f35739a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i7, i9);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f35739a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z3) {
        super.onVisibilityAggregated(z3);
        a();
    }

    public void pause() {
        this.f35742d.cancel();
    }

    public void play() {
        this.f35740b.prepare();
        this.f35742d.a();
    }

    public void removeListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f35746h.remove(pAGViewListener);
        }
    }

    @Deprecated
    public void removePAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f35747i.remove(pAGFlushListener);
        }
    }

    public int repeatCount() {
        return this.f35742d.repeatCount();
    }

    public int scaleMode() {
        return this.f35740b.scaleMode();
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setCacheEnabled(boolean z3) {
        this.f35740b.setCacheEnabled(z3);
    }

    public void setCacheScale(float f5) {
        this.f35740b.setCacheScale(f5);
    }

    public void setComposition(PAGComposition pAGComposition) {
        this.f35743e = null;
        this.f35740b.setComposition(pAGComposition);
        this.f35742d.setProgress(this.f35740b.getProgress());
        if (this.j) {
            this.f35742d.setDuration(this.f35740b.duration());
        }
    }

    public void setMatrix(Matrix matrix) {
        this.f35740b.setMatrix(matrix);
    }

    public void setMaxFrameRate(float f5) {
        this.f35740b.setMaxFrameRate(f5);
    }

    public boolean setPath(String str) {
        PAGFile pAGFileLoad = (str == null || !str.startsWith("assets://")) ? PAGFile.Load(str) : PAGFile.Load(getContext().getAssets(), str.substring(9));
        setComposition(pAGFileLoad);
        this.f35743e = str;
        return pAGFileLoad != null;
    }

    public void setPathAsync(String str, PAGFile.LoadListener loadListener) {
        NativeTask.Run(new com.vungle.ads.b(6, this, str, loadListener));
    }

    public void setProgress(double d9) {
        this.f35740b.setProgress(d9);
        this.f35742d.setProgress(this.f35740b.getProgress());
        this.f35742d.update();
    }

    public void setRepeatCount(int i7) {
        this.f35742d.setRepeatCount(i7);
    }

    public void setScaleMode(int i7) {
        this.f35740b.setScaleMode(i7);
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        if (surfaceTextureListener == this) {
            super.setSurfaceTextureListener(surfaceTextureListener);
        } else {
            this.f35739a = surfaceTextureListener;
        }
    }

    public void setSync(boolean z3) {
        this.f35742d.setSync(z3);
    }

    public void setUseDiskCache(boolean z3) {
        this.f35740b.setUseDiskCache(z3);
    }

    public void setVideoEnabled(boolean z3) {
        this.f35740b.setVideoEnabled(z3);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        a();
    }

    public void stop() {
        this.f35742d.cancel();
    }

    public boolean useDiskCache() {
        return this.f35740b.useDiskCache();
    }

    public boolean videoEnabled() {
        return this.f35740b.videoEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, PAGFile.LoadListener loadListener) {
        setPath(str);
        if (loadListener != null) {
            loadListener.onLoad((PAGFile) this.f35740b.getComposition());
        }
    }

    private void a() {
        boolean z3 = this.f35744f && isShown();
        if (this.j == z3) {
            return;
        }
        this.j = z3;
        if (z3) {
            this.f35742d.setDuration(this.f35740b.duration());
            this.f35742d.update();
        } else {
            this.f35742d.setDuration(0L);
        }
    }

    public PAGView(Context context, EGLContext eGLContext) {
        super(context);
        this.f35743e = "";
        this.f35744f = false;
        this.f35745g = null;
        this.f35746h = new ArrayList();
        this.f35747i = new ArrayList();
        this.j = false;
        this.f35745g = eGLContext;
        b();
    }

    public PAGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f35743e = "";
        this.f35744f = false;
        this.f35745g = null;
        this.f35746h = new ArrayList();
        this.f35747i = new ArrayList();
        this.j = false;
        b();
    }

    public PAGView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f35743e = "";
        this.f35744f = false;
        this.f35745g = null;
        this.f35746h = new ArrayList();
        this.f35747i = new ArrayList();
        this.j = false;
        b();
    }
}
