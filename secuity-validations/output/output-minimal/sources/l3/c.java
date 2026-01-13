package l3;

import java.util.Comparator;
import u3.l;
import v3.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {
    public static Comparator b(final l... lVarArr) {
        n.e(lVarArr, "selectors");
        if (lVarArr.length > 0) {
            return new Comparator() { // from class: l3.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return c.c(lVarArr, obj, obj2);
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(l[] lVarArr, Object obj, Object obj2) {
        return e(obj, obj2, lVarArr);
    }

    public static int d(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    private static final int e(Object obj, Object obj2, l[] lVarArr) {
        for (l lVar : lVarArr) {
            int iD = d((Comparable) lVar.i(obj), (Comparable) lVar.i(obj2));
            if (iD != 0) {
                return iD;
            }
        }
        return 0;
    }
}
