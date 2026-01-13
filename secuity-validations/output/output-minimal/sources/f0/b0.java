package f0;

import y.e;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f2002a = new Object();

    public static final a0 a(int i5, u3.l lVar) {
        if (i5 == 0) {
            return new a0();
        }
        e.a aVarBuilder = y.a.a().builder();
        for (int i6 = 0; i6 < i5; i6++) {
            aVarBuilder.add(lVar.i(Integer.valueOf(i6)));
        }
        return new a0(aVarBuilder.build());
    }

    public static final boolean f(j0 j0Var, int i5, y.e eVar, boolean z4) {
        boolean z5;
        synchronized (f2002a) {
            try {
                if (j0Var.j() == i5) {
                    j0Var.l(eVar);
                    z5 = true;
                    if (z4) {
                        j0Var.n(j0Var.k() + 1);
                    }
                    j0Var.m(j0Var.j() + 1);
                } else {
                    z5 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z5;
    }

    public static final j0 g(a0 a0Var) {
        m0 m0VarC = a0Var.c();
        v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (j0) v.e0((j0) m0VarC, a0Var);
    }

    public static final int h(a0 a0Var) {
        m0 m0VarC = a0Var.c();
        v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((j0) v.K((j0) m0VarC)).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void j() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public static final boolean k(a0 a0Var, u3.l lVar) {
        int iJ;
        y.e eVarI;
        Object objI;
        l lVarC;
        boolean zF;
        do {
            synchronized (f2002a) {
                m0 m0VarC = a0Var.c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            e.a aVarBuilder = eVarI.builder();
            objI = lVar.i(aVarBuilder);
            y.e eVarBuild = aVarBuilder.build();
            if (v3.n.a(eVarBuild, eVarI)) {
                break;
            }
            m0 m0VarC2 = a0Var.c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = f((j0) v.p0(j0Var2, a0Var, lVarC), iJ, eVarBuild, true);
            }
            v.X(lVarC, a0Var);
        } while (!zF);
        return ((Boolean) objI).booleanValue();
    }

    public static final m0 l(a0 a0Var, y.e eVar) {
        l lVarM = v.M();
        j0 j0Var = new j0(lVarM.i(), eVar);
        if (!(lVarM instanceof b)) {
            j0Var.g(new j0(q.c(1), eVar));
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(int i5, int i6) {
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException("index (" + i5 + ") is out of bound of [0, " + i6 + ')');
        }
    }
}
