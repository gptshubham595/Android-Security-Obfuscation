package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e1 {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f2543a = new Object();

    public static final Object c(d1 d1Var, int i5) {
        Object obj;
        v3.n.e(d1Var, "<this>");
        int iA = j.a.a(d1Var.f2538n, d1Var.f2540p, i5);
        if (iA < 0 || (obj = d1Var.f2539o[iA]) == f2543a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d1 d1Var) {
        int i5 = d1Var.f2540p;
        int[] iArr = d1Var.f2538n;
        Object[] objArr = d1Var.f2539o;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            if (obj != f2543a) {
                if (i7 != i6) {
                    iArr[i6] = iArr[i7];
                    objArr[i6] = obj;
                    objArr[i7] = null;
                }
                i6++;
            }
        }
        d1Var.f2537m = false;
        d1Var.f2540p = i6;
    }
}
