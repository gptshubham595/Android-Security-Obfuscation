package p0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface q0 {
    static /* synthetic */ void c(q0 q0Var, float f5, float f6, float f7, float f8, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i6 & 16) != 0) {
            i5 = w0.f4068a.b();
        }
        q0Var.e(f5, f6, f7, f8, i5);
    }

    static /* synthetic */ void g(q0 q0Var, o0.g gVar, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i6 & 2) != 0) {
            i5 = w0.f4068a.b();
        }
        q0Var.d(gVar, i5);
    }

    static /* synthetic */ void k(q0 q0Var, m1 m1Var, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i6 & 2) != 0) {
            i5 = w0.f4068a.b();
        }
        q0Var.a(m1Var, i5);
    }

    void a(m1 m1Var, int i5);

    void b(float f5, float f6, float f7, float f8, float f9, float f10, k1 k1Var);

    default void d(o0.g gVar, int i5) {
        e(gVar.e(), gVar.h(), gVar.f(), gVar.c(), i5);
    }

    void e(float f5, float f6, float f7, float f8, int i5);

    void f(float f5, float f6);

    void h();

    void i();

    void j();

    void l(float f5, float f6, float f7, float f8, k1 k1Var);

    void m();

    void n(m1 m1Var, k1 k1Var);
}
