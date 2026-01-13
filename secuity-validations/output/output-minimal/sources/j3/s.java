package j3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class s extends r {
    public static ArrayList g(Object... objArr) {
        v3.n.e(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new i(objArr, true));
    }

    public static final Collection h(Object[] objArr) {
        v3.n.e(objArr, "<this>");
        return new i(objArr, false);
    }

    public static final int i(List list, Comparable comparable, int i5, int i6) {
        v3.n.e(list, "<this>");
        q(list.size(), i5, i6);
        int i7 = i6 - 1;
        while (i5 <= i7) {
            int i8 = (i5 + i7) >>> 1;
            int iD = l3.a.d((Comparable) list.get(i8), comparable);
            if (iD < 0) {
                i5 = i8 + 1;
            } else {
                if (iD <= 0) {
                    return i8;
                }
                i7 = i8 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static /* synthetic */ int j(List list, Comparable comparable, int i5, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i5 = 0;
        }
        if ((i7 & 4) != 0) {
            i6 = list.size();
        }
        return i(list, comparable, i5, i6);
    }

    public static List k() {
        return c0.f2951m;
    }

    public static y3.f l(Collection collection) {
        v3.n.e(collection, "<this>");
        return new y3.f(0, collection.size() - 1);
    }

    public static int m(List list) {
        v3.n.e(list, "<this>");
        return list.size() - 1;
    }

    public static List n(Object... objArr) {
        v3.n.e(objArr, "elements");
        return objArr.length > 0 ? n.c(objArr) : k();
    }

    public static List o(Object... objArr) {
        v3.n.e(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new i(objArr, true));
    }

    public static final List p(List list) {
        v3.n.e(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : r.e(list.get(0)) : k();
    }

    private static final void q(int i5, int i6, int i7) {
        if (i6 > i7) {
            throw new IllegalArgumentException("fromIndex (" + i6 + ") is greater than toIndex (" + i7 + ").");
        }
        if (i6 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i6 + ") is less than zero.");
        }
        if (i7 <= i5) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i7 + ") is greater than size (" + i5 + ").");
    }

    public static void r() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
