package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z3 f15151a = new z3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TreeSet f15152b = new TreeSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f15153c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15155e;

    public o2(MaxAdPlacerSettings maxAdPlacerSettings) {
        a(maxAdPlacerSettings);
    }

    private void a(MaxAdPlacerSettings maxAdPlacerSettings) {
        if (!maxAdPlacerSettings.hasValidPositioning()) {
            com.applovin.impl.sdk.o.h("MaxAdPlacerData", "No positioning info was provided with ad placer settings. You must set at least (1) one or more fixed positions or (2) a repeating interval greater than or equal to 2 for the ad placer to determine where to position ads.");
            return;
        }
        this.f15151a.addAll(maxAdPlacerSettings.getFixedPositions());
        if (!maxAdPlacerSettings.isRepeatingEnabled()) {
            return;
        }
        int repeatingInterval = maxAdPlacerSettings.getRepeatingInterval();
        if (this.f15151a.isEmpty()) {
            this.f15151a.add(Integer.valueOf(repeatingInterval - 1));
        }
        int iIntValue = ((Integer) this.f15151a.a()).intValue();
        while (true) {
            iIntValue += repeatingInterval;
            if (this.f15151a.size() >= maxAdPlacerSettings.getMaxAdCount()) {
                return;
            } else {
                this.f15151a.add(Integer.valueOf(iIntValue));
            }
        }
    }

    public Collection b() {
        return new TreeSet((SortedSet) this.f15152b);
    }

    public int c() {
        int i7 = this.f15154d;
        if (i7 != -1 && this.f15155e != -1) {
            while (i7 <= this.f15155e) {
                if (g(i7) && !h(i7)) {
                    return i7;
                }
                i7++;
            }
        }
        return -1;
    }

    public int d(int i7) {
        if (g(i7)) {
            return -1;
        }
        return i7 - a(i7, true);
    }

    public Collection e(int i7) {
        return new TreeSet((SortedSet) this.f15152b.tailSet(Integer.valueOf(i7), false));
    }

    public void f(int i7) {
        int iB = this.f15151a.b(Integer.valueOf(i7));
        for (int size = this.f15151a.size() - 1; size >= iB; size--) {
            Integer num = (Integer) this.f15151a.a(size);
            int iIntValue = num.intValue() + 1;
            a(num.intValue(), iIntValue);
            this.f15151a.a(size, Integer.valueOf(iIntValue));
        }
    }

    public boolean g(int i7) {
        return this.f15151a.contains(Integer.valueOf(i7));
    }

    public boolean h(int i7) {
        return this.f15152b.contains(Integer.valueOf(i7));
    }

    public void i(int i7) {
        int iB = this.f15151a.b(Integer.valueOf(i7));
        if (g(i7)) {
            this.f15153c.remove(Integer.valueOf(i7));
            this.f15152b.remove(Integer.valueOf(i7));
            this.f15151a.b(iB);
        }
        while (iB < this.f15151a.size()) {
            Integer num = (Integer) this.f15151a.a(iB);
            int iIntValue = num.intValue() - 1;
            a(num.intValue(), iIntValue);
            this.f15151a.a(iB, Integer.valueOf(iIntValue));
            iB++;
        }
    }

    public int b(int i7) {
        if (i7 == 0) {
            return 0;
        }
        return i7 + a(i7 - 1, false);
    }

    public void b(int i7, int i9) {
        i(i7);
        f(i9);
    }

    public void c(int i7, int i9) {
        this.f15154d = i7;
        this.f15155e = i9;
    }

    public int c(int i7) {
        return i7 + a(i7, false);
    }

    public MaxAd a(int i7) {
        return (MaxAd) this.f15153c.get(Integer.valueOf(i7));
    }

    public void a(MaxAd maxAd, int i7) {
        this.f15153c.put(Integer.valueOf(i7), maxAd);
        this.f15152b.add(Integer.valueOf(i7));
    }

    public void a() {
        this.f15153c.clear();
        this.f15152b.clear();
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            this.f15153c.remove(num);
            this.f15152b.remove(num);
        }
    }

    private void a(int i7, int i9) {
        if (this.f15153c.containsKey(Integer.valueOf(i7))) {
            this.f15153c.put(Integer.valueOf(i9), (MaxAd) this.f15153c.get(Integer.valueOf(i7)));
            this.f15152b.add(Integer.valueOf(i9));
            this.f15153c.remove(Integer.valueOf(i7));
            this.f15152b.remove(Integer.valueOf(i7));
        }
    }

    private int a(int i7, boolean z3) {
        int iC = this.f15151a.c(Integer.valueOf(i7));
        if (!z3) {
            int i9 = i7 + iC;
            while (iC < this.f15151a.size() && i9 >= ((Integer) this.f15151a.a(iC)).intValue()) {
                i9++;
                iC++;
            }
        }
        return iC;
    }
}
