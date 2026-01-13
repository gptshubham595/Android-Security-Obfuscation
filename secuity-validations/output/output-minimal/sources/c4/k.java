package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface k extends m3.d {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public static /* synthetic */ boolean a(k kVar, Throwable th, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i5 & 1) != 0) {
                th = null;
            }
            return kVar.w(th);
        }
    }

    void F(d0 d0Var, Object obj);

    void G(u3.l lVar);

    Object I(Object obj, Object obj2, u3.q qVar);

    void K(Object obj);

    boolean w(Throwable th);
}
