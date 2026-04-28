package com.kwai.network.a;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class rh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rh f23195a = new rh();

    public final int a(String input, String input2) {
        List listX;
        List listZ0;
        List listX2;
        Intrinsics.checkNotNullParameter(input, "a");
        Intrinsics.checkNotNullParameter(input2, "b");
        Intrinsics.checkNotNullParameter("\\.", "pattern");
        Pattern nativePattern = Pattern.compile("\\.");
        Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
        Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
        Intrinsics.checkNotNullParameter(input, "input");
        int i7 = 0;
        mb.u.b0(0);
        Matcher matcher = nativePattern.matcher(input);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(input.subSequence(iEnd, input.length()).toString());
            listX = arrayList;
        } else {
            listX = Yb.l.X(input.toString());
        }
        boolean zIsEmpty = listX.isEmpty();
        List listZ02 = K9.w.f4882a;
        if (zIsEmpty) {
            listZ0 = listZ02;
        } else {
            ListIterator listIterator = listX.listIterator(listX.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listZ0 = K9.t.Z0(listX, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listZ0 = listZ02;
        }
        Object[] array = listZ0.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        Pattern patternM = com.mbridge.msdk.video.bt.component.e.m("\\.", "pattern", "\\.", "compile(...)", "nativePattern");
        Intrinsics.checkNotNullParameter(input2, "input");
        mb.u.b0(0);
        Matcher matcher2 = patternM.matcher(input2);
        if (matcher2.find()) {
            ArrayList arrayList2 = new ArrayList(10);
            int iEnd2 = 0;
            do {
                arrayList2.add(input2.subSequence(iEnd2, matcher2.start()).toString());
                iEnd2 = matcher2.end();
            } while (matcher2.find());
            arrayList2.add(input2.subSequence(iEnd2, input2.length()).toString());
            listX2 = arrayList2;
        } else {
            listX2 = Yb.l.X(input2.toString());
        }
        if (!listX2.isEmpty()) {
            ListIterator listIterator2 = listX2.listIterator(listX2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                if (((String) listIterator2.previous()).length() != 0) {
                    listZ02 = K9.t.Z0(listX2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        }
        Object[] array2 = listZ02.toArray(new String[0]);
        if (array2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr2 = (String[]) array2;
        while (i7 < strArr.length && i7 < strArr2.length && Intrinsics.areEqual(strArr[i7], strArr2[i7])) {
            i7++;
        }
        if (i7 >= strArr.length || i7 >= strArr2.length) {
            return Integer.signum(strArr.length - strArr2.length);
        }
        try {
            return Integer.signum(Intrinsics.compare(Integer.parseInt(strArr[i7]), Integer.parseInt(strArr2[i7])));
        } catch (NumberFormatException unused) {
            return strArr[i7].compareTo(strArr2[i7]);
        }
    }
}
