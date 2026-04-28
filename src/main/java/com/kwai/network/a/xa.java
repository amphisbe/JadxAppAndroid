package com.kwai.network.a;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class xa {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23684d = "xa";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile xa f23685e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile ya f23686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ab f23687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ha f23688c = new ia();

    public static xa a() {
        if (f23685e == null) {
            synchronized (xa.class) {
                try {
                    if (f23685e == null) {
                        f23685e = new xa();
                    }
                } finally {
                }
            }
        }
        return f23685e;
    }

    public synchronized void a(ya yaVar) {
        try {
            if (yaVar == null) {
                throw new IllegalArgumentException("ImageLoader configuration can not be initialized with null");
            }
            if (this.f23686a == null) {
                cc.a("Initialize ImageLoader with configuration", new Object[0]);
                this.f23687b = new ab(yaVar);
                this.f23686a = yaVar;
            } else {
                cc.c("Try to initialize ImageLoader which had already been initialized before. To re-init ImageLoader with new configuration call ImageLoader.destroy() at first.", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Handler a(wa waVar) {
        Handler handler = waVar.f23609r;
        if (waVar.f23610s) {
            return null;
        }
        return (handler == null && Looper.myLooper() == Looper.getMainLooper()) ? new Handler() : handler;
    }

    public void a(String str, vb vbVar, wa waVar, ha haVar, zb zbVar) {
        if (this.f23686a == null) {
            throw new IllegalStateException("ImageLoader must be init with configuration before using");
        }
        if (vbVar == null) {
            throw new IllegalArgumentException("Wrong arguments were passed to displayImage() method (ImageView reference must not be null)");
        }
        if (haVar == null) {
            haVar = this.f23688c;
        }
        ha haVar2 = haVar;
        if (waVar == null) {
            waVar = this.f23686a.f23767s;
        }
        if (TextUtils.isEmpty(str)) {
            this.f23687b.f21736e.remove(Integer.valueOf(vbVar.b()));
            haVar2.b(str, vbVar.d());
            if (waVar.f23598e == null && waVar.f23595b == 0) {
                vbVar.a((Drawable) null);
            } else {
                Resources resources = this.f23686a.f23751a;
                int i7 = waVar.f23595b;
                vbVar.a(i7 != 0 ? resources.getDrawable(i7) : waVar.f23598e);
            }
            haVar2.a(str, vbVar.d(), (ga) null);
            return;
        }
        ib ibVarA = bc.a(vbVar, this.f23686a.a());
        String str2 = str + "_" + ibVarA.f22343a + TextureRenderKeys.KEY_IS_X + ibVarA.f22344b;
        this.f23687b.f21736e.put(Integer.valueOf(vbVar.b()), str2);
        haVar2.b(str, vbVar.d());
        ga gaVarA = this.f23686a.f23763o.a(str2);
        if (gaVarA != null && gaVarA.a()) {
            cc.a("Load image from memory cache [%s]", str2);
            if (waVar.f23607p != null) {
                ab abVar = this.f23687b;
                ReentrantLock reentrantLock = abVar.f21737f.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    abVar.f21737f.put(str, reentrantLock);
                }
                eb ebVar = new eb(this.f23687b, gaVarA, new bb(str, vbVar, ibVarA, str2, waVar, haVar2, zbVar, reentrantLock), a(waVar));
                if (waVar.f23610s) {
                    ebVar.run();
                    return;
                }
                ab abVar2 = this.f23687b;
                abVar2.a();
                abVar2.f21734c.execute(ebVar);
                return;
            }
            sb sbVar = waVar.f23608q;
            jb jbVar = jb.NETWORK;
            sbVar.getClass();
            vbVar.a(gaVarA.f22155a);
            haVar2.a(str, vbVar.d(), gaVarA);
            return;
        }
        if (waVar.f23597d == null && waVar.f23594a == 0) {
            if (waVar.f23600g) {
                vbVar.a((Drawable) null);
            }
        } else {
            Resources resources2 = this.f23686a.f23751a;
            int i9 = waVar.f23594a;
            vbVar.a(i9 != 0 ? resources2.getDrawable(i9) : waVar.f23597d);
        }
        ab abVar3 = this.f23687b;
        ReentrantLock reentrantLock2 = abVar3.f21737f.get(str);
        if (reentrantLock2 == null) {
            reentrantLock2 = new ReentrantLock();
            abVar3.f21737f.put(str, reentrantLock2);
        }
        db dbVar = new db(this.f23687b, new bb(str, vbVar, ibVarA, str2, waVar, haVar2, zbVar, reentrantLock2), a(waVar));
        if (waVar.f23610s) {
            dbVar.run();
        } else {
            ab abVar4 = this.f23687b;
            abVar4.f21735d.execute(new za(abVar4, dbVar));
        }
    }
}
