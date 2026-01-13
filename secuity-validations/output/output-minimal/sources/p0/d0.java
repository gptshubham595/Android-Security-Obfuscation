package p0;

import android.graphics.Canvas;
import android.graphics.Region;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d0 implements q0 {

    /* renamed from: a, reason: collision with root package name */
    private Canvas f4008a = e0.f4009a;

    @Override // p0.q0
    public void a(m1 m1Var, int i5) {
        Canvas canvas = this.f4008a;
        if (!(m1Var instanceof l0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((l0) m1Var).i(), q(i5));
    }

    @Override // p0.q0
    public void b(float f5, float f6, float f7, float f8, float f9, float f10, k1 k1Var) {
        this.f4008a.drawRoundRect(f5, f6, f7, f8, f9, f10, k1Var.E());
    }

    @Override // p0.q0
    public void e(float f5, float f6, float f7, float f8, int i5) {
        this.f4008a.clipRect(f5, f6, f7, f8, q(i5));
    }

    @Override // p0.q0
    public void f(float f5, float f6) {
        this.f4008a.translate(f5, f6);
    }

    @Override // p0.q0
    public void h() {
        this.f4008a.restore();
    }

    @Override // p0.q0
    public void i() {
        this.f4008a.save();
    }

    @Override // p0.q0
    public void j() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        s0.f4055a.a(this.f4008a, false);
    }

    @Override // p0.q0
    public void l(float f5, float f6, float f7, float f8, k1 k1Var) {
        this.f4008a.drawRect(f5, f6, f7, f8, k1Var.E());
    }

    @Override // p0.q0
    public void m() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        s0.f4055a.a(this.f4008a, true);
    }

    @Override // p0.q0
    public void n(m1 m1Var, k1 k1Var) {
        Canvas canvas = this.f4008a;
        if (!(m1Var instanceof l0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((l0) m1Var).i(), k1Var.E());
    }

    public final Canvas o() {
        return this.f4008a;
    }

    public final void p(Canvas canvas) {
        this.f4008a = canvas;
    }

    public final Region.Op q(int i5) {
        return w0.d(i5, w0.f4068a.a()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }
}
