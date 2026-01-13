package i;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract class c {
    static Object[] a(Object[] objArr, int i5) {
        if (objArr.length < i5) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i5);
        }
        if (objArr.length > i5) {
            objArr[i5] = null;
        }
        return objArr;
    }
}
