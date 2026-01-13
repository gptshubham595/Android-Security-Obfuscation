package h0;

import java.util.List;
import v.r;
import v.t3;
import v.u3;
import v.x3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {
    public static final List a(t3 t3Var) {
        if (t3Var.i() || t3Var.x() == 0) {
            return j3.q.k();
        }
        u uVar = new u(t3Var);
        int iU = t3Var.u();
        Object objValueOf = Integer.valueOf(t3Var.y());
        while (iU >= 0) {
            uVar.f(t3Var.z().A(iU), objValueOf);
            objValueOf = t3Var.a(iU);
            iU = t3Var.Q(iU);
        }
        return uVar.i();
    }

    public static final List b(x3 x3Var, Object obj, int i5, Integer num) {
        if (x3Var.Y() || x3Var.b0() == 0) {
            return j3.q.k();
        }
        y yVar = new y(x3Var);
        int iIntValue = num != null ? num.intValue() : x3Var.a0() < 0 ? x3Var.C0(i5) : x3Var.a0();
        if (obj == null) {
            obj = Integer.valueOf(x3Var.i0(i5));
        }
        while (i5 >= 0) {
            yVar.f(x3Var.b1(i5), obj);
            obj = x3Var.B(i5);
            if (iIntValue >= 0) {
                int i6 = iIntValue;
                iIntValue = x3Var.C0(iIntValue);
                i5 = i6;
            } else {
                i5 = iIntValue;
            }
        }
        return yVar.i();
    }

    public static /* synthetic */ List c(x3 x3Var, Object obj, int i5, Integer num, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            obj = null;
        }
        if ((i6 & 2) != 0) {
            i5 = x3Var.Z();
        }
        if ((i6 & 4) != 0) {
            num = null;
        }
        return b(x3Var, obj, i5, num);
    }

    public static final q d(u3 u3Var, u3.l lVar) {
        t3 t3VarW = u3Var.w();
        try {
            v3.y yVar = new v3.y();
            while (yVar.f5626m < u3Var.o()) {
                if (t3VarW.K(yVar.f5626m) && ((Boolean) lVar.i(t3VarW.M(yVar.f5626m))).booleanValue()) {
                    return new q(yVar.f5626m, null);
                }
                int iV = t3VarW.V(yVar.f5626m);
                for (int i5 = 0; i5 < iV; i5++) {
                    if (((Boolean) lVar.i(t3VarW.C(yVar.f5626m, i5))).booleanValue()) {
                        return new q(yVar.f5626m, Integer.valueOf(i5));
                    }
                }
                yVar.f5626m++;
            }
            i3.x xVar = i3.x.f2830a;
            return null;
        } finally {
            t3VarW.d();
        }
    }

    public static final Integer e(u3 u3Var, v.x xVar) {
        t3 t3VarW = u3Var.w();
        try {
            return f(t3VarW, xVar, 0, t3VarW.x());
        } finally {
            t3VarW.d();
        }
    }

    private static final Integer f(t3 t3Var, v.x xVar, int i5, int i6) {
        Integer numF;
        while (true) {
            if (i5 >= i6) {
                return null;
            }
            int iF = t3Var.F(i5) + i5;
            if (t3Var.G(i5) && t3Var.D(i5) == 206 && v3.n.a(t3Var.E(i5), v.v.H())) {
                Object objC = t3Var.C(i5, 0);
                r.a aVar = objC instanceof r.a ? (r.a) objC : null;
                if (aVar != null && v3.n.a(aVar.a(), xVar)) {
                    return Integer.valueOf(i5);
                }
            }
            if (t3Var.e(i5) && (numF = f(t3Var, xVar, i5 + 1, iF)) != null) {
                return Integer.valueOf(numF.intValue());
            }
            i5 = iF;
        }
    }

    public static final List g(t3 t3Var, int i5, Object obj) {
        u uVar = new u(t3Var);
        int iQ = t3Var.Q(i5);
        v.b bVarA = t3Var.a(i5);
        while (i5 >= 0) {
            uVar.f(t3Var.z().A(i5), obj);
            if (iQ >= 0) {
                v.b bVar = bVarA;
                bVarA = t3Var.a(iQ);
                i5 = iQ;
                iQ = t3Var.Q(iQ);
                obj = bVar;
            } else {
                i5 = iQ;
                obj = bVarA;
            }
        }
        return uVar.i();
    }
}
