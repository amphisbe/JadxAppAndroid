package t4;

import J9.A;
import P9.j;
import W9.p;
import com.example.shortsky.data.RightFloatData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f37448b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list, N9.d dVar) {
        super(2, dVar);
        this.f37448b = list;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new g(this.f37448b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37447a;
        if (i7 == 0) {
            I4.d.u(obj);
            h hVar = h.f37449a;
            this.f37447a = 1;
            if (hVar.d(this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (RightFloatData rightFloatData : this.f37448b) {
            for (String str : rightFloatData.getPosition()) {
                if (!linkedHashMap.containsKey(str)) {
                    linkedHashMap.put(str, new ArrayList());
                }
                List list = (List) linkedHashMap.get(str);
                if (list != null) {
                    list.add(rightFloatData.toRightFloatItemModel());
                }
            }
        }
        h hVar2 = h.f37449a;
        h.f37450b.setValue((List) linkedHashMap.getOrDefault("home", new ArrayList()));
        h.f37451c.setValue((List) linkedHashMap.getOrDefault("favorite", new ArrayList()));
        h.f37452d.setValue((List) linkedHashMap.getOrDefault("invite", new ArrayList()));
        h.f37453e.setValue((List) linkedHashMap.getOrDefault("me", new ArrayList()));
        return A.f4453a;
    }
}
