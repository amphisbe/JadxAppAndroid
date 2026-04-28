package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import f.C3410a;
import g.AbstractC3493a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0756d0 extends AbstractC3493a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10011a;

    public /* synthetic */ C0756d0(int i7) {
        this.f10011a = i7;
    }

    @Override // g.AbstractC3493a
    public final Intent a(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f10011a) {
            case 0:
                f.k kVar = (f.k) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = kVar.f31699b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        IntentSender intentSender = kVar.f31698a;
                        Intrinsics.checkNotNullParameter(intentSender, "intentSender");
                        kVar = new f.k(intentSender, null, kVar.f31700c, kVar.f31701d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", kVar);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String[] input = (String[]) obj;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(input, "input");
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
                Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra;
            case 2:
                String input2 = (String) obj;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(input2, "input");
                String[] input3 = {input2};
                Intrinsics.checkNotNullParameter(input3, "input");
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input3);
                Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra2;
            case 3:
                Intent input4 = (Intent) obj;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(input4, "input");
                return input4;
            default:
                f.k input5 = (f.k) obj;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(input5, "input");
                Intent intentPutExtra3 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input5);
                Intrinsics.checkNotNullExpressionValue(intentPutExtra3, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
                return intentPutExtra3;
        }
    }

    @Override // g.AbstractC3493a
    public Z6.a b(Context context, Object obj) {
        switch (this.f10011a) {
            case 1:
                String[] input = (String[]) obj;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(input, "input");
                if (input.length == 0) {
                    K9.F.x();
                    return new Z6.a(K9.x.f4883a, 13);
                }
                for (String str : input) {
                    if (C.h.checkSelfPermission(context, str) != 0) {
                        return null;
                    }
                }
                int iA = K9.F.A(input.length);
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (String str2 : input) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new Z6.a(linkedHashMap, 13);
            case 2:
                String input2 = (String) obj;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(input2, "input");
                if (C.h.checkSelfPermission(context, input2) == 0) {
                    return new Z6.a(Boolean.TRUE, 13);
                }
                return null;
            default:
                return super.b(context, obj);
        }
    }

    @Override // g.AbstractC3493a
    public final Object c(int i7, Intent intent) {
        switch (this.f10011a) {
            case 1:
                K9.x xVar = K9.x.f4883a;
                if (i7 != -1) {
                    K9.F.x();
                } else if (intent == null) {
                    K9.F.x();
                } else {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra == null || stringArrayExtra == null) {
                        K9.F.x();
                    } else {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i9 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i9 == 0));
                        }
                    }
                }
                break;
            case 2:
                if (intent != null && i7 == -1) {
                    int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    boolean z3 = false;
                    if (intArrayExtra2 != null) {
                        int length = intArrayExtra2.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 < length) {
                                if (intArrayExtra2[i10] == 0) {
                                    z3 = true;
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                }
                break;
        }
        return new C3410a(i7, intent);
    }
}
