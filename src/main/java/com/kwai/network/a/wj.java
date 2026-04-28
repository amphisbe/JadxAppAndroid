package com.kwai.network.a;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.cl;
import com.kwai.network.a.qj;
import com.kwai.network.a.sh;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class wj extends xj<a> implements ui, cl.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final FrameLayout f23646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final kl f23647i;

    @NonNull
    public final rl j;

    @NonNull
    public final mi k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final ii f23648l;

    public static final class a extends aj {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f23649f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f23650g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f23651h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f23652i;
        public String j;
        public String k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f23653l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f23654m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f23655n;
    }

    public wj(@NonNull qj.b<a> bVar) {
        super(bVar);
        this.f23646h = new FrameLayout(this.f23119c.f23131g.f22311b);
        this.f23647i = new kl(this.f23119c.f23131g.f22311b);
        rl rlVar = new rl(this.f23119c.f23131g.f22311b);
        this.j = rlVar;
        mi miVar = new mi(rlVar);
        this.k = miVar;
        ii iiVar = new ii(this, (el) a(el.class));
        this.f23648l = iiVar;
        miVar.a((cl) a(cl.class));
        miVar.a(iiVar);
        miVar.a((bl) a(bl.class));
    }

    @Override // com.kwai.network.a.qj
    public void a(int i7, int i9) {
        nj njVar = this.f23118b;
        int i10 = this.f23119c.f23130f.f22092f;
        njVar.f22859a = u8.a(i10, i10, i7);
        nj njVar2 = this.f23118b;
        int i11 = this.f23119c.f23130f.f22091e;
        njVar2.f22860b = u8.a(i11, i11, i9);
        nj njVar3 = this.f23118b;
        njVar3.f22859a = u8.b(njVar3.f22859a, this.f23119c.f23130f.f22094h);
        nj njVar4 = this.f23118b;
        njVar4.f22860b = u8.b(njVar4.f22860b, this.f23119c.f23130f.f22093g);
    }

    public final void c(boolean z3) {
        float f5 = z3 ? 0.0f : 1.0f;
        mi miVar = this.k;
        miVar.getClass();
        try {
            cl clVar = miVar.f22736b;
            if (clVar != null) {
                clVar.a(f5, f5);
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(miVar.f22738d, "media setVolume failed", e2);
        }
    }

    @Override // com.kwai.network.a.ui
    public void e() {
        if (TextUtils.isEmpty(((a) this.f23119c.f23125a).f23653l)) {
            return;
        }
        this.f23647i.setVisibility(8);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.kwai.network.a.qj
    public void f() {
        a aVar = (a) this.f23119c.f23125a;
        this.j.setOpaque(aVar.f23655n);
        c(aVar.f23649f);
        this.j.setAlpha(aVar.f21748b);
        this.j.setDispatchEventService(this.f23648l);
        this.j.setLogService((bl) ((yk) this.f23119c.f23132h).a(bl.class));
        ji jiVar = this.j.f23211d;
        if (!jiVar.f22450b.contains(this)) {
            jiVar.f22450b.add(this);
        }
        li liVar = this.j.f23215h;
        if (!liVar.f22649a.contains(this)) {
            liVar.f22649a.add(this);
        }
        rl rlVar = this.j;
        mi miVar = this.k;
        a aVar2 = (a) this.f23119c.f23125a;
        rlVar.getClass();
        if (!TextUtils.isEmpty(aVar2.j) || !TextUtils.isEmpty(aVar2.k)) {
            rlVar.f23208a = aVar2;
            rlVar.setSurfaceTextureListener(rlVar);
            rlVar.f23212e.f22208b = aVar2.f23650g;
            ki kiVar = rlVar.f23214g;
            kiVar.f22534b = aVar2.f23652i;
            kiVar.f22535c = (int) aVar2.f23651h;
            rlVar.f23209b.f22736b = miVar;
        }
        Drawable drawable = aVar.f21750d;
        if (drawable != null) {
            this.f23646h.setBackground(drawable);
        }
        this.f23647i.setScaleType(ImageView.ScaleType.CENTER_CROP);
        al alVar = (al) ((yk) this.f23119c.f23132h).a(al.class);
        el elVar = (el) ((yk) this.f23119c.f23132h).a(el.class);
        if (alVar != null && !TextUtils.isEmpty(aVar.f23653l)) {
            alVar.a(aVar.f23653l, this.f23647i);
        }
        qj.b<T> bVar = this.f23119c;
        if (bVar.f23127c == null || elVar == null) {
            return;
        }
        new ArrayList();
        qj.b<T> bVar2 = this.f23119c;
        ej ejVar = bVar2.f23127c;
    }

    @Override // com.kwai.network.a.xj
    @NonNull
    public View k() {
        return this.f23646h;
    }

    @Override // com.kwai.network.a.xj
    public void l() {
        if (TextUtils.isEmpty(((a) this.f23119c.f23125a).f23653l)) {
            kl klVar = this.f23647i;
            nj njVar = this.f23118b;
            u8.a(klVar, njVar.f22859a, njVar.f22860b);
        } else {
            u8.a(this.j);
            u8.a(this.f23647i);
        }
        qj.b<T> bVar = this.f23119c;
        String str = ((a) bVar.f23125a).f23653l;
        al alVar = (al) ((yk) bVar.f23132h).a(al.class);
        if (alVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        alVar.a(str, (Drawable) null, (Drawable) null, new vj(this));
    }

    @Override // com.kwai.network.a.cl.f
    public void a(cl clVar, int i7, int i9) {
        nj njVar = new nj();
        njVar.f22859a = clVar.f();
        njVar.f22860b = clVar.c();
        a(((a) this.f23119c.f23125a).f23654m, this.j, this.f23118b, njVar);
    }

    public final void a(int i7, @NonNull View view, @NonNull nj njVar, @NonNull nj njVar2) {
        sh.a aVarA;
        cj cjVar = this.f23119c.f23130f.f22090d;
        int i9 = njVar.f22859a - (cjVar.f21891c + cjVar.f21890b);
        njVar.f22859a = i9;
        njVar.f22860b -= cjVar.f21889a + cjVar.f21892d;
        njVar.f22859a = Math.max(i9, 0);
        njVar.f22860b = Math.max(njVar.f22860b, 0);
        ArrayList<sh> arrayList = new ArrayList();
        arrayList.add(new uh());
        arrayList.add(new th());
        arrayList.add(new vh());
        if (njVar.f22859a <= 0 || njVar.f22860b <= 0 || njVar2.f22859a <= 0 || njVar2.f22860b <= 0) {
            aVarA = null;
        } else {
            for (sh shVar : arrayList) {
                if (shVar.a() == i7) {
                    aVarA = shVar.a(njVar, njVar2);
                    break;
                }
            }
            aVarA = null;
        }
        if (aVarA != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                nj njVar3 = aVarA.f23253a;
                marginLayoutParams.width = njVar3.f22859a;
                marginLayoutParams.height = njVar3.f22860b;
                marginLayoutParams.setMarginStart(aVarA.f23254b.f22365b);
                marginLayoutParams.topMargin = aVarA.f23254b.f22364a;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.kwai.network.a.qj
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable g2 g2Var) {
        if (!a(list)) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "VIDEO_PLAY":
                this.k.start();
                return true;
            case "VIDEO_PAUSE":
                this.k.b();
                return true;
            case "VIDEO_RESET":
                this.k.a(0L);
                this.k.b();
                return true;
            case "VIDEO_REPLAY":
                this.k.a(0L);
                this.k.start();
                return true;
            case "VIDEO_SOUND_TURN_OFF":
                c(true);
                return true;
            case "VIDEO_SOUND_TURN_ON":
                c(false);
                return true;
            default:
                u8.b((bl) ((yk) this.f23119c.f23132h).a(bl.class), "VideoItemNode 无法识别的type类型 ".concat(str));
                return true;
        }
    }

    @Override // com.kwai.network.a.xj, com.kwai.network.a.qj
    public void a(@NonNull ViewGroup viewGroup) {
        FrameLayout frameLayout;
        View view;
        if (TextUtils.isEmpty(((a) this.f23119c.f23125a).f23653l)) {
            frameLayout = this.f23646h;
            view = this.j;
        } else {
            u8.a(this, this.f23646h, this.j);
            frameLayout = this.f23646h;
            view = this.f23647i;
        }
        u8.a(this, frameLayout, view);
        u8.a(this, viewGroup, d());
    }
}
