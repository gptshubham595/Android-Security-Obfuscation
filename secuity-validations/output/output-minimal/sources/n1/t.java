package n1;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface t {
    static /* synthetic */ void e(t tVar, p0.q0 q0Var, p0.o0 o0Var, float f5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-hn5TExg");
        }
        if ((i6 & 4) != 0) {
            f5 = Float.NaN;
        }
        tVar.i(q0Var, o0Var, f5, (i6 & 8) != 0 ? null : u1Var, (i6 & 16) != 0 ? null : jVar, (i6 & 32) != 0 ? null : gVar, (i6 & 64) != 0 ? r0.f.f4373j.a() : i5);
    }

    static /* synthetic */ void v(t tVar, p0.q0 q0Var, long j5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-LG529CI");
        }
        tVar.l(q0Var, (i6 & 2) != 0 ? p0.x0.f4075b.e() : j5, (i6 & 4) != 0 ? null : u1Var, (i6 & 8) != 0 ? null : jVar, (i6 & 16) == 0 ? gVar : null, (i6 & 32) != 0 ? r0.f.f4373j.a() : i5);
    }

    float a();

    float b();

    float c();

    o0.g d(int i5);

    List f();

    int g(int i5);

    int h(int i5, boolean z4);

    void i(p0.q0 q0Var, p0.o0 o0Var, float f5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5);

    int j();

    float k(int i5);

    void l(p0.q0 q0Var, long j5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5);

    void m(long j5, float[] fArr, int i5);

    x1.h n(int i5);

    boolean o();

    float p(int i5);

    float q();

    o0.g r(int i5);

    int s(float f5);

    int t(int i5);

    float u();

    x1.h w(int i5);

    float x(int i5);

    float y(int i5);
}
