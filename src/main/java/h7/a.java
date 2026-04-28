package H7;

import B8.c;
import F2.f;
import G7.j;
import I7.g;
import Q7.h;
import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Collections;
import java.util.Iterator;
import n4.C4019d;
import r6.C4350b;
import v7.i;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3844a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AudioManager f3846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3849f;

    public a(Handler handler, Context context, c cVar, f fVar) {
        super(handler);
        this.f3845b = context;
        this.f3846c = (AudioManager) context.getSystemService("audio");
        this.f3848e = cVar;
        this.f3849f = fVar;
    }

    public final float a() {
        switch (this.f3844a) {
            case 0:
                AudioManager audioManager = this.f3846c;
                int streamVolume = audioManager.getStreamVolume(3);
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                ((c) this.f3848e).getClass();
                if (streamMaxVolume <= 0 || streamVolume <= 0) {
                    return 0.0f;
                }
                float f5 = streamVolume / streamMaxVolume;
                if (f5 > 1.0f) {
                    return 1.0f;
                }
                return f5;
            case 1:
                AudioManager audioManager2 = this.f3846c;
                int streamVolume2 = audioManager2.getStreamVolume(3);
                int streamMaxVolume2 = audioManager2.getStreamMaxVolume(3);
                ((C4350b) this.f3848e).getClass();
                if (streamMaxVolume2 <= 0 || streamVolume2 <= 0) {
                    return 0.0f;
                }
                float f10 = streamVolume2 / streamMaxVolume2;
                if (f10 > 1.0f) {
                    return 1.0f;
                }
                return f10;
            default:
                AudioManager audioManager3 = this.f3846c;
                int streamVolume3 = audioManager3.getStreamVolume(3);
                int streamMaxVolume3 = audioManager3.getStreamMaxVolume(3);
                ((C4019d) this.f3848e).getClass();
                if (streamMaxVolume3 <= 0 || streamVolume3 <= 0) {
                    return 0.0f;
                }
                float f11 = streamVolume3 / streamMaxVolume3;
                if (f11 > 1.0f) {
                    return 1.0f;
                }
                return f11;
        }
    }

    public final void b() {
        switch (this.f3844a) {
            case 0:
                float f5 = this.f3847d;
                f fVar = (f) this.f3849f;
                fVar.f2915b = f5;
                if (((I7.c) fVar.f2918e) == null) {
                    fVar.f2918e = I7.c.f4082c;
                }
                Iterator it = Collections.unmodifiableCollection(((I7.c) fVar.f2918e).f4084b).iterator();
                while (it.hasNext()) {
                    K7.a aVar = ((j) it.next()).f3300e;
                    g.f4091a.a(aVar.g(), "setDeviceVolume", Float.valueOf(f5), aVar.f4732b);
                }
                break;
            case 1:
                float f10 = this.f3847d;
                f fVar2 = (f) this.f3849f;
                fVar2.f2915b = f10;
                if (((S7.c) fVar2.f2918e) == null) {
                    fVar2.f2918e = S7.c.f7318c;
                }
                Iterator it2 = Collections.unmodifiableCollection(((S7.c) fVar2.f2918e).f7320b).iterator();
                while (it2.hasNext()) {
                    K7.a aVar2 = ((h) it2.next()).f6745e;
                    S7.g.f7324a.a(aVar2.g(), "setDeviceVolume", Float.valueOf(f10), aVar2.f4732b);
                }
                break;
            default:
                float f11 = this.f3847d;
                f fVar3 = (f) this.f3849f;
                fVar3.f2915b = f11;
                if (((y7.c) fVar3.f2918e) == null) {
                    fVar3.f2918e = y7.c.f39776c;
                }
                Iterator it3 = Collections.unmodifiableCollection(((y7.c) fVar3.f2918e).f39778b).iterator();
                while (it3.hasNext()) {
                    A7.a aVar3 = ((i) it3.next()).f38338e;
                    y7.h.f39786a.a(aVar3.f(), "setDeviceVolume", Float.valueOf(f11), aVar3.f238a);
                }
                break;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        int i7 = this.f3844a;
        super.onChange(z3);
        float fA = a();
        switch (i7) {
            case 0:
                if (fA != this.f3847d) {
                    this.f3847d = fA;
                    b();
                }
                break;
            case 1:
                if (fA != this.f3847d) {
                    this.f3847d = fA;
                    b();
                }
                break;
            default:
                if (fA != this.f3847d) {
                    this.f3847d = fA;
                    b();
                }
                break;
        }
    }

    public a(Handler handler, Context context, C4019d c4019d, f fVar) {
        super(handler);
        this.f3845b = context;
        this.f3846c = (AudioManager) context.getSystemService("audio");
        this.f3848e = c4019d;
        this.f3849f = fVar;
    }

    public a(Handler handler, Context context, C4350b c4350b, f fVar) {
        super(handler);
        this.f3845b = context;
        this.f3846c = (AudioManager) context.getSystemService("audio");
        this.f3848e = c4350b;
        this.f3849f = fVar;
    }
}
