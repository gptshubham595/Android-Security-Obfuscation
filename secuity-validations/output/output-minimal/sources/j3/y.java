package j3;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class y extends x {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(List list, int i5) {
        if (i5 >= 0 && i5 <= s.m(list)) {
            return s.m(list) - i5;
        }
        throw new IndexOutOfBoundsException("Element index " + i5 + " must be in range [" + new y3.f(0, s.m(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int B(List list, int i5) {
        return s.m(list) - i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C(List list, int i5) {
        if (i5 >= 0 && i5 <= list.size()) {
            return list.size() - i5;
        }
        throw new IndexOutOfBoundsException("Position index " + i5 + " must be in range [" + new y3.f(0, list.size()) + "].");
    }

    public static List z(List list) {
        v3.n.e(list, "<this>");
        return new m0(list);
    }
}
