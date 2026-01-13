package n1;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    private final j2 f3653a;

    /* renamed from: b, reason: collision with root package name */
    private final l f3654b;

    /* renamed from: c, reason: collision with root package name */
    private final long f3655c;

    /* renamed from: d, reason: collision with root package name */
    private final float f3656d;

    /* renamed from: e, reason: collision with root package name */
    private final float f3657e;

    /* renamed from: f, reason: collision with root package name */
    private final List f3658f;

    public /* synthetic */ k2(j2 j2Var, l lVar, long j5, v3.h hVar) {
        this(j2Var, lVar, j5);
    }

    public static /* synthetic */ k2 b(k2 k2Var, j2 j2Var, long j5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j2Var = k2Var.f3653a;
        }
        if ((i5 & 2) != 0) {
            j5 = k2Var.f3655c;
        }
        return k2Var.a(j2Var, j5);
    }

    public static /* synthetic */ int o(k2 k2Var, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z4 = false;
        }
        return k2Var.n(i5, z4);
    }

    public final k2 a(j2 j2Var, long j5) {
        return new k2(j2Var, this.f3654b, j5, null);
    }

    public final x1.h c(int i5) {
        return this.f3654b.e(i5);
    }

    public final o0.g d(int i5) {
        return this.f3654b.f(i5);
    }

    public final o0.g e(int i5) {
        return this.f3654b.g(i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) obj;
        return v3.n.a(this.f3653a, k2Var.f3653a) && v3.n.a(this.f3654b, k2Var.f3654b) && y1.q.e(this.f3655c, k2Var.f3655c) && this.f3656d == k2Var.f3656d && this.f3657e == k2Var.f3657e && v3.n.a(this.f3658f, k2Var.f3658f);
    }

    public final boolean f() {
        return this.f3654b.h() || ((float) ((int) (this.f3655c & 4294967295L))) < this.f3654b.j();
    }

    public final boolean g() {
        return ((float) ((int) (this.f3655c >> 32))) < this.f3654b.y();
    }

    public final float h() {
        return this.f3656d;
    }

    public int hashCode() {
        return (((((((((this.f3653a.hashCode() * 31) + this.f3654b.hashCode()) * 31) + y1.q.h(this.f3655c)) * 31) + Float.hashCode(this.f3656d)) * 31) + Float.hashCode(this.f3657e)) * 31) + this.f3658f.hashCode();
    }

    public final boolean i() {
        return g() || f();
    }

    public final float j() {
        return this.f3657e;
    }

    public final j2 k() {
        return this.f3653a;
    }

    public final float l(int i5) {
        return this.f3654b.m(i5);
    }

    public final int m() {
        return this.f3654b.n();
    }

    public final int n(int i5, boolean z4) {
        return this.f3654b.o(i5, z4);
    }

    public final int p(int i5) {
        return this.f3654b.p(i5);
    }

    public final int q(float f5) {
        return this.f3654b.q(f5);
    }

    public final float r(int i5) {
        return this.f3654b.r(i5);
    }

    public final float s(int i5) {
        return this.f3654b.s(i5);
    }

    public final int t(int i5) {
        return this.f3654b.t(i5);
    }

    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.f3653a + ", multiParagraph=" + this.f3654b + ", size=" + ((Object) y1.q.i(this.f3655c)) + ", firstBaseline=" + this.f3656d + ", lastBaseline=" + this.f3657e + ", placeholderRects=" + this.f3658f + ')';
    }

    public final float u(int i5) {
        return this.f3654b.u(i5);
    }

    public final l v() {
        return this.f3654b;
    }

    public final x1.h w(int i5) {
        return this.f3654b.v(i5);
    }

    public final List x() {
        return this.f3658f;
    }

    public final long y() {
        return this.f3655c;
    }

    private k2(j2 j2Var, l lVar, long j5) {
        this.f3653a = j2Var;
        this.f3654b = lVar;
        this.f3655c = j5;
        this.f3656d = lVar.i();
        this.f3657e = lVar.l();
        this.f3658f = lVar.x();
    }
}
