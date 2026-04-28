package com.kwai.network.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import c0.RunnableC1022d;
import com.applovin.impl.N;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes3.dex */
public class ll extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f22651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f22652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f22653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile float f22654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile float f22655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile int f22656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile int f22657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f22658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Thread f22659i;
    public volatile int j;
    public volatile int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile byte[] f22660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile long f22661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile Movie f22662n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f22663o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f22664p;

    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (ll.this.f22651a && ll.this.getVisibility() == 0 && ll.this.f22662n != null) {
                ll llVar = ll.this;
                if (llVar.f22651a) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    options.inPurgeable = true;
                    options.inInputShareable = true;
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(llVar.f22660l, 0, llVar.f22660l.length, options);
                    llVar.j = options.outWidth;
                    llVar.k = options.outHeight;
                }
                ll.this.e();
                ll.this.postInvalidate();
                try {
                    Thread.sleep(ll.this.f22658h);
                } catch (Exception unused) {
                }
            }
            ll.this.f22662n = null;
            ll.this.f22661m = -1L;
        }
    }

    public ll(Context context) {
        super(context);
        this.f22651a = false;
        this.f22652b = 0;
        this.f22653c = 0;
        this.f22654d = 1.0f;
        this.f22655e = 1.0f;
        this.f22656f = 0;
        this.f22657g = 0;
        this.f22658h = 33L;
        this.f22659i = null;
        this.j = 0;
        this.k = 0;
        this.f22660l = null;
        this.f22661m = -1L;
        this.f22663o = false;
        this.f22664p = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.f22660l);
        Bitmap bitmap = (Bitmap) new SoftReference(BitmapFactory.decodeStream(byteArrayInputStream, null, new BitmapFactory.Options())).get();
        try {
            byteArrayInputStream.close();
        } catch (IOException unused) {
        }
        if (bitmap != null) {
            post(new RunnableC1022d(17, this, bitmap));
        }
    }

    public void d() {
        b();
        this.f22662n = Movie.decodeByteArray(this.f22660l, 0, this.f22660l.length);
        if (this.f22659i != null || this.f22660l == null) {
            return;
        }
        synchronized (this.f22652b) {
            try {
                if (this.f22659i == null) {
                    a aVar = new a();
                    this.f22659i = aVar;
                    aVar.setDaemon(true);
                    this.f22659i.start();
                }
            } finally {
            }
        }
    }

    public final void e() {
        try {
            synchronized (this.f22653c) {
                try {
                    if (this.f22662n != null) {
                        long jDuration = this.f22662n.duration();
                        if (jDuration < this.f22658h) {
                            this.f22662n.setTime(0);
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (this.f22661m < 0) {
                                this.f22661m = jCurrentTimeMillis;
                            }
                            this.f22662n.setTime((int) ((jCurrentTimeMillis - this.f22661m) % jDuration));
                        }
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f22663o = true;
        if (this.f22651a) {
            if (this.f22662n == null) {
                d();
            }
        } else {
            if (this.f22664p) {
                return;
            }
            c();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22663o = false;
        a();
        this.f22656f = 0;
        this.f22657g = 0;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f22651a) {
            a(canvas);
        } else {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i7) {
        super.onVisibilityChanged(view, i7);
    }

    public void setImageData(byte[] bArr) {
        a(bArr, 0, 0);
    }

    public void a() {
        Thread thread = this.f22659i;
        if (thread != null) {
            thread.interrupt();
            this.f22659i = null;
        }
        try {
            synchronized (this.f22653c) {
                try {
                    if (this.f22662n != null) {
                        this.f22662n = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    public void b() {
        int height;
        if (this.f22656f > 0 && this.f22657g > 0 && this.j != 0 && this.k != 0) {
            this.f22654d = this.f22656f / this.j;
            height = this.f22657g;
        } else {
            if (this.j == 0 || this.k == 0 || getWidth() <= 0) {
                return;
            }
            this.f22654d = getWidth() / this.j;
            height = getHeight();
        }
        this.f22655e = height / this.k;
    }

    public final void c() {
        if (this.f22660l != null) {
            try {
                a(new B(this, 0));
            } catch (Exception e2) {
                String strL = N.l(e2, new StringBuilder("submit Exception "));
                d0 d0Var = (d0) ServiceManager.get(d0.class);
                if (d0Var != null) {
                    d0Var.a("KSImageView", strL);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Bitmap bitmap) {
        setImageBitmap(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e2) {
            String strL = N.l(e2, new StringBuilder("set bitmap exception "));
            d0 d0Var = (d0) ServiceManager.get(d0.class);
            if (d0Var != null) {
                d0Var.a("KSImageView", strL);
            }
        }
    }

    public final void a(Canvas canvas) {
        try {
            synchronized (this.f22653c) {
                try {
                    if (this.f22662n != null) {
                        b();
                        canvas.save();
                        canvas.scale(this.f22654d, this.f22655e);
                        e();
                        this.f22662n.draw(canvas, 0.0f, 0.0f);
                        canvas.restore();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void a(Runnable runnable) {
        f0 f0Var = (f0) ServiceManager.get(f0.class);
        if (f0Var != null) {
            f0Var.d().submit(new RunnableC1022d(16, this, runnable));
        }
    }

    public void a(byte[] bArr, int i7, int i9) {
        this.f22660l = bArr;
        this.f22657g = i9;
        this.f22656f = i7;
        a();
        boolean z3 = false;
        if (bArr.length > 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70) {
            z3 = true;
        }
        this.f22651a = z3;
        if (this.f22651a) {
            if (this.f22662n == null && this.f22663o) {
                d();
                return;
            }
            return;
        }
        if (this.f22663o) {
            this.f22664p = true;
            c();
        }
    }
}
