package p0;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: p0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4179h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f35770i = new Object();
    public static volatile C4179h j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f35771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r.f f35772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f35773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f35774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4176e f35775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC4178g f35776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f35777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4174c f35778h;

    public C4179h(C4185n c4185n) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f35771a = reentrantReadWriteLock;
        this.f35773c = 3;
        InterfaceC4178g interfaceC4178g = c4185n.f35802a;
        this.f35776f = interfaceC4178g;
        int i7 = c4185n.f35803b;
        this.f35777g = i7;
        this.f35778h = c4185n.f35804c;
        this.f35774d = new Handler(Looper.getMainLooper());
        this.f35772b = new r.f(0);
        C4176e c4176e = new C4176e(this);
        this.f35775e = c4176e;
        reentrantReadWriteLock.writeLock().lock();
        if (i7 == 0) {
            try {
                this.f35773c = 0;
            } catch (Throwable th) {
                this.f35771a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                interfaceC4178g.a(new C4175d(c4176e));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static C4179h a() {
        C4179h c4179h;
        synchronized (f35770i) {
            try {
                c4179h = j;
                if (!(c4179h != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return c4179h;
    }

    public final int b() {
        this.f35771a.readLock().lock();
        try {
            return this.f35773c;
        } finally {
            this.f35771a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f35777g == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f35771a.writeLock().lock();
        try {
            if (this.f35773c == 0) {
                return;
            }
            this.f35773c = 0;
            this.f35771a.writeLock().unlock();
            C4176e c4176e = this.f35775e;
            C4179h c4179h = (C4179h) c4176e.f35769c;
            try {
                c4179h.f35776f.a(new C4175d(c4176e));
            } catch (Throwable th) {
                c4179h.d(th);
            }
        } finally {
            this.f35771a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f35771a.writeLock().lock();
        try {
            this.f35773c = 2;
            arrayList.addAll(this.f35772b);
            this.f35772b.clear();
            this.f35771a.writeLock().unlock();
            this.f35774d.post(new J.a(arrayList, this.f35773c, th));
        } catch (Throwable th2) {
            this.f35771a.writeLock().unlock();
            throw th2;
        }
    }

    public final CharSequence e(CharSequence charSequence, int i7, int i9) {
        int iCharCount;
        r[] rVarArr;
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        L.f.b("start should be <= than end", i7 <= i9);
        t tVar = null;
        if (charSequence == null) {
            return null;
        }
        L.f.b("start should be < than charSequence length", i7 <= charSequence.length());
        L.f.b("end should be < than charSequence length", i9 <= charSequence.length());
        if (charSequence.length() == 0 || i7 == i9) {
            return charSequence;
        }
        androidx.viewpager.widget.b bVar = (androidx.viewpager.widget.b) this.f35775e.f35767a;
        bVar.getClass();
        boolean z3 = charSequence instanceof q;
        if (z3) {
            ((q) charSequence).a();
        }
        if (z3) {
            tVar = new t((Spannable) charSequence);
        } else {
            try {
                if (charSequence instanceof Spannable) {
                    tVar = new t((Spannable) charSequence);
                } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i7 - 1, i9 + 1, r.class) <= i9) {
                    tVar = new t(charSequence);
                }
            } finally {
                if (z3) {
                    ((q) charSequence).b();
                }
            }
        }
        if (tVar != null && (rVarArr = (r[]) tVar.f35815b.getSpans(i7, i9, r.class)) != null && rVarArr.length > 0) {
            for (r rVar : rVarArr) {
                int spanStart = tVar.f35815b.getSpanStart(rVar);
                int spanEnd = tVar.f35815b.getSpanEnd(rVar);
                if (spanStart != i9) {
                    tVar.removeSpan(rVar);
                }
                i7 = Math.min(spanStart, i7);
                i9 = Math.max(spanEnd, i9);
            }
        }
        if (i7 != i9 && i7 < charSequence.length()) {
            C4183l c4183l = new C4183l((C4186o) ((Y1.h) bVar.f10326b).f8620d);
            int iCodePointAt = Character.codePointAt(charSequence, i7);
            int i10 = 0;
            t tVar2 = tVar;
            loop1: while (true) {
                iCharCount = i7;
                while (i7 < i9 && i10 < Integer.MAX_VALUE) {
                    int iA = c4183l.a(iCodePointAt);
                    if (iA == 1) {
                        iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                        if (iCharCount < i9) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        }
                        i7 = iCharCount;
                    } else if (iA == 2) {
                        i7 += Character.charCount(iCodePointAt);
                        if (i7 < i9) {
                            iCodePointAt = Character.codePointAt(charSequence, i7);
                        }
                    } else if (iA == 3) {
                        if (!bVar.m(charSequence, iCharCount, i7, c4183l.f35790d.f35806b)) {
                            if (tVar2 == null) {
                                tVar2 = new t((Spannable) new SpannableString(charSequence));
                            }
                            tVar2.setSpan(new r(c4183l.f35790d.f35806b), iCharCount, i7, 33);
                            i10++;
                        }
                    }
                }
                break loop1;
            }
            if (c4183l.f35787a == 2 && c4183l.f35789c.f35806b != null && ((c4183l.f35792f > 1 || c4183l.c()) && i10 < Integer.MAX_VALUE && !bVar.m(charSequence, iCharCount, i7, c4183l.f35789c.f35806b))) {
                if (tVar2 == null) {
                    tVar2 = new t(charSequence);
                }
                tVar2.setSpan(new r(c4183l.f35789c.f35806b), iCharCount, i7, 33);
            }
            if (tVar2 != null) {
                Spannable spannable = tVar2.f35815b;
                if (z3) {
                    ((q) charSequence).b();
                }
                return spannable;
            }
            if (!z3) {
                return charSequence;
            }
        } else if (!z3) {
            return charSequence;
        }
        return charSequence;
    }

    public final void f(AbstractC4177f abstractC4177f) {
        L.f.d(abstractC4177f, "initCallback cannot be null");
        this.f35771a.writeLock().lock();
        try {
            if (this.f35773c == 1 || this.f35773c == 2) {
                this.f35774d.post(new J.a(Arrays.asList(abstractC4177f), this.f35773c, (Throwable) null));
            } else {
                this.f35772b.add(abstractC4177f);
            }
            this.f35771a.writeLock().unlock();
        } catch (Throwable th) {
            this.f35771a.writeLock().unlock();
            throw th;
        }
    }
}
