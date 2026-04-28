package com.kwai.network.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class xf extends vf {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f23695w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f23696x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f23697y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public qd<ColorFilter, ColorFilter> f23698z;

    public xf(pc pcVar, yf yfVar) {
        super(pcVar, yfVar);
        this.f23695w = new Paint(3);
        this.f23696x = new Rect();
        this.f23697y = new Rect();
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        this.f23498u.a(t10, ahVar);
        if (t10 == tc.f23322x) {
            this.f23698z = ahVar == null ? null : new fe(ahVar);
        }
    }

    @Override // com.kwai.network.a.vf
    public void b(@NonNull Canvas canvas, Matrix matrix, int i7) {
        Bitmap bitmapG = g();
        if (bitmapG == null || bitmapG.isRecycled()) {
            return;
        }
        float fA = xg.a();
        this.f23695w.setAlpha(i7);
        qd<ColorFilter, ColorFilter> qdVar = this.f23698z;
        if (qdVar != null) {
            this.f23695w.setColorFilter(qdVar.f());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f23696x.set(0, 0, bitmapG.getWidth(), bitmapG.getHeight());
        this.f23697y.set(0, 0, (int) (bitmapG.getWidth() * fA), (int) (bitmapG.getHeight() * fA));
        canvas.drawBitmap(bitmapG, this.f23696x, this.f23697y, this.f23695w);
        canvas.restore();
    }

    @Nullable
    public final Bitmap g() {
        he heVar;
        qc qcVar;
        String str;
        Bitmap bitmapDecodeStream;
        String str2 = this.f23492o.f23814g;
        pc pcVar = this.f23491n;
        if (pcVar.getCallback() == null) {
            heVar = null;
        } else {
            he heVar2 = pcVar.f22996f;
            if (heVar2 != null) {
                Drawable.Callback callback = pcVar.getCallback();
                Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                if ((context != null || heVar2.f22271a != null) && !heVar2.f22271a.equals(context)) {
                    pcVar.f22996f.a();
                    pcVar.f22996f = null;
                }
            }
            if (pcVar.f22996f == null) {
                pcVar.f22996f = new he(pcVar.getCallback(), pcVar.f22997g, pcVar.f22998h, pcVar.f22992b.f22836d);
            }
            heVar = pcVar.f22996f;
        }
        if (heVar == null || (qcVar = heVar.f22274d.get(str2)) == null) {
            return null;
        }
        Bitmap bitmap = qcVar.f23099c;
        if (bitmap != null) {
            return bitmap;
        }
        jc jcVar = heVar.f22273c;
        if (jcVar != null) {
            Bitmap bitmapA = jcVar.a(qcVar);
            if (bitmapA == null) {
                return bitmapA;
            }
            heVar.a(str2, bitmapA);
            return bitmapA;
        }
        String str3 = qcVar.f23098b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (str3.startsWith("data:") && str3.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                bitmapDecodeStream = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                return heVar.a(str2, bitmapDecodeStream);
            } catch (IllegalArgumentException e2) {
                e = e2;
                str = "data URL did not have correct base64 format.";
                Log.w("LOTTIE", str, e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(heVar.f22272b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            bitmapDecodeStream = BitmapFactory.decodeStream(heVar.f22271a.getAssets().open(heVar.f22272b + str3), null, options);
            return heVar.a(str2, bitmapDecodeStream);
        } catch (IOException e10) {
            e = e10;
            str = "Unable to open asset.";
            Log.w("LOTTIE", str, e);
            return null;
        }
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f23490m.set(matrix);
        this.f23490m.preConcat(this.f23498u.a());
        if (g() != null) {
            rectF.set(rectF.left, rectF.top, Math.min(rectF.right, r6.getWidth()), Math.min(rectF.bottom, r6.getHeight()));
            this.f23490m.mapRect(rectF);
        }
    }
}
