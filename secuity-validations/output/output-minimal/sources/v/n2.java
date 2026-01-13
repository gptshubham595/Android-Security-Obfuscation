package v;

import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface n2 extends Map, w3.a, i0, e0 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface a extends Map, w3.d {
        n2 build();
    }

    @Override // v.e0
    default Object a(d0 d0Var) {
        return j0.b(this, d0Var);
    }

    a builder();

    n2 g(d0 d0Var, y4 y4Var);
}
