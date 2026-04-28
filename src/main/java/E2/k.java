package E2;

import X2.m;
import android.graphics.Bitmap;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f2118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f2119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f2120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f2121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f2122h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2123a = new e(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qc.c f2124b = new qc.c((byte) 0, 7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f2125c = new HashMap();

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f2118d = configArr;
        f2119e = configArr;
        f2120f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f2121g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f2122h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i7, Bitmap.Config config) {
        return "[" + i7 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(m.c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    public final Bitmap b(int i7, int i9, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iB = m.b(i7, i9, config);
        e eVar = this.f2123a;
        h hVarD0 = (h) ((ArrayDeque) eVar.f369a).poll();
        if (hVarD0 == null) {
            hVarD0 = eVar.D0();
        }
        j jVar = (j) hVarD0;
        jVar.f2116b = iB;
        jVar.f2117c = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f2119e;
        } else {
            int i10 = i.f2114a[config.ordinal()];
            configArr = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? new Bitmap.Config[]{config} : f2122h : f2121g : f2120f : f2118d;
        }
        int length = configArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i11];
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(iB));
            if (num == null || num.intValue() > iB * 8) {
                i11++;
            } else if (num.intValue() != iB || (config2 != null ? !config2.equals(config) : config != null)) {
                eVar.B0(jVar);
                int iIntValue = num.intValue();
                h hVarD02 = (h) ((ArrayDeque) eVar.f369a).poll();
                if (hVarD02 == null) {
                    hVarD02 = eVar.D0();
                }
                jVar = (j) hVarD02;
                jVar.f2116b = iIntValue;
                jVar.f2117c = config2;
            }
        }
        Bitmap bitmap = (Bitmap) this.f2124b.i(jVar);
        if (bitmap != null) {
            a(Integer.valueOf(jVar.f2116b), bitmap);
            bitmap.reconfigure(i7, i9, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.f2125c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iC = m.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        e eVar = this.f2123a;
        h hVarD0 = (h) ((ArrayDeque) eVar.f369a).poll();
        if (hVarD0 == null) {
            hVarD0 = eVar.D0();
        }
        j jVar = (j) hVarD0;
        jVar.f2116b = iC;
        jVar.f2117c = config;
        this.f2124b.t(jVar, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(jVar.f2116b));
        navigableMapD.put(Integer.valueOf(jVar.f2116b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbB = AbstractC4428f.b("SizeConfigStrategy{groupedMap=");
        sbB.append(this.f2124b);
        sbB.append(", sortedSizes=(");
        HashMap map = this.f2125c;
        for (Map.Entry entry : map.entrySet()) {
            sbB.append(entry.getKey());
            sbB.append('[');
            sbB.append(entry.getValue());
            sbB.append("], ");
        }
        if (!map.isEmpty()) {
            sbB.replace(sbB.length() - 2, sbB.length(), "");
        }
        sbB.append(")}");
        return sbB.toString();
    }
}
