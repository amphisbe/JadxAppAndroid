package qa;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4752e;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends v implements InterfaceC4752e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Constructor f36431a;

    public q(Constructor member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f36431a = member;
    }

    @Override // qa.v
    public final Member b() {
        return this.f36431a;
    }

    @Override // za.InterfaceC4752e
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f36431a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new C4280B(typeVariable));
        }
        return arrayList;
    }
}
