package Ja;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Stack f4574a = new Stack();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f4575b;

    public x(AbstractC0498e abstractC0498e) {
        while (abstractC0498e instanceof z) {
            z zVar = (z) abstractC0498e;
            this.f4574a.push(zVar);
            abstractC0498e = zVar.f4581c;
        }
        this.f4575b = (u) abstractC0498e;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final u next() {
        u uVar;
        u uVar2 = this.f4575b;
        if (uVar2 == null) {
            throw new NoSuchElementException();
        }
        while (true) {
            Stack stack = this.f4574a;
            if (!stack.isEmpty()) {
                AbstractC0498e abstractC0498e = ((z) stack.pop()).f4582d;
                while (abstractC0498e instanceof z) {
                    z zVar = (z) abstractC0498e;
                    stack.push(zVar);
                    abstractC0498e = zVar.f4581c;
                }
                uVar = (u) abstractC0498e;
                if (uVar.f4572b.length != 0) {
                    break;
                }
            } else {
                uVar = null;
                break;
            }
        }
        this.f4575b = uVar;
        return uVar2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4575b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
