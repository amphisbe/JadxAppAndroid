package R5;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7039d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference f7041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public W5.d f7042g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f7036a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M5.b f7037b = new M5.b(this, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7040e = true;

    public i(h hVar) {
        this.f7041f = new WeakReference(null);
        this.f7041f = new WeakReference(hVar);
    }

    public final void a(String str) {
        TextPaint textPaint = this.f7036a;
        this.f7038c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.f7039d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.f7040e = false;
    }

    public final void b(W5.d dVar, Context context) {
        if (this.f7042g != dVar) {
            this.f7042g = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f7036a;
                M5.b bVar = this.f7037b;
                dVar.f(context, textPaint, bVar);
                h hVar = (h) this.f7041f.get();
                if (hVar != null) {
                    textPaint.drawableState = hVar.getState();
                }
                dVar.e(context, textPaint, bVar);
                this.f7040e = true;
            }
            h hVar2 = (h) this.f7041f.get();
            if (hVar2 != null) {
                hVar2.a();
                hVar2.onStateChange(hVar2.getState());
            }
        }
    }
}
