package j3;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class r {
    public static List a(List list) {
        v3.n.e(list, "builder");
        return ((k3.b) list).r();
    }

    public static final Object[] b(Object[] objArr, boolean z4) {
        v3.n.e(objArr, "<this>");
        if (z4 && v3.n.a(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    public static List c() {
        return new k3.b(0, 1, null);
    }

    public static List d(int i5) {
        return new k3.b(i5);
    }

    public static List e(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        v3.n.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static Object[] f(int i5, Object[] objArr) {
        v3.n.e(objArr, "array");
        if (i5 < objArr.length) {
            objArr[i5] = null;
        }
        return objArr;
    }
}
