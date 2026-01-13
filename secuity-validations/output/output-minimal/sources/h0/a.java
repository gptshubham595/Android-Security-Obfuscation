package h0;

import java.util.ArrayList;
import java.util.List;
import v.d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final List f2385a = new ArrayList();

    private final void a(d1 d1Var, Object obj) {
        c cVarB = b(d1Var, obj);
        if (cVarB != null) {
            this.f2385a.add(cVarB);
        }
    }

    private final c b(d1 d1Var, Object obj) {
        String strG = d1Var.g();
        w wVarE = strG != null ? x.e(strG) : null;
        if (wVarE == null) {
            return null;
        }
        if (obj == null) {
            return new c(wVarE, null);
        }
        ArrayList arrayListE = d1Var.e();
        if (arrayListE != null) {
            int size = arrayListE.size();
            for (int i5 = 0; i5 < size; i5++) {
                Object obj2 = arrayListE.get(i5);
                if (v3.n.a(obj2, obj)) {
                    break;
                }
                g(obj2);
            }
        }
        return new c(wVarE, 0);
    }

    private final boolean c(d1 d1Var, Object obj) {
        ArrayList arrayListE = d1Var.e();
        boolean z4 = false;
        if (arrayListE == null) {
            if (!d1Var.b()) {
                a(d1Var, null);
                return true;
            }
            int iD = d1Var.d();
            int iC = d1Var.c();
            if (obj instanceof Integer) {
                Number number = (Number) obj;
                int iIntValue = number.intValue();
                if ((iD <= iIntValue && iIntValue < iC) || (iD == iC && iD == number.intValue())) {
                    z4 = true;
                }
                if (z4) {
                    a(d1Var, null);
                }
            }
            return z4;
        }
        int size = arrayListE.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj2 = arrayListE.get(i5);
            if (obj2 instanceof v.b) {
                if (v3.n.a(obj2, obj)) {
                    a(d1Var, obj2);
                    return true;
                }
            } else {
                if (!(obj2 instanceof d1)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (c((d1) obj2, obj)) {
                    a(d1Var, obj2);
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean e(d1 d1Var) {
        String strG = d1Var.g();
        return strG != null && b4.e.v(strG, "C", false, 2, null);
    }

    private final d1 g(Object obj) {
        if (obj instanceof v.b) {
            return h((v.b) obj);
        }
        if (obj instanceof d1) {
            return (d1) obj;
        }
        throw new IllegalStateException(("Unexpected child source info " + obj).toString());
    }

    public abstract int d(v.b bVar);

    public abstract d1 h(v.b bVar);

    public final List i() {
        return this.f2385a;
    }

    public final void f(d1 d1Var, Object obj) {
    }
}
