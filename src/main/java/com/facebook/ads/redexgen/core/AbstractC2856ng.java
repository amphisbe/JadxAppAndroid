package com.facebook.ads.redexgen.core;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC2856ng {
    public static String[] A00 = {"WYbfQWuNAjMhMignGLPBKOO7t37dd6pm", "aU7tMP21nVkp4lxoHIMaaJjXF", "KfRhaqKZcjkewaNyxSPNTetlEHftSMTF", "LloEdWhimr4Sj9kwGGxmGk8", "ZUp1YfD37WiDDWuGnJxBVJeZNuRjo", "b9uampRf3yYNP3BKa", "TYkujE9wMI8l0e1bGcChqn19YW9nXTi", "MiH9fLUFy6MgEc5RrTOKVqlzeB7MpQo7"};

    public static int A00(@CheckForNull List<?> list, Object element) {
        if (list instanceof RandomAccess) {
            return A02(list, element);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (BX.A01(element, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    public static int A01(@CheckForNull List<?> list, Object element) {
        if (list instanceof RandomAccess) {
            return A03(list, element);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (BX.A01(element, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public static int A02(@CheckForNull List<?> list, Object element) {
        int size = list.size();
        if (element == null) {
            for (int i7 = 0; i7 < size; i7++) {
                if (list.get(i7) == null) {
                    return i7;
                }
            }
            return -1;
        }
        for (int i9 = 0; i9 < size; i9++) {
            if (element.equals(list.get(i9))) {
                return i9;
            }
        }
        return -1;
    }

    public static int A03(@CheckForNull List<?> list, Object element) {
        if (element == null) {
            int size = list.size();
            if (A00[2].charAt(2) == 'd') {
                throw new RuntimeException();
            }
            A00[6] = "sSXsk6OcN1QGC";
            for (int i7 = size - 1; i7 >= 0; i7--) {
                if (list.get(i7) == null) {
                    return i7;
                }
            }
            return -1;
        }
        int i9 = list.size();
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            if (element.equals(list.get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    public static <E> ArrayList<E> A04() {
        return new ArrayList<>();
    }

    public static <E> ArrayList<E> A05(Iterator<? extends E> elements) {
        ArrayList<E> list = A04();
        AbstractC2835nL.A0B(list, elements);
        return list;
    }

    public static boolean A06(@CheckForNull List<?> thisList, Object other) {
        if (other == AbstractC2591jA.A04(thisList)) {
            return true;
        }
        if (!(other instanceof List)) {
            return false;
        }
        List list = (List) other;
        int size = thisList.size();
        if (size != list.size()) {
            return false;
        }
        boolean z3 = thisList instanceof RandomAccess;
        if (A00[7].charAt(4) == 'F') {
            throw new RuntimeException();
        }
        A00[0] = "rcHl15RocZyTXvjAlguJbKcz1P7sPU36";
        if (z3 && (list instanceof RandomAccess)) {
            for (int i7 = 0; i7 < size; i7++) {
                if (!BX.A01(thisList.get(i7), list.get(i7))) {
                    return false;
                }
            }
            return true;
        }
        return AbstractC2835nL.A0G(thisList.iterator(), list.iterator());
    }
}
