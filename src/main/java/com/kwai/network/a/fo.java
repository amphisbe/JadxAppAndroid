package com.kwai.network.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.vi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class fo extends ao {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public List<o1> f22099d;

    public class a extends rm {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ xh f22100a;

        public a(fo foVar, xh xhVar) {
            this.f22100a = xhVar;
        }

        @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator != null) {
                animator.removeAllListeners();
            }
            qj<?> qjVar = this.f22100a.f23706b;
            if (qjVar != null) {
                qjVar.a(qjVar.f23121e);
            }
        }
    }

    public class b extends rm {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ln f22101a;

        public b(fo foVar, ln lnVar) {
            this.f22101a = lnVar;
        }

        @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator != null) {
                animator.removeAllListeners();
            }
            this.f22101a.a(4);
        }
    }

    public class c extends rm {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ln f22102a;

        public c(fo foVar, ln lnVar) {
            this.f22102a = lnVar;
        }

        @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f22102a.a(0);
        }
    }

    public fo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        super(ulVar, map);
    }

    @NonNull
    public final Animator a(@NonNull ln lnVar, @NonNull ln lnVar2, long j) {
        AnimatorSet animatorSet = new AnimatorSet();
        lnVar2.d();
        View viewC = lnVar.c();
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC, (Property<View, Float>) property, 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new b(this, lnVar));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(lnVar2.c(), (Property<View, Float>) property, 0.0f, 1.0f);
        objectAnimatorOfFloat2.addListener(new c(this, lnVar2));
        animatorSet.setDuration(j);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    @Override // com.kwai.network.a.io
    public void a() {
        int i7;
        Iterator<o1> it;
        int i9;
        ArrayList arrayList;
        ln lnVar;
        ln lnVar2;
        String str;
        ObjectAnimator objectAnimatorOfFloat;
        int i10 = 4;
        int i11 = 0;
        if (this.f22099d == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        gc.a("ADBrowserLogger", "ADSceneShareTransitionmSceneShareTransitionModels:" + u8.c(this.f22099d));
        Iterator<o1> it2 = this.f22099d.iterator();
        while (it2.hasNext()) {
            o1 next = it2.next();
            if (next != null) {
                long j = next.f22886c;
                int i12 = next.f22884a;
                int i13 = next.f22885b;
                if (!jn.b(i12) || !jn.b(i13) || !this.f21754a.containsKey(Integer.valueOf(i12)) || !this.f21754a.containsKey(Integer.valueOf(i13))) {
                    i7 = i11;
                    it = it2;
                    i9 = i10;
                    arrayList = arrayList2;
                    gc.c("ADBrowserLogger", "ADSceneShareTransition sceneKey无效 sceneShareTransitionModel：" + u8.a(next));
                    arrayList2 = arrayList;
                    i10 = i9;
                    i11 = i7;
                    it2 = it;
                    break;
                }
                ln lnVar3 = this.f21754a.get(Integer.valueOf(i12));
                ln lnVar4 = this.f21754a.get(Integer.valueOf(i13));
                if (lnVar3 != null && lnVar4 != null) {
                    xh xhVarJ = lnVar3.j();
                    y2 y2VarG = lnVar4.g();
                    if (xhVarJ != null && y2VarG != null) {
                        lnVar4.a(xhVarJ, lnVar3.h());
                        lnVar4.a(i11);
                        lnVar3.a(i10);
                        Context context = this.f21755b.f23417a;
                        nj njVar = new nj();
                        njVar.f22859a = xhVarJ.f23707c;
                        njVar.f22860b = xhVarJ.f23708d;
                        HashMap map = new HashMap();
                        new wh().a(context, new ik().a(context, xhVarJ.f23709e, njVar, y2VarG, map));
                        qj<?> qjVar = xhVarJ.f23706b;
                        fl flVar = qjVar == null ? null : (fl) ((yk) qjVar.f23119c.f23132h).a(fl.class);
                        Map<Integer, qj<?>> mapA = flVar == null ? null : flVar.a();
                        ArrayList<vi> arrayList3 = new ArrayList();
                        if (u8.a(mapA) && u8.a(map)) {
                            Iterator<Map.Entry<Integer, qj<?>>> it3 = mapA.entrySet().iterator();
                            while (it3.hasNext()) {
                                Map.Entry<Integer, qj<?>> next2 = it3.next();
                                HashMap map2 = map;
                                if (map2.get(next2.getKey()) != null) {
                                    qj<?> value = next2.getValue();
                                    qj qjVar2 = (qj) map2.get(next2.getKey());
                                    if (value != null && qjVar2 != null) {
                                        T t10 = value.f23119c.f23125a;
                                        T t11 = qjVar2.f23119c.f23125a;
                                        float f5 = t10.f21748b;
                                        Iterator<Map.Entry<Integer, qj<?>>> it4 = it3;
                                        float f10 = t11.f21748b;
                                        boolean z3 = f5 != f10;
                                        Rect rect = value.f23117a;
                                        Iterator<o1> it5 = it2;
                                        int i14 = rect.left;
                                        ln lnVar5 = lnVar3;
                                        Rect rect2 = qjVar2.f23117a;
                                        ln lnVar6 = lnVar4;
                                        boolean z7 = (i14 == rect2.left && rect.top == rect2.top) ? false : true;
                                        nj njVar2 = value.f23118b;
                                        int i15 = njVar2.f22859a;
                                        nj njVar3 = qjVar2.f23118b;
                                        ArrayList arrayList4 = arrayList2;
                                        boolean z10 = (i15 == njVar3.f22859a && njVar2.f22860b == njVar3.f22860b) ? false : true;
                                        if (z3 || z7 || z10) {
                                            value.f23121e = new il(njVar3, t11.f21749c, f10, rect2);
                                            arrayList3.add(value);
                                        }
                                        it3 = it4;
                                        map = map2;
                                        it2 = it5;
                                        lnVar3 = lnVar5;
                                        lnVar4 = lnVar6;
                                        arrayList2 = arrayList4;
                                    }
                                }
                                map = map2;
                            }
                        }
                        ArrayList arrayList5 = arrayList2;
                        it = it2;
                        lnVar = lnVar3;
                        lnVar2 = lnVar4;
                        if (arrayList3.size() == 0) {
                            str = "ADSceneShareTransitionrealViewWrappers是空的，降级";
                            arrayList = arrayList5;
                            i9 = 4;
                            i7 = 0;
                        } else {
                            for (vi viVar : arrayList3) {
                                if (viVar == null || viVar.d() == null) {
                                    arrayList = arrayList5;
                                    i9 = 4;
                                    i7 = 0;
                                    str = "ADSceneShareTransitionrealViewWrapper或getRealView是空的，降级";
                                } else {
                                    viVar.d().clearAnimation();
                                    Animator animatorB = u8.b(viVar, j);
                                    Animator animatorA = u8.a(viVar, j);
                                    View viewD = viVar.d();
                                    vi.a aVarB = viVar.b();
                                    vi.a aVarC = viVar.c();
                                    if (viewD == null || aVarC == null) {
                                        gc.c("ADBrowserLogger", "ADShareViewAnimationBuilder view为空或showingViewInfo为空");
                                        objectAnimatorOfFloat = null;
                                    } else {
                                        objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewD, (Property<View, Float>) View.ALPHA, aVarB.b(), aVarC.b());
                                        objectAnimatorOfFloat.setDuration(j);
                                    }
                                    if (animatorB == null || animatorA == null || objectAnimatorOfFloat == null) {
                                        arrayList = arrayList5;
                                        i9 = 4;
                                        i7 = 0;
                                        str = "ADSceneShareTransitionsizeAnimator positionAnimator alphaAnimator 其中有空值，构建过渡动画失败，降级";
                                    } else {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.playTogether(animatorB, animatorB, animatorA, objectAnimatorOfFloat);
                                        animatorSet.addListener(new a(this, xhVarJ));
                                        arrayList5.add(animatorSet);
                                    }
                                }
                            }
                            it2 = it;
                            arrayList2 = arrayList5;
                            i10 = 4;
                            i11 = 0;
                        }
                        gc.c("ADBrowserLogger", str);
                        arrayList.add(a(lnVar, lnVar2, j));
                        arrayList2 = arrayList;
                        i10 = i9;
                        i11 = i7;
                        it2 = it;
                        break;
                        break;
                    }
                    it = it2;
                    lnVar = lnVar3;
                    lnVar2 = lnVar4;
                    i9 = i10;
                    i7 = i11;
                    arrayList = arrayList2;
                    str = "ADSceneShareTransitionrenderCreatorStart和renderDataEnd有是空的，降级";
                    gc.c("ADBrowserLogger", str);
                    arrayList.add(a(lnVar, lnVar2, j));
                    arrayList2 = arrayList;
                    i10 = i9;
                    i11 = i7;
                    it2 = it;
                    break;
                    break;
                }
            }
        }
        a(arrayList2);
    }
}
