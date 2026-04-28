package f;

import g.AbstractC3493a;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: f.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3417h extends AbstractC3412c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f31688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC3493a f31690d;

    public /* synthetic */ C3417h(i iVar, String str, AbstractC3493a abstractC3493a, int i7) {
        this.f31687a = i7;
        this.f31688b = iVar;
        this.f31689c = str;
        this.f31690d = abstractC3493a;
    }

    @Override // f.AbstractC3412c
    public final void a(Object obj) {
        switch (this.f31687a) {
            case 0:
                i iVar = this.f31688b;
                LinkedHashMap linkedHashMap = iVar.f31692b;
                String str = this.f31689c;
                Object obj2 = linkedHashMap.get(str);
                AbstractC3493a abstractC3493a = this.f31690d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC3493a + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue = ((Number) obj2).intValue();
                ArrayList arrayList = iVar.f31694d;
                arrayList.add(str);
                try {
                    iVar.b(iIntValue, abstractC3493a, obj);
                    return;
                } catch (Exception e2) {
                    arrayList.remove(str);
                    throw e2;
                }
            default:
                i iVar2 = this.f31688b;
                LinkedHashMap linkedHashMap2 = iVar2.f31692b;
                String str2 = this.f31689c;
                Object obj3 = linkedHashMap2.get(str2);
                AbstractC3493a abstractC3493a2 = this.f31690d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC3493a2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue2 = ((Number) obj3).intValue();
                ArrayList arrayList2 = iVar2.f31694d;
                arrayList2.add(str2);
                try {
                    iVar2.b(iIntValue2, abstractC3493a2, obj);
                    return;
                } catch (Exception e10) {
                    arrayList2.remove(str2);
                    throw e10;
                }
        }
    }

    public void b() {
        this.f31688b.f(this.f31689c);
    }
}
