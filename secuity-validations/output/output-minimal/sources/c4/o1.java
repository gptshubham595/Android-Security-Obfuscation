package c4;

import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class o1 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class a extends v3.l implements u3.l {
        a(Object obj) {
            super(1, obj, p1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            o((Throwable) obj);
            return i3.x.f2830a;
        }

        public final void o(Throwable th) {
            ((p1) this.f5604n).x(th);
        }
    }

    public static final t a(k1 k1Var) {
        return new m1(k1Var);
    }

    public static /* synthetic */ t b(k1 k1Var, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            k1Var = null;
        }
        return n1.a(k1Var);
    }

    public static final void c(k1 k1Var, String str, Throwable th) {
        k1Var.c(b1.a(str, th));
    }

    public static final void d(m3.g gVar, CancellationException cancellationException) {
        k1 k1Var = (k1) gVar.a(k1.f1445c);
        if (k1Var != null) {
            k1Var.c(cancellationException);
        }
    }

    public static /* synthetic */ void e(k1 k1Var, String str, Throwable th, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            th = null;
        }
        n1.c(k1Var, str, th);
    }

    public static final void f(k1 k1Var) {
        if (!k1Var.b()) {
            throw k1Var.r();
        }
    }

    public static final void g(m3.g gVar) {
        k1 k1Var = (k1) gVar.a(k1.f1445c);
        if (k1Var != null) {
            n1.f(k1Var);
        }
    }

    public static final k1 h(m3.g gVar) {
        k1 k1Var = (k1) gVar.a(k1.f1445c);
        if (k1Var != null) {
            return k1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + gVar).toString());
    }

    public static final t0 i(k1 k1Var, boolean z4, p1 p1Var) {
        return k1Var instanceof q1 ? ((q1) k1Var).i0(z4, p1Var) : k1Var.p(p1Var.w(), z4, new a(p1Var));
    }

    public static /* synthetic */ t0 j(k1 k1Var, boolean z4, p1 p1Var, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = true;
        }
        return n1.i(k1Var, z4, p1Var);
    }
}
