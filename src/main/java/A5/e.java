package A5;

import A0.A;
import Ba.m;
import Ba.n;
import K9.t;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import c3.C1034b;
import f2.C3428b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import l5.C3844a;
import l5.C3845b;
import la.InterfaceC3855b;
import m.AbstractC3879d;
import m2.C3909a;
import o1.C4097a;
import o5.o;
import t5.C4442a;
import u5.C4498c;
import w5.InterfaceC4565c;
import wa.C4568a;
import wa.InterfaceC4572e;
import z0.C4736a;
import z0.C4737b;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements m, i1.b, q5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f194f;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i7) {
        this.f189a = i7;
        this.f190b = obj;
        this.f191c = obj2;
        this.f192d = obj3;
        this.f193e = obj4;
        this.f194f = obj5;
    }

    public static int[] A(int i7, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i7];
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i10 = dVar.f187a;
            iArr[i9] = i10;
            sparseIntArray.append(i10, dVar.f188b);
            i9++;
        }
        return iArr;
    }

    public static ArrayList g(List list, int i7, int i9) {
        int i10 = (i7 - i9) / 2;
        ArrayList arrayList = new ArrayList();
        c cVar = new c();
        cVar.f177g = i10;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 == 0) {
                arrayList.add(cVar);
            }
            arrayList.add((c) list.get(i11));
            if (i11 == list.size() - 1) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public void B(View view, int i7, int i9) {
        b bVar = (b) view.getLayoutParams();
        int I10 = (i7 - bVar.I()) - bVar.P();
        a aVar = (a) this.f190b;
        int iMin = Math.min(Math.max(I10 - aVar.e(view), bVar.n()), bVar.w());
        long[] jArr = (long[]) this.f194f;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i9] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        E(i9, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        aVar.g(i9, view);
    }

    public void C(View view, int i7, int i9) {
        b bVar = (b) view.getLayoutParams();
        int iO = (i7 - bVar.o()) - bVar.G();
        a aVar = (a) this.f190b;
        int iMin = Math.min(Math.max(iO - aVar.e(view), bVar.Q()), bVar.R());
        long[] jArr = (long[]) this.f194f;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i9] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        E(i9, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        aVar.g(i9, view);
    }

    public void D(int i7) {
        View viewF;
        a aVar = (a) this.f190b;
        if (i7 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        if (aVar.getAlignItems() != 4) {
            for (c cVar : aVar.getFlexLinesInternal()) {
                for (Integer num : cVar.f182n) {
                    View viewF2 = aVar.f(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        C(viewF2, cVar.f177g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException(AbstractC3879d.k(flexDirection, "Invalid flex direction: "));
                        }
                        B(viewF2, cVar.f177g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = (int[]) this.f192d;
        List flexLinesInternal = aVar.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i9 = iArr != null ? iArr[i7] : 0; i9 < size; i9++) {
            c cVar2 = (c) flexLinesInternal.get(i9);
            int i10 = cVar2.f178h;
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = cVar2.f183o + i11;
                if (i11 < aVar.getFlexItemCount() && (viewF = aVar.f(i12)) != null && viewF.getVisibility() != 8) {
                    b bVar = (b) viewF.getLayoutParams();
                    if (bVar.k() == -1 || bVar.k() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            C(viewF, cVar2.f177g, i12);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException(AbstractC3879d.k(flexDirection, "Invalid flex direction: "));
                            }
                            B(viewF, cVar2.f177g, i12);
                        }
                    }
                }
            }
        }
    }

    public void E(int i7, int i9, int i10, View view) {
        long[] jArr = (long[]) this.f193e;
        if (jArr != null) {
            jArr[i7] = (((long) i9) & 4294967295L) | (((long) i10) << 32);
        }
        long[] jArr2 = (long[]) this.f194f;
        if (jArr2 != null) {
            jArr2[i7] = (((long) view.getMeasuredWidth()) & 4294967295L) | (((long) view.getMeasuredHeight()) << 32);
        }
    }

    public void a(j2.f fVar, Class cls) {
        ((ArrayList) this.f193e).add(new J9.j(fVar, cls));
    }

    public void b(C3909a c3909a, Class cls) {
        ((ArrayList) this.f191c).add(new J9.j(c3909a, cls));
    }

    public void c(List list, c cVar, int i7, int i9) {
        cVar.f181m = i9;
        ((a) this.f190b).a(cVar);
        cVar.f184p = i7;
        list.add(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03a0 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(A0.o r28, int r29, int r30, int r31, int r32, int r33, java.util.List r34) {
        /*
            Method dump skipped, instruction units count: 959
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: A5.e.d(A0.o, int, int, int, int, int, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(int r7, android.view.View r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r8.getLayoutParams()
            A5.b r0 = (A5.b) r0
            int r1 = r8.getMeasuredWidth()
            int r2 = r8.getMeasuredHeight()
            int r3 = r0.n()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.n()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.w()
            if (r1 <= r3) goto L26
            int r1 = r0.w()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.Q()
            if (r2 >= r5) goto L32
            int r2 = r0.Q()
            goto L3e
        L32:
            int r5 = r0.R()
            if (r2 <= r5) goto L3d
            int r2 = r0.R()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L57
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r8.measure(r1, r0)
            r6.E(r7, r1, r0, r8)
            java.lang.Object r0 = r6.f190b
            A5.a r0 = (A5.a) r0
            r0.g(r7, r8)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A5.e.e(int, android.view.View):void");
    }

    public void f(int i7, List list) {
        int i9 = ((int[]) this.f192d)[i7];
        if (i9 == -1) {
            i9 = 0;
        }
        if (list.size() > i9) {
            list.subList(i9, list.size()).clear();
        }
        int[] iArr = (int[]) this.f192d;
        int length = iArr.length - 1;
        if (i7 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i7, length, -1);
        }
        long[] jArr = (long[]) this.f193e;
        int length2 = jArr.length - 1;
        if (i7 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i7, length2, 0L);
        }
    }

    @Override // I9.a
    public Object get() {
        return new C4442a((Executor) ((I9.a) this.f190b).get(), (p5.f) ((I9.a) this.f191c).get(), (C4498c) ((a2.f) this.f192d).get(), (v5.d) ((I9.a) this.f193e).get(), (InterfaceC4565c) ((I9.a) this.f194f).get());
    }

    @Override // i1.b
    public List getCues(long j) {
        o1.e eVar = (o1.e) this.f190b;
        ArrayList<Pair> arrayList = new ArrayList();
        eVar.g(j, eVar.f35330h, arrayList);
        TreeMap treeMap = new TreeMap();
        eVar.i(j, false, eVar.f35330h, treeMap);
        HashMap map = (HashMap) this.f192d;
        eVar.h(j, (Map) this.f191c, map, eVar.f35330h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) ((HashMap) this.f194f).get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                o1.f fVar = (o1.f) map.get(pair.first);
                fVar.getClass();
                arrayList2.add(new C4737b(null, null, null, bitmapDecodeByteArray, fVar.f35336c, 0, fVar.f35338e, fVar.f35335b, 0, Integer.MIN_VALUE, -3.4028235E38f, fVar.f35339f, fVar.f35340g, false, -16777216, fVar.j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            o1.f fVar2 = (o1.f) map.get(entry.getKey());
            fVar2.getClass();
            C4736a c4736a = (C4736a) entry.getValue();
            CharSequence charSequence = c4736a.f39847a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (C4097a c4097a : (C4097a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C4097a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c4097a), spannableStringBuilder.getSpanEnd(c4097a), (CharSequence) "");
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length(); i7++) {
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i9 = i7 + 1;
                    int i10 = i9;
                    while (i10 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i10) == ' ') {
                        i10++;
                    }
                    int i11 = i10 - i9;
                    if (i11 > 0) {
                        spannableStringBuilder.delete(i7, i11 + i7);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i12 = 0; i12 < spannableStringBuilder.length() - 1; i12++) {
                if (spannableStringBuilder.charAt(i12) == '\n') {
                    int i13 = i12 + 1;
                    if (spannableStringBuilder.charAt(i13) == ' ') {
                        spannableStringBuilder.delete(i13, i12 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
                if (spannableStringBuilder.charAt(i14) == ' ') {
                    int i15 = i14 + 1;
                    if (spannableStringBuilder.charAt(i15) == '\n') {
                        spannableStringBuilder.delete(i14, i15);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            c4736a.f39851e = fVar2.f35336c;
            c4736a.f39852f = fVar2.f35337d;
            c4736a.f39853g = fVar2.f35338e;
            c4736a.f39854h = fVar2.f35335b;
            c4736a.f39856l = fVar2.f35339f;
            c4736a.k = fVar2.f35342i;
            c4736a.j = fVar2.f35341h;
            c4736a.f39860p = fVar2.j;
            arrayList2.add(c4736a.a());
        }
        return arrayList2;
    }

    @Override // i1.b
    public long getEventTime(int i7) {
        return ((long[]) this.f193e)[i7];
    }

    @Override // i1.b
    public int getEventTimeCount() {
        return ((long[]) this.f193e).length;
    }

    @Override // i1.b
    public int getNextEventTimeIndex(long j) {
        long[] jArr = (long[]) this.f193e;
        int iB = A.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public ArrayList h(int i7) {
        ArrayList arrayList = new ArrayList(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            b bVar = (b) ((a) this.f190b).c(i9).getLayoutParams();
            d dVar = new d();
            dVar.f188b = bVar.getOrder();
            dVar.f187a = i9;
            arrayList.add(dVar);
        }
        return arrayList;
    }

    @Override // Ba.m
    public void i() {
        ((B6.e) this.f191c).i();
        Na.a aVar = new Na.a((InterfaceC3855b) t.T0((ArrayList) this.f194f));
        ((B6.e) this.f192d).g((Ia.f) this.f193e, aVar);
    }

    @Override // Ba.m
    public n j(Ia.f fVar) {
        return ((B6.e) this.f190b).j(fVar);
    }

    @Override // Ba.m
    public m k(Ia.b classId, Ia.f fVar) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return ((B6.e) this.f190b).k(classId, fVar);
    }

    public void l(int i7, int i9, int i10) {
        int mode;
        int size;
        a aVar = (a) this.f190b;
        int flexDirection = aVar.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            mode = View.MeasureSpec.getMode(i9);
            size = View.MeasureSpec.getSize(i9);
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(AbstractC3879d.k(flexDirection, "Invalid flex direction: "));
            }
            mode = View.MeasureSpec.getMode(i7);
            size = View.MeasureSpec.getSize(i7);
        }
        List<c> flexLinesInternal = aVar.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = aVar.getSumOfCrossSize() + i10;
            int i11 = 0;
            if (flexLinesInternal.size() == 1) {
                ((c) flexLinesInternal.get(0)).f177g = size - i10;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = aVar.getAlignContent();
                if (alignContent == 1) {
                    c cVar = new c();
                    cVar.f177g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, cVar);
                    return;
                }
                if (alignContent == 2) {
                    aVar.setFlexLines(g(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size2 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size3 = flexLinesInternal.size();
                    float f5 = 0.0f;
                    while (i11 < size3) {
                        arrayList.add((c) flexLinesInternal.get(i11));
                        if (i11 != flexLinesInternal.size() - 1) {
                            c cVar2 = new c();
                            if (i11 == flexLinesInternal.size() - 2) {
                                cVar2.f177g = Math.round(f5 + size2);
                                f5 = 0.0f;
                            } else {
                                cVar2.f177g = Math.round(size2);
                            }
                            int i12 = cVar2.f177g;
                            float f10 = (size2 - i12) + f5;
                            if (f10 > 1.0f) {
                                cVar2.f177g = i12 + 1;
                                f10 -= 1.0f;
                            } else if (f10 < -1.0f) {
                                cVar2.f177g = i12 - 1;
                                f10 += 1.0f;
                            }
                            f5 = f10;
                            arrayList.add(cVar2);
                        }
                        i11++;
                    }
                    aVar.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        aVar.setFlexLines(g(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size4 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    c cVar3 = new c();
                    cVar3.f177g = size4;
                    for (c cVar4 : flexLinesInternal) {
                        arrayList2.add(cVar3);
                        arrayList2.add(cVar4);
                        arrayList2.add(cVar3);
                    }
                    aVar.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size5 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size6 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i11 < size6) {
                        c cVar5 = (c) flexLinesInternal.get(i11);
                        float f12 = cVar5.f177g + size5;
                        if (i11 == flexLinesInternal.size() - 1) {
                            f12 += f11;
                            f11 = 0.0f;
                        }
                        int iRound = Math.round(f12);
                        float f13 = (f12 - iRound) + f11;
                        if (f13 > 1.0f) {
                            iRound++;
                            f13 -= 1.0f;
                        } else if (f13 < -1.0f) {
                            iRound--;
                            f13 += 1.0f;
                        }
                        f11 = f13;
                        cVar5.f177g = iRound;
                        i11++;
                    }
                }
            }
        }
    }

    @Override // Ba.m
    public void m(Ia.f fVar, Na.f value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((B6.e) this.f190b).m(fVar, value);
    }

    public void n(int i7, int i9, int i10) {
        int size;
        int paddingLeft;
        int paddingRight;
        a aVar = (a) this.f190b;
        int flexItemCount = aVar.getFlexItemCount();
        boolean[] zArr = (boolean[]) this.f191c;
        if (zArr == null) {
            this.f191c = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.f191c = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i10 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        int flexDirection2 = aVar.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i7);
            size = View.MeasureSpec.getSize(i7);
            int largestMainSize = aVar.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = aVar.getPaddingLeft();
            paddingRight = aVar.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(AbstractC3879d.k(flexDirection, "Invalid flex direction: "));
            }
            int mode2 = View.MeasureSpec.getMode(i9);
            size = View.MeasureSpec.getSize(i9);
            if (mode2 != 1073741824) {
                size = aVar.getLargestMainSize();
            }
            paddingLeft = aVar.getPaddingTop();
            paddingRight = aVar.getPaddingBottom();
        }
        int i11 = paddingRight + paddingLeft;
        int[] iArr = (int[]) this.f192d;
        List flexLinesInternal = aVar.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i12 = iArr != null ? iArr[i10] : 0; i12 < size2; i12++) {
            c cVar = (c) flexLinesInternal.get(i12);
            int i13 = cVar.f175e;
            if (i13 < size && cVar.f185q) {
                r(i7, i9, cVar, size, i11, false);
            } else if (i13 > size && cVar.f186r) {
                z(i7, i9, cVar, size, i11, false);
            }
        }
    }

    public void o(int i7) {
        int[] iArr = (int[]) this.f192d;
        if (iArr == null) {
            this.f192d = new int[Math.max(i7, 10)];
        } else if (iArr.length < i7) {
            this.f192d = Arrays.copyOf((int[]) this.f192d, Math.max(iArr.length * 2, i7));
        }
    }

    public void p(int i7) {
        long[] jArr = (long[]) this.f193e;
        if (jArr == null) {
            this.f193e = new long[Math.max(i7, 10)];
        } else if (jArr.length < i7) {
            this.f193e = Arrays.copyOf((long[]) this.f193e, Math.max(jArr.length * 2, i7));
        }
    }

    public void q(int i7) {
        long[] jArr = (long[]) this.f194f;
        if (jArr == null) {
            this.f194f = new long[Math.max(i7, 10)];
        } else if (jArr.length < i7) {
            this.f194f = Arrays.copyOf((long[]) this.f194f, Math.max(jArr.length * 2, i7));
        }
    }

    public void r(int i7, int i9, c cVar, int i10, int i11, boolean z3) {
        int i12;
        int i13;
        a aVar;
        View view;
        View view2;
        int iMax;
        b bVar;
        double d9;
        double d10;
        float f5 = cVar.j;
        if (f5 <= 0.0f || i10 < (i12 = cVar.f175e)) {
            return;
        }
        float f10 = (i10 - i12) / f5;
        cVar.f175e = i11 + cVar.f176f;
        if (!z3) {
            cVar.f177g = Integer.MIN_VALUE;
        }
        int i14 = 0;
        boolean z7 = false;
        int i15 = 0;
        float f11 = 0.0f;
        while (i14 < cVar.f178h) {
            int i16 = cVar.f183o + i14;
            a aVar2 = (a) this.f190b;
            View viewF = aVar2.f(i16);
            if (viewF == null || viewF.getVisibility() == 8) {
                i13 = i12;
            } else {
                b bVar2 = (b) viewF.getLayoutParams();
                int flexDirection = aVar2.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i13 = i12;
                    int measuredWidth = viewF.getMeasuredWidth();
                    long[] jArr = (long[]) this.f194f;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i16];
                    }
                    int measuredHeight = viewF.getMeasuredHeight();
                    long[] jArr2 = (long[]) this.f194f;
                    if (jArr2 != null) {
                        long j = jArr2[i16];
                        aVar = aVar2;
                        view = viewF;
                        measuredHeight = (int) (j >> 32);
                    } else {
                        aVar = aVar2;
                        view = viewF;
                    }
                    if (((boolean[]) this.f191c)[i16] || bVar2.q() <= 0.0f) {
                        view2 = view;
                    } else {
                        float fQ = (bVar2.q() * f10) + measuredWidth;
                        if (i14 == cVar.f178h - 1) {
                            fQ += f11;
                            f11 = 0.0f;
                        }
                        int iRound = Math.round(fQ);
                        if (iRound > bVar2.w()) {
                            iRound = bVar2.w();
                            ((boolean[]) this.f191c)[i16] = true;
                            cVar.j -= bVar2.q();
                            bVar = bVar2;
                            z7 = true;
                        } else {
                            float f12 = (fQ - iRound) + f11;
                            bVar = bVar2;
                            double d11 = f12;
                            if (d11 > 1.0d) {
                                iRound++;
                                d9 = d11 - 1.0d;
                            } else {
                                if (d11 < -1.0d) {
                                    iRound--;
                                    d9 = d11 + 1.0d;
                                }
                                f11 = f12;
                            }
                            f12 = (float) d9;
                            f11 = f12;
                        }
                        bVar2 = bVar;
                        int iT = t(i9, bVar2, cVar.f181m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        view2 = view;
                        view2.measure(iMakeMeasureSpec, iT);
                        int measuredWidth2 = view2.getMeasuredWidth();
                        int measuredHeight2 = view2.getMeasuredHeight();
                        E(i16, iMakeMeasureSpec, iT, view2);
                        aVar.g(i16, view2);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i15, aVar.e(view2) + bVar2.G() + bVar2.o() + measuredHeight);
                    cVar.f175e = bVar2.P() + bVar2.I() + measuredWidth + cVar.f175e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewF.getMeasuredHeight();
                    long[] jArr3 = (long[]) this.f194f;
                    if (jArr3 != null) {
                        i13 = i12;
                        measuredHeight3 = (int) (jArr3[i16] >> 32);
                    } else {
                        i13 = i12;
                    }
                    int measuredWidth3 = viewF.getMeasuredWidth();
                    long[] jArr4 = (long[]) this.f194f;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i16];
                    }
                    if (!((boolean[]) this.f191c)[i16] && bVar2.q() > 0.0f) {
                        float fQ2 = (bVar2.q() * f10) + measuredHeight3;
                        if (i14 == cVar.f178h - 1) {
                            fQ2 += f11;
                            f11 = 0.0f;
                        }
                        int iRound2 = Math.round(fQ2);
                        if (iRound2 > bVar2.R()) {
                            iRound2 = bVar2.R();
                            ((boolean[]) this.f191c)[i16] = true;
                            cVar.j -= bVar2.q();
                            z7 = true;
                        } else {
                            float f13 = (fQ2 - iRound2) + f11;
                            double d12 = f13;
                            if (d12 > 1.0d) {
                                iRound2++;
                                d10 = d12 - 1.0d;
                            } else {
                                if (d12 < -1.0d) {
                                    iRound2--;
                                    d10 = d12 + 1.0d;
                                }
                                f11 = f13;
                            }
                            f13 = (float) d10;
                            f11 = f13;
                        }
                        int iV = v(i7, bVar2, cVar.f181m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewF.measure(iV, iMakeMeasureSpec2);
                        int measuredWidth4 = viewF.getMeasuredWidth();
                        int measuredHeight4 = viewF.getMeasuredHeight();
                        E(i16, iV, iMakeMeasureSpec2, viewF);
                        aVar2.g(i16, viewF);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i15, aVar2.e(viewF) + bVar2.P() + bVar2.I() + measuredWidth3);
                    cVar.f175e = bVar2.G() + bVar2.o() + measuredHeight3 + cVar.f175e;
                }
                cVar.f177g = Math.max(cVar.f177g, iMax);
                i15 = iMax;
            }
            i14++;
            i12 = i13;
        }
        int i17 = i12;
        if (!z7 || i17 == cVar.f175e) {
            return;
        }
        r(i7, i9, cVar, i10, i11, true);
    }

    @Override // Ba.m
    public void s(Ia.f fVar, Object obj) {
        ((B6.e) this.f190b).s(fVar, obj);
    }

    public int t(int i7, b bVar, int i9) {
        a aVar = (a) this.f190b;
        int iD = aVar.d(i7, bVar.G() + bVar.o() + aVar.getPaddingBottom() + aVar.getPaddingTop() + i9, bVar.getHeight());
        int size = View.MeasureSpec.getSize(iD);
        return size > bVar.R() ? View.MeasureSpec.makeMeasureSpec(bVar.R(), View.MeasureSpec.getMode(iD)) : size < bVar.Q() ? View.MeasureSpec.makeMeasureSpec(bVar.Q(), View.MeasureSpec.getMode(iD)) : iD;
    }

    public String toString() {
        switch (this.f189a) {
            case 3:
                StringBuilder sb2 = new StringBuilder();
                sb2.append("FontRequest {mProviderAuthority: " + ((String) this.f190b) + ", mProviderPackage: " + ((String) this.f191c) + ", mQuery: " + ((String) this.f192d) + ", mCertificates:");
                int i7 = 0;
                while (true) {
                    List list = (List) this.f193e;
                    if (i7 >= list.size()) {
                        sb2.append("}mCertificatesArray: 0");
                        return sb2.toString();
                    }
                    sb2.append(" [");
                    List list2 = (List) list.get(i7);
                    for (int i9 = 0; i9 < list2.size(); i9++) {
                        sb2.append(" \"");
                        sb2.append(Base64.encodeToString((byte[]) list2.get(i9), 0));
                        sb2.append("\"");
                    }
                    sb2.append(" ]");
                    i7++;
                }
                break;
            default:
                return super.toString();
        }
    }

    @Override // Ba.m
    public void u(Ia.f fVar, Ia.b enumClassId, Ia.f enumEntryName) {
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        ((B6.e) this.f190b).u(fVar, enumClassId, enumEntryName);
    }

    public int v(int i7, b bVar, int i9) {
        a aVar = (a) this.f190b;
        int iB = aVar.b(i7, bVar.P() + bVar.I() + aVar.getPaddingRight() + aVar.getPaddingLeft() + i9, bVar.getWidth());
        int size = View.MeasureSpec.getSize(iB);
        return size > bVar.w() ? View.MeasureSpec.makeMeasureSpec(bVar.w(), View.MeasureSpec.getMode(iB)) : size < bVar.n() ? View.MeasureSpec.makeMeasureSpec(bVar.n(), View.MeasureSpec.getMode(iB)) : iB;
    }

    public void w(View view, c cVar, int i7, int i9, int i10, int i11) {
        b bVar = (b) view.getLayoutParams();
        a aVar = (a) this.f190b;
        int alignItems = aVar.getAlignItems();
        if (bVar.k() != -1) {
            alignItems = bVar.k();
        }
        int i12 = cVar.f177g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (aVar.getFlexWrap() != 2) {
                    int i13 = i9 + i12;
                    view.layout(i7, (i13 - view.getMeasuredHeight()) - bVar.G(), i10, i13 - bVar.G());
                    return;
                }
                view.layout(i7, bVar.o() + view.getMeasuredHeight() + (i9 - i12), i10, bVar.o() + view.getMeasuredHeight() + (i11 - i12));
                return;
            }
            if (alignItems == 2) {
                int iO = ((bVar.o() + (i12 - view.getMeasuredHeight())) - bVar.G()) / 2;
                if (aVar.getFlexWrap() != 2) {
                    int i14 = i9 + iO;
                    view.layout(i7, i14, i10, view.getMeasuredHeight() + i14);
                    return;
                } else {
                    int i15 = i9 - iO;
                    view.layout(i7, i15, i10, view.getMeasuredHeight() + i15);
                    return;
                }
            }
            if (alignItems == 3) {
                if (aVar.getFlexWrap() != 2) {
                    int iMax = Math.max(cVar.f180l - view.getBaseline(), bVar.o());
                    view.layout(i7, i9 + iMax, i10, i11 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (cVar.f180l - view.getMeasuredHeight()), bVar.G());
                    view.layout(i7, i9 - iMax2, i10, i11 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (aVar.getFlexWrap() != 2) {
            view.layout(i7, bVar.o() + i9, i10, bVar.o() + i11);
        } else {
            view.layout(i7, i9 - bVar.G(), i10, i11 - bVar.G());
        }
    }

    public void x(View view, c cVar, boolean z3, int i7, int i9, int i10, int i11) {
        b bVar = (b) view.getLayoutParams();
        int alignItems = ((a) this.f190b).getAlignItems();
        if (bVar.k() != -1) {
            alignItems = bVar.k();
        }
        int i12 = cVar.f177g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z3) {
                    view.layout(((i7 + i12) - view.getMeasuredWidth()) - bVar.P(), i9, ((i10 + i12) - view.getMeasuredWidth()) - bVar.P(), i11);
                    return;
                }
                view.layout(bVar.I() + view.getMeasuredWidth() + (i7 - i12), i9, bVar.I() + view.getMeasuredWidth() + (i10 - i12), i11);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i12 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z3) {
                    view.layout(i7 - marginStart, i9, i10 - marginStart, i11);
                    return;
                } else {
                    view.layout(i7 + marginStart, i9, i10 + marginStart, i11);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z3) {
            view.layout(i7 - bVar.P(), i9, i10 - bVar.P(), i11);
        } else {
            view.layout(bVar.I() + i7, i9, bVar.I() + i10, i11);
        }
    }

    public void y(C3844a c3844a, l5.f fVar) {
        o5.i iVar = (o5.i) this.f190b;
        String str = (String) this.f191c;
        l5.d dVar = (l5.d) this.f193e;
        if (dVar == null) {
            throw new NullPointerException("Null transformer");
        }
        C3845b c3845b = (C3845b) this.f192d;
        o oVar = (o) this.f194f;
        o5.i iVarB = iVar.b(c3844a.f34140b);
        C1034b c1034b = new C1034b();
        c1034b.f11997f = new HashMap();
        c1034b.f11995d = Long.valueOf(oVar.f35520a.getTime());
        c1034b.f11996e = Long.valueOf(oVar.f35521b.getTime());
        c1034b.f11992a = str;
        c1034b.f11994c = new o5.k(c3845b, (byte[]) dVar.apply(c3844a.f34139a));
        c1034b.f11993b = null;
        o5.h hVarF = c1034b.f();
        C4442a c4442a = (C4442a) oVar.f35522c;
        c4442a.getClass();
        c4442a.f37458b.execute(new S4.f(20, c4442a, iVarB, fVar, hVarF));
    }

    public void z(int i7, int i9, c cVar, int i10, int i11, boolean z3) {
        int i12;
        int i13;
        int iMax;
        int i14;
        float f5;
        int i15;
        float f10;
        float f11;
        int i16 = cVar.f175e;
        float f12 = cVar.k;
        if (f12 <= 0.0f || i10 > i16) {
            return;
        }
        float f13 = (i16 - i10) / f12;
        cVar.f175e = i11 + cVar.f176f;
        if (!z3) {
            cVar.f177g = Integer.MIN_VALUE;
        }
        int i17 = 0;
        boolean z7 = false;
        int i18 = 0;
        float f14 = 0.0f;
        while (i17 < cVar.f178h) {
            int i19 = cVar.f183o + i17;
            a aVar = (a) this.f190b;
            View viewF = aVar.f(i19);
            if (viewF == null || viewF.getVisibility() == 8) {
                i12 = i16;
                i13 = i17;
                iMax = i18;
                f14 = f14;
            } else {
                b bVar = (b) viewF.getLayoutParams();
                int flexDirection = aVar.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i13 = i17;
                    int i20 = i18;
                    float f15 = f14;
                    int i21 = i16;
                    int measuredWidth = viewF.getMeasuredWidth();
                    long[] jArr = (long[]) this.f194f;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i19];
                    }
                    int measuredHeight = viewF.getMeasuredHeight();
                    long[] jArr2 = (long[]) this.f194f;
                    if (jArr2 != null) {
                        i12 = i21;
                        measuredHeight = (int) (jArr2[i19] >> 32);
                    } else {
                        i12 = i21;
                    }
                    if (((boolean[]) this.f191c)[i19] || bVar.l() <= 0.0f) {
                        f14 = f15;
                    } else {
                        float fL = measuredWidth - (bVar.l() * f13);
                        if (i13 == cVar.f178h - 1) {
                            fL += f15;
                            f15 = 0.0f;
                        }
                        int iRound = Math.round(fL);
                        if (iRound < bVar.n()) {
                            iRound = bVar.n();
                            ((boolean[]) this.f191c)[i19] = true;
                            cVar.k -= bVar.l();
                            z7 = true;
                            f14 = f15;
                        } else {
                            float f16 = (fL - iRound) + f15;
                            double d9 = f16;
                            if (d9 > 1.0d) {
                                iRound++;
                                f16 -= 1.0f;
                            } else if (d9 < -1.0d) {
                                iRound--;
                                f16 += 1.0f;
                            }
                            f14 = f16;
                        }
                        int iT = t(i9, bVar, cVar.f181m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewF.measure(iMakeMeasureSpec, iT);
                        int measuredWidth2 = viewF.getMeasuredWidth();
                        int measuredHeight2 = viewF.getMeasuredHeight();
                        E(i19, iMakeMeasureSpec, iT, viewF);
                        aVar.g(i19, viewF);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i20, aVar.e(viewF) + bVar.G() + bVar.o() + measuredHeight);
                    cVar.f175e = bVar.P() + bVar.I() + measuredWidth + cVar.f175e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewF.getMeasuredHeight();
                    long[] jArr3 = (long[]) this.f194f;
                    if (jArr3 != null) {
                        long j = jArr3[i19];
                        i14 = i18;
                        f5 = f14;
                        measuredHeight3 = (int) (j >> 32);
                    } else {
                        i14 = i18;
                        f5 = f14;
                    }
                    int measuredWidth3 = viewF.getMeasuredWidth();
                    long[] jArr4 = (long[]) this.f194f;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i19];
                    }
                    if (((boolean[]) this.f191c)[i19] || bVar.l() <= 0.0f) {
                        i15 = i16;
                        i13 = i17;
                    } else {
                        float fL2 = measuredHeight3 - (bVar.l() * f13);
                        if (i17 == cVar.f178h - 1) {
                            fL2 += f5;
                            f10 = 0.0f;
                        } else {
                            f10 = f5;
                        }
                        int iRound2 = Math.round(fL2);
                        if (iRound2 < bVar.Q()) {
                            iRound2 = bVar.Q();
                            ((boolean[]) this.f191c)[i19] = true;
                            cVar.k -= bVar.l();
                            i13 = i17;
                            f11 = f10;
                            z7 = true;
                            i15 = i16;
                        } else {
                            f11 = (fL2 - iRound2) + f10;
                            i15 = i16;
                            i13 = i17;
                            double d10 = f11;
                            if (d10 > 1.0d) {
                                iRound2++;
                                f11 -= 1.0f;
                            } else if (d10 < -1.0d) {
                                iRound2--;
                                f11 += 1.0f;
                            }
                        }
                        int iV = v(i7, bVar, cVar.f181m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewF.measure(iV, iMakeMeasureSpec2);
                        int measuredWidth4 = viewF.getMeasuredWidth();
                        int measuredHeight4 = viewF.getMeasuredHeight();
                        E(i19, iV, iMakeMeasureSpec2, viewF);
                        aVar.g(i19, viewF);
                        f5 = f11;
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i14, aVar.e(viewF) + bVar.P() + bVar.I() + measuredWidth3);
                    cVar.f175e = bVar.G() + bVar.o() + measuredHeight3 + cVar.f175e;
                    i12 = i15;
                    f14 = f5;
                }
                cVar.f177g = Math.max(cVar.f177g, iMax);
            }
            i17 = i13 + 1;
            i18 = iMax;
            i16 = i12;
        }
        int i22 = i16;
        if (!z7 || i22 == cVar.f175e) {
            return;
        }
        z(i7, i9, cVar, i10, i11, true);
    }

    public e(o1.e eVar, HashMap map, HashMap map2, HashMap map3) {
        this.f189a = 8;
        this.f190b = eVar;
        this.f192d = map2;
        this.f194f = map3;
        this.f191c = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i7 = 0;
        eVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i7] = ((Long) it.next()).longValue();
            i7++;
        }
        this.f193e = jArr;
    }

    public e(String str, String str2, String str3, List list) {
        this.f189a = 3;
        str.getClass();
        this.f190b = str;
        str2.getClass();
        this.f191c = str2;
        this.f192d = str3;
        list.getClass();
        this.f193e = list;
        this.f194f = str + "-" + str2 + "-" + str3;
    }

    public e(a aVar) {
        this.f189a = 0;
        this.f190b = aVar;
    }

    public e(C4568a components, InterfaceC4572e typeParameterResolver, J9.g delegateForDefaultTypeQualifiers) {
        this.f189a = 11;
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        Intrinsics.checkNotNullParameter(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f190b = components;
        this.f191c = typeParameterResolver;
        this.f192d = delegateForDefaultTypeQualifiers;
        this.f193e = delegateForDefaultTypeQualifiers;
        this.f194f = new a2.f(this, typeParameterResolver);
    }

    public e(C3428b c3428b) {
        this.f189a = 7;
        this.f190b = t.d1(c3428b.f31739a);
        this.f191c = t.d1(c3428b.f31740b);
        this.f192d = t.d1(c3428b.f31741c);
        this.f193e = t.d1(c3428b.f31742d);
        this.f194f = t.d1(c3428b.f31743e);
    }

    public e(byte[] bArr) {
        this.f189a = 2;
        this.f194f = new ArrayList();
        this.f190b = Arrays.copyOf(bArr, bArr.length);
    }

    public e(B6.e eVar, B6.e eVar2, Ia.f fVar, ArrayList arrayList) {
        this.f189a = 1;
        this.f191c = eVar;
        this.f192d = eVar2;
        this.f193e = fVar;
        this.f194f = arrayList;
        this.f190b = eVar;
    }

    public e(C0.n nVar, R0.l lVar) {
        this.f189a = 5;
        this.f190b = nVar;
        this.f191c = lVar;
        this.f192d = new HashMap();
        this.f193e = new HashSet();
        this.f194f = new HashMap();
    }
}
