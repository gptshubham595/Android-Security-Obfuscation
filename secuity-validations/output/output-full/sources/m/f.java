package m;

import b1.r0;
import java.util.List;
import z0.a0;
import z0.d0;
import z0.y;
import z0.z;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f implements z {

    /* renamed from: a, reason: collision with root package name */
    public final h0.e f2080a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2081b;

    public f(h0.e eVar, boolean z4) {
        this.f2080a = eVar;
        this.f2081b = z4;
    }

    @Override // z0.z
    public final a0 a(r0 r0Var, List list, long j4) {
        boolean zIsEmpty = list.isEmpty();
        e3.v vVar = e3.v.f1131d;
        if (zIsEmpty) {
            return r0Var.f(w1.a.h(j4), w1.a.g(j4), vVar, c.f2067e);
        }
        long jA = this.f2081b ? j4 : w1.a.a(j4);
        if (list.size() == 1) {
            y yVar = (y) list.get(0);
            yVar.n();
            d0 d0VarC = yVar.c(jA);
            int iMax = Math.max(w1.a.h(j4), d0VarC.f3853d);
            int iMax2 = Math.max(w1.a.g(j4), d0VarC.f3854e);
            return r0Var.f(iMax, iMax2, vVar, new d(d0VarC, yVar, r0Var, iMax, iMax2, this));
        }
        d0[] d0VarArr = new d0[list.size()];
        p3.m mVar = new p3.m();
        mVar.f2529d = w1.a.h(j4);
        p3.m mVar2 = new p3.m();
        mVar2.f2529d = w1.a.g(j4);
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            y yVar2 = (y) list.get(i4);
            yVar2.n();
            d0 d0VarC2 = yVar2.c(jA);
            d0VarArr[i4] = d0VarC2;
            mVar.f2529d = Math.max(mVar.f2529d, d0VarC2.f3853d);
            mVar2.f2529d = Math.max(mVar2.f2529d, d0VarC2.f3854e);
        }
        return r0Var.f(mVar.f2529d, mVar2.f2529d, vVar, new e(d0VarArr, list, r0Var, mVar, mVar2, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f2080a.equals(fVar.f2080a) && this.f2081b == fVar.f2081b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2081b) + (this.f2080a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f2080a + ", propagateMinConstraints=" + this.f2081b + ')';
    }
}
