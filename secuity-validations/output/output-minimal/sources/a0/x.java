package a0;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class x {
    public static final int f(int i5, int i6) {
        return (i5 >> i6) & 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] g(Object[] objArr, int i5, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        j3.k.k(objArr, objArr2, 0, 0, i5, 6, null);
        j3.k.g(objArr, objArr2, i5 + 2, i5, objArr.length);
        objArr2[i5] = obj;
        objArr2[i5 + 1] = obj2;
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] h(Object[] objArr, int i5) {
        Object[] objArr2 = new Object[objArr.length - 2];
        j3.k.k(objArr, objArr2, 0, 0, i5, 6, null);
        j3.k.g(objArr, objArr2, i5, i5 + 2, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] i(Object[] objArr, int i5) {
        Object[] objArr2 = new Object[objArr.length - 1];
        j3.k.k(objArr, objArr2, 0, 0, i5, 6, null);
        j3.k.g(objArr, objArr2, i5, i5 + 1, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] j(Object[] objArr, int i5, int i6, t tVar) {
        Object[] objArr2 = new Object[objArr.length - 1];
        j3.k.k(objArr, objArr2, 0, 0, i5, 6, null);
        j3.k.g(objArr, objArr2, i5, i5 + 2, i6);
        objArr2[i6 - 2] = tVar;
        j3.k.g(objArr, objArr2, i6 - 1, i6, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] k(Object[] objArr, int i5, int i6, Object obj, Object obj2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        j3.k.g(objArrCopyOf, objArrCopyOf, i5 + 2, i5 + 1, objArr.length);
        j3.k.g(objArrCopyOf, objArrCopyOf, i6 + 2, i6, i5);
        objArrCopyOf[i6] = obj;
        objArrCopyOf[i6 + 1] = obj2;
        return objArrCopyOf;
    }
}
