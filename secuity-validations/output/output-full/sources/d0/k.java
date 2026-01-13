package d0;

import java.util.ArrayList;
import v.q;
import v.r1;
import v.x;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final StackTraceElement[] f1032a = new StackTraceElement[0];

    /* renamed from: b, reason: collision with root package name */
    public static final m f1033b = new m(0, new long[0], new Object[0]);

    public static final int a(int i4, int i5) {
        return i4 << (((i5 % 10) * 3) + 1);
    }

    public static final long b() {
        return Thread.currentThread().getId();
    }

    public static final void c(q qVar, o3.e eVar) {
        p3.g.c(eVar, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        p3.q.b(2, eVar);
        eVar.g(qVar, 1);
    }

    public static final f d(int i4, p3.h hVar, q qVar) {
        Object objJ = qVar.J();
        if (objJ == v.k.f3242a) {
            objJ = new f(i4, true, hVar);
            qVar.b0(objJ);
        }
        f fVar = (f) objJ;
        if (!p3.g.a(fVar.f1021f, hVar)) {
            boolean z4 = fVar.f1021f == null;
            fVar.f1021f = hVar;
            if (!z4 && fVar.f1020e) {
                r1 r1Var = fVar.f1022g;
                if (r1Var != null) {
                    x xVar = r1Var.f3336a;
                    if (xVar != null) {
                        xVar.r(r1Var, null);
                    }
                    fVar.f1022g = null;
                }
                ArrayList arrayList = fVar.f1023h;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        r1 r1Var2 = (r1) arrayList.get(i5);
                        x xVar2 = r1Var2.f3336a;
                        if (xVar2 != null) {
                            xVar2.r(r1Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return fVar;
    }

    public static final boolean e(r1 r1Var, r1 r1Var2) {
        if (r1Var == null) {
            return true;
        }
        if (r1Var instanceof r1) {
            return !r1Var.b() || r1Var.equals(r1Var2) || p3.g.a(r1Var.f3338c, r1Var2.f3338c);
        }
        return false;
    }
}
