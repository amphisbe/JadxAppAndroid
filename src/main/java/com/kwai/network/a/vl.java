package com.kwai.network.a;

import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class vl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final b3 f23510a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ul f23512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final on f23513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final to f23514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public qm<x1> f23515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public qm<s0> f23516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public qm<q0> f23517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public qm<p0> f23518i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f23511b = new LinkedHashMap();
    public final pm<x1> j = new a();
    public final pm<s0> k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final pm<q0> f23519l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final pm<p0> f23520m = new d();

    public class a implements pm<x1> {
        public a() {
        }

        @Override // com.kwai.network.a.pm
        public boolean a(@NonNull x1 x1Var) {
            int[] iArr = x1Var.f23663a;
            return iArr != null && iArr.length > 0;
        }

        @Override // com.kwai.network.a.pm
        public boolean b(@NonNull x1 x1Var) {
            for (int i7 : x1Var.f23663a) {
                vl.this.f23514e.a(i7);
            }
            return true;
        }
    }

    public class b implements pm<s0> {
        public b() {
        }

        @Override // com.kwai.network.a.pm
        public boolean a(@NonNull s0 s0Var) {
            s0 s0Var2 = s0Var;
            u0 u0Var = s0Var2.f23226a;
            return (u0Var == null || TextUtils.isEmpty(u0Var.f23357a) || TextUtils.isEmpty(s0Var2.f23226a.f23358b)) ? false : true;
        }

        @Override // com.kwai.network.a.pm
        public boolean b(@NonNull s0 s0Var) {
            u0 u0Var = s0Var.f23226a;
            String str = u0Var.f23357a;
            String str2 = u0Var.f23358b;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return false;
            }
            ym ymVar = vl.this.f23514e.f23351b.f23422f;
            ymVar.getClass();
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                ymVar.f23853a.put(str, str2);
            }
            return true;
        }
    }

    public class c implements pm<q0> {
        public c() {
        }

        @Override // com.kwai.network.a.pm
        public boolean a(@NonNull q0 q0Var) {
            return jn.b(q0Var.f23054a);
        }

        @Override // com.kwai.network.a.pm
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean b(@NonNull q0 q0Var) {
            so soVarB = vl.this.f23514e.b(q0Var.f23054a);
            if (soVarB == null) {
                return false;
            }
            soVarB.b();
            return true;
        }
    }

    public class d implements pm<p0> {
        public d() {
        }

        @Override // com.kwai.network.a.pm
        public boolean a(@NonNull p0 p0Var) {
            return jn.b(p0Var.f22969a);
        }

        @Override // com.kwai.network.a.pm
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean b(@NonNull p0 p0Var) {
            so soVarB = vl.this.f23514e.b(p0Var.f22969a);
            if (soVarB == null) {
                return false;
            }
            soVarB.b();
            return true;
        }
    }

    public vl(@NonNull ul ulVar, @NonNull b3 b3Var, @Nullable on onVar) {
        this.f23512c = ulVar;
        this.f23510a = b3Var;
        this.f23513d = onVar;
        ulVar.a().clear();
        this.f23514e = new to(ulVar, b3Var);
        a();
    }

    public final void a() {
        so ooVar;
        String string;
        RelativeLayout.LayoutParams layoutParams;
        nn nnVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int i7 = 0;
        if (this.f23510a.f21763b != null) {
            int i9 = 0;
            while (true) {
                m1[] m1VarArr = this.f23510a.f21763b;
                if (i9 >= m1VarArr.length) {
                    gc.a("ADBrowserLogger", "ADDirector buildScene 耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                    break;
                }
                m1 m1Var = m1VarArr[i9];
                if (m1Var == null) {
                    break;
                }
                k1 k1Var = m1Var.f22676b;
                if (k1Var == null || k1Var.f22474a == null) {
                    gc.a("ADBrowserLogger", "ADDirector 是需要外接的场景 sceneKey:" + m1Var.f22675a);
                    if (this.f23513d != null) {
                        nnVar = new nn(this.f23512c, m1Var);
                    } else {
                        gc.c("ADBrowserLogger", "ADDirector 是需要外接的场景 sceneKey:" + m1Var.f22675a + " 但是没有传入自定义场景工厂");
                        nnVar = null;
                    }
                } else {
                    nnVar = new nn(this.f23512c, m1Var);
                }
                if (nnVar != null) {
                    nnVar.l();
                    this.f23511b.put(Integer.valueOf(m1Var.f22675a), nnVar);
                } else {
                    gc.c("ADBrowserLogger", "ADDirector 场景创建失败 sceneKey:" + m1Var.f22675a);
                }
                i9++;
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (this.f23510a.f21764c != null) {
            StringBuilder sb2 = new StringBuilder("buildSceneRelation relationModelList");
            n1[] n1VarArr = this.f23510a.f21764c;
            if (n1VarArr == null || n1VarArr.length == 0) {
                string = "";
            } else {
                JSONArray jSONArray = new JSONArray();
                for (n1 n1Var : n1VarArr) {
                    jSONArray.put(n1Var);
                }
                string = jSONArray.toString();
            }
            sb2.append(string);
            gc.a("ADBrowserLogger", sb2.toString());
            int i10 = 0;
            while (true) {
                n1[] n1VarArr2 = this.f23510a.f21764c;
                if (i10 >= n1VarArr2.length) {
                    break;
                }
                n1 n1Var2 = n1VarArr2[i10];
                if (n1Var2 != null) {
                    if (this.f23511b.containsKey(Integer.valueOf(n1Var2.f22778a)) && (jn.a(n1Var2.f22779b) || this.f23511b.containsKey(Integer.valueOf(n1Var2.f22779b)))) {
                        View viewC = this.f23511b.get(Integer.valueOf(n1Var2.f22778a)).c();
                        int iO = jn.a(n1Var2.f22779b) ? -6661 : this.f23511b.get(Integer.valueOf(n1Var2.f22779b)).o();
                        if (viewC.getLayoutParams() == null) {
                            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                            layoutParams.addRule(15);
                            layoutParams.addRule(14);
                        } else {
                            layoutParams = (RelativeLayout.LayoutParams) viewC.getLayoutParams();
                        }
                        u8.a(layoutParams, n1Var2, iO);
                        u8.a(this.f23512c.f23417a, layoutParams, n1Var2);
                        viewC.setLayoutParams(layoutParams);
                    } else {
                        gc.c("ADBrowserLogger", "buildSceneRelation sceneRelationModel配置错误 sceneRelationModel：" + u8.a(n1Var2));
                    }
                }
                i10++;
            }
            Iterator<Map.Entry<Integer, ln>> it = this.f23511b.entrySet().iterator();
            while (it.hasNext()) {
                this.f23512c.f23418b.a(it.next().getValue().c());
            }
            gc.a("ADBrowserLogger", "ADDirector buildSceneRelation 耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis3));
        }
        to toVar = this.f23514e;
        toVar.f23352c = this.f23511b;
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        Map<Integer, ln> map = toVar.f23352c;
        if (map != null) {
            vo voVar = toVar.f23350a;
            voVar.f23535c.clear();
            gc.a("ADBrowserLogger", "buildActiveTrigger");
            if (voVar.f23533a.f21765d != null) {
                while (true) {
                    y1[] y1VarArr = voVar.f23533a.f21765d;
                    if (i7 >= y1VarArr.length) {
                        break;
                    }
                    y1 y1Var = y1VarArr[i7];
                    if (y1Var != null) {
                        if (jn.b(jn.a(y1Var))) {
                            ul ulVar = voVar.f23534b;
                            c1 c1Var = y1Var.f23726c;
                            if (c1Var != null) {
                                ooVar = new po(ulVar, map, c1Var);
                            } else {
                                r1 r1Var = y1Var.f23724a;
                                if (r1Var != null) {
                                    ooVar = new ro(ulVar, map, r1Var);
                                } else {
                                    d1 d1Var = y1Var.f23725b;
                                    if (d1Var != null) {
                                        ooVar = new qo(ulVar, map, d1Var);
                                    } else {
                                        v0 v0Var = y1Var.f23727d;
                                        if (v0Var != null) {
                                            ooVar = new no(ulVar, map, v0Var);
                                        } else {
                                            d2 d2Var = y1Var.f23728e;
                                            if (d2Var != null) {
                                                ooVar = new wo(ulVar, map, d2Var);
                                            } else {
                                                y0 y0Var = y1Var.f23729f;
                                                if (y0Var != null) {
                                                    ooVar = new oo(ulVar, map, y0Var);
                                                } else {
                                                    gc.c("ADBrowserLogger", "ADTriggerFactory 创建触发器时，没有可创建的触发器 triggerModel:" + u8.a(y1Var));
                                                    ooVar = null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (ooVar != null) {
                                voVar.f23535c.put(Integer.valueOf(jn.a(y1Var)), ooVar);
                            }
                        } else {
                            gc.c("ADBrowserLogger", "Trigger triggerKey为空，不合法" + u8.a(y1Var));
                        }
                    }
                    i7++;
                }
            }
        }
        gc.a("ADBrowserLogger", "ADTriggerOperatorbuildTrigger 耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis4));
        gc.a("ADBrowserLogger", "ADDirector build 耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis));
        dn dnVar = this.f23512c.f23421e;
        long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration_ms", jCurrentTimeMillis5);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        dnVar.a("BROW_DIRECT_BUILD_DURATION", jSONObject);
        ul ulVar2 = this.f23512c;
        ulVar2.f23425i = new hn(ulVar2, this.f23510a.f21768g, this.f23511b);
        om omVar = this.f23512c.f23419c;
        qm<x1> qmVar = new qm<>(x1.class, this.j);
        if (!omVar.f22955a.contains(qmVar)) {
            omVar.f22955a.add(qmVar);
        }
        this.f23515f = qmVar;
        om omVar2 = this.f23512c.f23419c;
        qm<s0> qmVar2 = new qm<>(s0.class, this.k);
        if (!omVar2.f22955a.contains(qmVar2)) {
            omVar2.f22955a.add(qmVar2);
        }
        this.f23516g = qmVar2;
        om omVar3 = this.f23512c.f23419c;
        qm<q0> qmVar3 = new qm<>(q0.class, this.f23519l);
        if (!omVar3.f22955a.contains(qmVar3)) {
            omVar3.f22955a.add(qmVar3);
        }
        this.f23517h = qmVar3;
        om omVar4 = this.f23512c.f23419c;
        qm<p0> qmVar4 = new qm<>(p0.class, this.f23520m);
        if (!omVar4.f22955a.contains(qmVar4)) {
            omVar4.f22955a.add(qmVar4);
        }
        this.f23518i = qmVar4;
    }

    public final void b() {
        this.f23512c.f23422f.f23853a.clear();
        this.f23512c.f23423g.f22546a.clear();
        vo voVar = this.f23514e.f23350a;
        Iterator<Map.Entry<Integer, so>> it = voVar.f23535c.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
        voVar.f23535c.clear();
        this.f23512c.f23419c.a(this.f23515f);
        this.f23512c.f23419c.a(this.f23516g);
        this.f23512c.f23419c.a(this.f23517h);
        this.f23512c.f23419c.a(this.f23518i);
        Iterator<Map.Entry<Integer, ln>> it2 = this.f23511b.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().m();
        }
        this.f23511b.clear();
        this.f23512c.f23418b.clear();
    }
}
