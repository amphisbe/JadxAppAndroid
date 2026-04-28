package jb;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.RandomAccess;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33520b;

    public static /* synthetic */ void b(int i7) {
        String str = (i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 7) ? 2 : 3];
        switch (i7) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i7 == 2 || i7 == 3) {
            objArr[1] = "iterator";
        } else if (i7 == 5 || i7 == 6 || i7 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i7) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 2 && i7 != 3 && i7 != 5 && i7 != 6 && i7 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        int i7 = this.f33519a;
        if (i7 == 0) {
            this.f33520b = obj;
        } else if (i7 == 1) {
            this.f33520b = new Object[]{this.f33520b, obj};
        } else {
            Object[] objArr = (Object[]) this.f33520b;
            int length = objArr.length;
            if (i7 >= length) {
                int iA = Z1.a.A(length, 3, 2, 1);
                int i9 = i7 + 1;
                if (iA < i9) {
                    iA = i9;
                }
                Object[] objArr2 = new Object[iA];
                this.f33520b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f33519a] = obj;
        }
        this.f33519a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f33520b = null;
        this.f33519a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        int i9;
        if (i7 >= 0 && i7 < (i9 = this.f33519a)) {
            return i9 == 1 ? this.f33520b : ((Object[]) this.f33520b)[i7];
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Index: ", ", Size: ");
        sbQ.append(this.f33519a);
        throw new IndexOutOfBoundsException(sbQ.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        int i7 = this.f33519a;
        if (i7 == 0) {
            return e.f33515a;
        }
        if (i7 == 1) {
            return new f(this);
        }
        Iterator it = super.iterator();
        if (it != null) {
            return it;
        }
        b(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i7) {
        int i9;
        Object obj;
        if (i7 < 0 || i7 >= (i9 = this.f33519a)) {
            StringBuilder sbQ = AbstractC3879d.q(i7, "Index: ", ", Size: ");
            sbQ.append(this.f33519a);
            throw new IndexOutOfBoundsException(sbQ.toString());
        }
        if (i9 == 1) {
            obj = this.f33520b;
            this.f33520b = null;
        } else {
            Object[] objArr = (Object[]) this.f33520b;
            Object obj2 = objArr[i7];
            if (i9 == 2) {
                this.f33520b = objArr[1 - i7];
            } else {
                int i10 = (i9 - i7) - 1;
                if (i10 > 0) {
                    System.arraycopy(objArr, i7 + 1, objArr, i7, i10);
                }
                objArr[this.f33519a - 1] = null;
            }
            obj = obj2;
        }
        this.f33519a--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        int i9;
        if (i7 < 0 || i7 >= (i9 = this.f33519a)) {
            StringBuilder sbQ = AbstractC3879d.q(i7, "Index: ", ", Size: ");
            sbQ.append(this.f33519a);
            throw new IndexOutOfBoundsException(sbQ.toString());
        }
        if (i9 == 1) {
            Object obj2 = this.f33520b;
            this.f33520b = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f33520b;
        Object obj3 = objArr[i7];
        objArr[i7] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33519a;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        int i7 = this.f33519a;
        if (i7 >= 2) {
            Arrays.sort((Object[]) this.f33520b, 0, i7, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            b(4);
            throw null;
        }
        int length = objArr.length;
        int i7 = this.f33519a;
        if (i7 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f33520b;
                return objArr2;
            }
            objArr[0] = this.f33520b;
        } else {
            if (length < i7) {
                Object[] objArrCopyOf = Arrays.copyOf((Object[]) this.f33520b, i7, objArr.getClass());
                if (objArrCopyOf != null) {
                    return objArrCopyOf;
                }
                b(6);
                throw null;
            }
            if (i7 != 0) {
                System.arraycopy(this.f33520b, 0, objArr, 0, i7);
            }
        }
        int i9 = this.f33519a;
        if (length > i9) {
            objArr[i9] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        int i9;
        if (i7 >= 0 && i7 <= (i9 = this.f33519a)) {
            if (i9 == 0) {
                this.f33520b = obj;
            } else if (i9 == 1 && i7 == 0) {
                this.f33520b = new Object[]{obj, this.f33520b};
            } else {
                Object[] objArr = new Object[i9 + 1];
                if (i9 == 1) {
                    objArr[0] = this.f33520b;
                } else {
                    Object[] objArr2 = (Object[]) this.f33520b;
                    System.arraycopy(objArr2, 0, objArr, 0, i7);
                    System.arraycopy(objArr2, i7, objArr, i7 + 1, this.f33519a - i7);
                }
                objArr[i7] = obj;
                this.f33520b = objArr;
            }
            this.f33519a++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Index: ", ", Size: ");
        sbQ.append(this.f33519a);
        throw new IndexOutOfBoundsException(sbQ.toString());
    }
}
