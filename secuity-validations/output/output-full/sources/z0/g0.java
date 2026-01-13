package z0;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g0 extends b1.f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f3866a = new g0();

    @Override // z0.z
    public final a0 a(b1.r0 r0Var, List list, long j4) {
        int size = list.size();
        e3.v vVar = e3.v.f1131d;
        if (size == 0) {
            return r0Var.f(w1.a.h(j4), w1.a.g(j4), vVar, e0.f3860g);
        }
        if (size == 1) {
            d0 d0VarC = ((y) list.get(0)).c(j4);
            int i4 = d0VarC.f3853d;
            int iH = w1.a.h(j4);
            int iF = w1.a.f(j4);
            if (i4 < iH) {
                i4 = iH;
            }
            if (i4 <= iF) {
                iF = i4;
            }
            int i5 = d0VarC.f3854e;
            int iG = w1.a.g(j4);
            int iE = w1.a.e(j4);
            if (i5 < iG) {
                i5 = iG;
            }
            if (i5 <= iE) {
                iE = i5;
            }
            return r0Var.f(iF, iE, vVar, new m.j(d0VarC, 2));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < size2; i6++) {
            d0 d0VarC2 = ((y) list.get(i6)).c(j4);
            iMax = Math.max(d0VarC2.f3853d, iMax);
            iMax2 = Math.max(d0VarC2.f3854e, iMax2);
            arrayList.add(d0VarC2);
        }
        int iH2 = w1.a.h(j4);
        int iF2 = w1.a.f(j4);
        if (iMax < iH2) {
            iMax = iH2;
        }
        if (iMax <= iF2) {
            iF2 = iMax;
        }
        int iG2 = w1.a.g(j4);
        int iE2 = w1.a.e(j4);
        if (iMax2 < iG2) {
            iMax2 = iG2;
        }
        if (iMax2 <= iE2) {
            iE2 = iMax2;
        }
        return r0Var.f(iF2, iE2, vVar, new b1.a(17, arrayList));
    }
}
