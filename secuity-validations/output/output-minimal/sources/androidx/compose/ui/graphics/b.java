package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import p0.k0;
import p0.k1;
import p0.n1;
import p0.y0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b implements k1 {

    /* renamed from: a, reason: collision with root package name */
    private Paint f250a;

    /* renamed from: b, reason: collision with root package name */
    private int f251b;

    /* renamed from: c, reason: collision with root package name */
    private Shader f252c;

    /* renamed from: d, reason: collision with root package name */
    private y0 f253d;

    public b(Paint paint) {
        this.f250a = paint;
        this.f251b = c.f254a.B();
    }

    @Override // p0.k1
    public void A(int i5) {
        k0.v(this.f250a, i5);
    }

    @Override // p0.k1
    public float B() {
        return k0.h(this.f250a);
    }

    @Override // p0.k1
    public void C(long j5) {
        k0.m(this.f250a, j5);
    }

    @Override // p0.k1
    public n1 D() {
        return null;
    }

    @Override // p0.k1
    public Paint E() {
        return this.f250a;
    }

    @Override // p0.k1
    public void F(Shader shader) {
        this.f252c = shader;
        k0.q(this.f250a, shader);
    }

    @Override // p0.k1
    public Shader G() {
        return this.f252c;
    }

    @Override // p0.k1
    public void H(float f5) {
        k0.u(this.f250a, f5);
    }

    @Override // p0.k1
    public void I(float f5) {
        k0.t(this.f250a, f5);
    }

    @Override // p0.k1
    public float J() {
        return k0.i(this.f250a);
    }

    @Override // p0.k1
    public void a(float f5) {
        k0.k(this.f250a, f5);
    }

    @Override // p0.k1
    public void b(int i5) {
        if (c.E(this.f251b, i5)) {
            return;
        }
        this.f251b = i5;
        k0.l(this.f250a, i5);
    }

    @Override // p0.k1
    public void c(y0 y0Var) {
        this.f253d = y0Var;
        k0.n(this.f250a, y0Var);
    }

    @Override // p0.k1
    public float d() {
        return k0.c(this.f250a);
    }

    @Override // p0.k1
    public long e() {
        return k0.d(this.f250a);
    }

    @Override // p0.k1
    public y0 m() {
        return this.f253d;
    }

    @Override // p0.k1
    public int s() {
        return this.f251b;
    }

    @Override // p0.k1
    public int t() {
        return k0.g(this.f250a);
    }

    @Override // p0.k1
    public void u(int i5) {
        k0.o(this.f250a, i5);
    }

    @Override // p0.k1
    public int v() {
        return k0.e(this.f250a);
    }

    @Override // p0.k1
    public int w() {
        return k0.f(this.f250a);
    }

    @Override // p0.k1
    public void x(n1 n1Var) {
        k0.p(this.f250a, n1Var);
    }

    @Override // p0.k1
    public void y(int i5) {
        k0.r(this.f250a, i5);
    }

    @Override // p0.k1
    public void z(int i5) {
        k0.s(this.f250a, i5);
    }

    public b() {
        this(k0.j());
    }
}
