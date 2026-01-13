package k1;

import android.os.Trace;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private static final o0.g f3157a = new o0.g(0.0f, 0.0f, 10.0f, 10.0f);

    public static final i.m a(u uVar, int i5) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            r rVarD = uVar.d();
            if (rVarD.s().v() && rVarD.s().w()) {
                i.d0 d0Var = new i.d0(48);
                c0 c0VarA = d0.a();
                c0VarA.b(y1.p.a(rVarD.k()));
                b(c0VarA, rVarD, i5, d0Var, rVarD, d0.a());
                return d0Var;
            }
            return i.n.a();
        } finally {
            Trace.endSection();
        }
    }

    private static final void b(c0 c0Var, r rVar, int i5, i.d0 d0Var, r rVar2, c0 c0Var2) {
        b1.k kVarR;
        c0 c0Var3;
        r rVar3;
        int i6;
        i.d0 d0Var2;
        c0 c0Var4;
        boolean z4 = (rVar2.s().v() && rVar2.s().w()) ? false : true;
        if (!c0Var.isEmpty() || rVar2.q() == rVar.q()) {
            if (!z4 || rVar2.z()) {
                y1.o oVarA = y1.p.a(rVar2.x());
                c0Var2.b(oVarA);
                int iQ = rVar2.q() == rVar.q() ? i5 : rVar2.q();
                if (!c0Var2.a(c0Var)) {
                    if (rVar2.z()) {
                        r rVarT = rVar2.t();
                        d0Var.q(iQ, new t(rVar2, y1.p.a((rVarT == null || (kVarR = rVarT.r()) == null || !kVarR.v()) ? f3157a : rVarT.k())));
                        return;
                    } else {
                        if (iQ == i5) {
                            d0Var.q(iQ, new t(rVar2, c0Var2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                d0Var.q(iQ, new t(rVar2, c0Var2.getBounds()));
                List listV = rVar2.v();
                int size = listV.size() - 1;
                while (-1 < size) {
                    if (((r) listV.get(size)).p().d(w.f3158a.u())) {
                        c0Var3 = c0Var;
                        rVar3 = rVar;
                        i6 = i5;
                        d0Var2 = d0Var;
                        c0Var4 = c0Var2;
                    } else {
                        c0Var3 = c0Var;
                        rVar3 = rVar;
                        i6 = i5;
                        d0Var2 = d0Var;
                        c0Var4 = c0Var2;
                        b(c0Var3, rVar3, i6, d0Var2, (r) listV.get(size), c0Var4);
                    }
                    size--;
                    c0Var = c0Var3;
                    rVar = rVar3;
                    i5 = i6;
                    d0Var = d0Var2;
                    c0Var2 = c0Var4;
                }
                c0 c0Var5 = c0Var;
                if (d(rVar2)) {
                    c0Var5.c(oVarA);
                }
            }
        }
    }

    public static final boolean c(r rVar) {
        if (rVar.B()) {
            return true;
        }
        k kVarY = rVar.y();
        w wVar = w.f3158a;
        return kVarY.d(wVar.k()) || rVar.y().d(wVar.o());
    }

    public static final boolean d(r rVar) {
        if (c(rVar)) {
            return false;
        }
        return rVar.y().p() || rVar.y().h();
    }
}
