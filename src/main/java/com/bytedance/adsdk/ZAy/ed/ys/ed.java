package com.bytedance.adsdk.ZAy.ed.ys;

import com.bytedance.adsdk.ZAy.ed.ed.ZAy.CjQ;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.HFI;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.JEb;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.QgL;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.TH;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.YF;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.blP;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.bzE;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.par;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.uLe;
import com.bytedance.adsdk.ZAy.ed.ed.ZAy.ys;
import com.bytedance.adsdk.ZAy.ed.pc.JXf;
import com.bytedance.adsdk.ZAy.ed.pc.pc;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ZAy.ed.ys.ed$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[JXf.values().length];
            ZAy = iArr;
            try {
                iArr[JXf.MINUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[JXf.PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[JXf.DIVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ZAy[JXf.MULTI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ZAy[JXf.MOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ZAy[JXf.EQ.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ZAy[JXf.NOT_EQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ZAy[JXf.GT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ZAy[JXf.LT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ZAy[JXf.GT_EQ.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ZAy[JXf.LT_EQ.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                ZAy[JXf.DOUBLE_AMP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                ZAy[JXf.DOUBLE_BAR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private static void JXf(List<com.bytedance.adsdk.ZAy.ed.ed.ZAy> list, String str, int i7) {
        Iterator<com.bytedance.adsdk.ZAy.ed.ed.ZAy> it = list.iterator();
        while (it.hasNext()) {
            if (pc.ZAy(it.next().ZAy())) {
                throw new IllegalArgumentException(str.substring(0, i7));
            }
        }
    }

    public static com.bytedance.adsdk.ZAy.ed.ed.ZAy ZAy(List<com.bytedance.adsdk.ZAy.ed.ed.ZAy> list, String str, int i7) {
        JXf(list, str, i7);
        Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> dequeZAy = ZAy(ed(list, str, i7));
        if (dequeZAy.size() == 1) {
            return dequeZAy.getFirst();
        }
        throw new IllegalStateException();
    }

    private static Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> ed(List<com.bytedance.adsdk.ZAy.ed.ed.ZAy> list, String str, int i7) {
        LinkedList<com.bytedance.adsdk.ZAy.ed.ed.ZAy> linkedList = new LinkedList(list);
        int i9 = 5;
        while (i9 > 0) {
            LinkedList linkedList2 = new LinkedList();
            for (com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy : linkedList) {
                if (!linkedList2.isEmpty() && JXf.ZAy(((com.bytedance.adsdk.ZAy.ed.ed.ZAy) linkedList2.peekLast()).ZAy()) && ((JXf) ((com.bytedance.adsdk.ZAy.ed.ed.ZAy) linkedList2.peekLast()).ZAy()).ed() == i9) {
                    com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy2 = (com.bytedance.adsdk.ZAy.ed.ed.ZAy) linkedList2.pollLast();
                    com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy3 = (com.bytedance.adsdk.ZAy.ed.ed.ZAy) linkedList2.pollLast();
                    if (JXf.ZAy(zAy3.ZAy()) || JXf.ZAy(zAy.ZAy())) {
                        throw new IllegalArgumentException(str.substring(0, i7));
                    }
                    linkedList2.addLast(ZAy(zAy3, zAy2, zAy));
                } else {
                    linkedList2.addLast(zAy);
                }
            }
            i9--;
            linkedList = linkedList2;
        }
        return linkedList;
    }

    private static Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> ZAy(Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque) {
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy : deque) {
            if (!linkedList.isEmpty() && ((com.bytedance.adsdk.ZAy.ed.ed.ZAy) linkedList.peekLast()).ZAy() == JXf.COLON) {
                linkedList.pollLast();
                com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy2 = (com.bytedance.adsdk.ZAy.ed.ed.ZAy) linkedList.pollLast();
                if (((com.bytedance.adsdk.ZAy.ed.ed.ZAy) linkedList.pollLast()).ZAy() == JXf.QUESTION) {
                    com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy3 = (com.bytedance.adsdk.ZAy.ed.ed.ZAy) linkedList.pollLast();
                    blP blp = new blP();
                    blp.ZAy(zAy3);
                    blp.ed(zAy2);
                    blp.JXf(zAy);
                    linkedList.addLast(blp);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                linkedList.addLast(zAy);
            }
        }
        return linkedList;
    }

    private static com.bytedance.adsdk.ZAy.ed.ed.ZAy ZAy(com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy, com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy2, com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy3) {
        uLe parVar;
        switch (AnonymousClass1.ZAy[((JXf) zAy2.ZAy()).ordinal()]) {
            case 1:
                parVar = new par();
                break;
            case 2:
                parVar = new YF();
                break;
            case 3:
                parVar = new com.bytedance.adsdk.ZAy.ed.ed.ZAy.ZAy();
                break;
            case 4:
                parVar = new TH();
                break;
            case 5:
                parVar = new QgL();
                break;
            case 6:
                parVar = new com.bytedance.adsdk.ZAy.ed.ed.ZAy.pc();
                break;
            case 7:
                parVar = new bzE();
                break;
            case 8:
                parVar = new HFI();
                break;
            case 9:
                parVar = new JEb();
                break;
            case 10:
                parVar = new ys();
                break;
            case 11:
                parVar = new CjQ();
                break;
            case 12:
                parVar = new com.bytedance.adsdk.ZAy.ed.ed.ZAy.ed();
                break;
            case 13:
                parVar = new com.bytedance.adsdk.ZAy.ed.ed.ZAy.JXf();
                break;
            default:
                throw new UnsupportedOperationException(zAy2.ZAy().toString());
        }
        parVar.ZAy(zAy);
        parVar.ed(zAy3);
        return parVar;
    }

    public static boolean ZAy(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
            return !(obj instanceof Number) || ((Number) obj).floatValue() >= 0.0f;
        }
        return false;
    }
}
