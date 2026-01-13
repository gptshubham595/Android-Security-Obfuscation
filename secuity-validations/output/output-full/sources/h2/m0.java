package h2;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class m0 {

    /* renamed from: b, reason: collision with root package name */
    public static final q0 f1407b;

    /* renamed from: a, reason: collision with root package name */
    public final q0 f1408a;

    static {
        int i4 = Build.VERSION.SDK_INT;
        f1407b = (i4 >= 34 ? new d0() : i4 >= 31 ? new c0() : i4 >= 30 ? new b0() : i4 >= 29 ? new a0() : new z()).b().f1419a.a().f1419a.b().f1419a.c();
    }

    public m0(q0 q0Var) {
        this.f1408a = q0Var;
    }

    public q0 a() {
        return this.f1408a;
    }

    public q0 b() {
        return this.f1408a;
    }

    public q0 c() {
        return this.f1408a;
    }

    public c e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return n() == m0Var.n() && m() == m0Var.m() && Objects.equals(k(), m0Var.k()) && Objects.equals(i(), m0Var.i()) && Objects.equals(e(), m0Var.e());
    }

    public c2.b f(int i4) {
        return c2.b.f972e;
    }

    public c2.b g(int i4) {
        if ((i4 & 8) == 0) {
            return c2.b.f972e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public c2.b h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), k(), i(), e());
    }

    public c2.b i() {
        return c2.b.f972e;
    }

    public c2.b j() {
        return k();
    }

    public c2.b k() {
        return c2.b.f972e;
    }

    public c2.b l() {
        return k();
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i4) {
        return true;
    }

    public void d(View view) {
    }

    public void p(c2.b[] bVarArr) {
    }

    public void q(q0 q0Var) {
    }

    public void r(c2.b bVar) {
    }

    public void s(int i4) {
    }
}
